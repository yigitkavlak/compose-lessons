"""Local presentation server. Only named course files and known lessons are accessible."""
import argparse
import json
import os
import secrets
import shutil
import subprocess
import hashlib
from urllib.request import urlopen
import threading
import webbrowser
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path
from urllib.parse import urlsplit

from lesson_guide import adb_path

ROOT = Path(__file__).resolve().parent
WEB = ROOT / "teaching"
STEPS = {s["id"]: s for s in json.loads((WEB / "course.json").read_text())}
PAGES = {"Presentation.html", "Workshop.html", "Handbook.html"}
LOCK = threading.Lock()
TOKEN = secrets.token_urlsafe(32)
PROJECT = hashlib.sha256(str(ROOT).encode()).hexdigest()
INSTALLED = {}
MAC_APPS = [Path.home() / "Applications/Android Studio.app", Path("/Applications/Android Studio.app")]
STUDIO = next((p for p in MAC_APPS if p.exists()), None)


def command(args, timeout=60):
    result = subprocess.run(args, cwd=ROOT, text=True, capture_output=True, timeout=timeout)
    log = (result.stdout + result.stderr).strip()
    if result.returncode:
        raise RuntimeError(log[-1800:] or "Command failed")
    return log


def device():
    serial = os.environ.get("ANDROID_SERIAL")
    rows = command([adb_path(), "devices"]).splitlines()
    devices = [r.split()[0] for r in rows if r.endswith("\tdevice")]
    if serial and serial in devices:
        return serial
    if not serial and len(devices) == 1:
        return devices[0]
    raise RuntimeError("Start one emulator in Device Manager, or set ANDROID_SERIAL before starting the slides.")


def install(serial):
    apk = ROOT / "app/build/outputs/apk/debug/app-debug.apk"
    inputs = [p for p in (ROOT / "app/src/main").rglob("*") if p.is_file()]
    inputs += list(ROOT.glob("*.gradle.kts")) + list((ROOT / "app").glob("*.gradle.kts"))
    inputs += [ROOT / "gradle.properties"]
    version = tuple((str(p), p.stat().st_mtime_ns) for p in sorted(inputs))
    if INSTALLED.get(serial) == version and apk.exists():
        return
    if STUDIO:
        os.environ.setdefault("JAVA_HOME", str(STUDIO / "Contents/jbr/Contents/Home"))
    if not (ROOT / "local.properties").exists() and not os.environ.get("ANDROID_HOME"):
        os.environ["ANDROID_HOME"] = str(Path(adb_path()).resolve().parents[1])
    command(["gradlew.bat" if os.name == "nt" else "./gradlew", ":app:assembleDebug"], 600)
    if "Success" not in command([adb_path(), "-s", serial, "install", "-r", str(apk)], 150):
        raise RuntimeError("APK installation failed. Check the device and signing key.")
    INSTALLED[serial] = version


def run(step, route):
    with LOCK:
        serial = device()
        install(serial)
        uri = "composelessons://lesson/" + step["id"] + "?route=" + route
        log = command([adb_path(), "-s", serial, "shell", "am", "start", "-W", "-a",
                       "android.intent.action.VIEW", "-d", uri, "dev.lessons.compose"])
        if "Status: ok" not in log:
            INSTALLED.pop(serial, None)
            raise RuntimeError(log)
        return "Opened on " + serial


def open_source(step):
    src = ROOT / step["source"]
    binary = os.environ.get("STUDIO_BIN") or (str(STUDIO / "Contents/MacOS/studio") if STUDIO
                                               else shutil.which("studio") or shutil.which("studio64.exe"))
    if not binary:
        raise RuntimeError("Set STUDIO_BIN to your Android Studio launcher. File: " + str(src))
    subprocess.Popen([binary, "--line", "1", str(src)], cwd=ROOT, start_new_session=True,
                     stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
    return "Sent " + src.name + " to Android Studio"


class Handler(BaseHTTPRequestHandler):
    def send(self, status, body, kind="text/plain"):
        data = body.encode()
        self.send_response(status)
        self.send_header("Content-Type", kind + "; charset=utf-8")
        self.send_header("Content-Length", str(len(data)))
        self.send_header("Cache-Control", "no-store")
        self.send_header("Referrer-Policy", "no-referrer")
        self.send_header("X-Frame-Options", "DENY")
        self.end_headers()
        self.wfile.write(data)

    def do_GET(self):
        if self.headers.get("Host") != self.server.host:
            return self.send(403, "Local requests only")
        name = urlsplit(self.path).path.lstrip("/") or "Presentation.html"
        if name == "course-id":
            return self.send(200, PROJECT)
        if name not in PAGES:
            return self.send(404, "Unknown page")
        page = WEB / name
        if not page.exists():
            return self.send(404, "Open the complete course package for this page.")
        body = page.read_text()
        if name in ("Presentation.html", "Workshop.html"):
            body = body.replace('content="LOCAL_SESSION"', 'content="' + TOKEN + '"')
        self.send(200, body, "text/html")

    def do_POST(self):
        if (self.headers.get("Host") != self.server.host or
                self.headers.get("Origin") != "http://" + self.server.host or
                self.headers.get("X-Course-Session") != TOKEN):
            return self.send(403, "Refresh the local presentation and try again.")
        parts = self.path.strip("/").split("/")
        if len(parts) != 3 or parts[0] not in ("run", "source") or parts[1] not in STEPS or parts[2] not in ("all", "short"):
            return self.send(404, "Unknown lesson")
        action, code, route = parts
        try:
            result = run(STEPS[code], route) if action == "run" else open_source(STEPS[code])
            self.send(200, result)
        except (OSError, RuntimeError, subprocess.TimeoutExpired) as exc:
            self.send(409, str(exc))


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--port", type=int, default=8766)
    parser.add_argument("--no-browser", action="store_true")
    args = parser.parse_args()
    try:
        server = ThreadingHTTPServer(("127.0.0.1", args.port), Handler)
    except OSError:
        existing = "http://127.0.0.1:" + str(args.port)
        with urlopen(existing + "/course-id", timeout=2) as response:
            if response.read(128).decode() != PROJECT:
                raise SystemExit("Port in use. Try python3 run_slides.py --port 8767")
        print(existing + "/Presentation.html")
        if not args.no_browser:
            webbrowser.open(existing + "/Presentation.html")
        raise SystemExit(0)
    server.host = "127.0.0.1:" + str(server.server_port)
    address = "http://" + server.host + "/Presentation.html"
    print(address, flush=True)
    if not args.no_browser:
        webbrowser.open(address)
    try:
        server.serve_forever()
    except KeyboardInterrupt:
        pass
    finally:
        server.server_close()
