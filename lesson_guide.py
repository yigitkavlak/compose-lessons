"""Serve the lesson guide and launch examples through ADB."""
import os
import shutil
import subprocess
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path

ROOT = Path(__file__).resolve().parent
ORIGIN = "http://127.0.0.1:8765"
LESSONS = {"10c2", "10c1", "07f", "07e", "06g", "06f", "06e", "06d", "02p", "02s", "07p", "07s", "01a", "01b", "02a", "02b", "03", "04a", "04b", "05", "06a", "06b", "07a", "07b", "07c", "07d", "08a", "08b", "05a", "09", "10a", "10b", "10c", "10d", "10e", "00", "06c", "08c", "09p", "09b"}


def adb_path():
    if shutil.which("adb"):
        return shutil.which("adb")
    sdk = os.environ.get("ANDROID_HOME") or os.environ.get("ANDROID_SDK_ROOT")
    for line in (ROOT / "local.properties").read_text().splitlines() if (ROOT / "local.properties").exists() else []:
        if line.startswith("sdk.dir=") and not sdk:
            sdk = line.split("=", 1)[1].replace("\\\\", "\\").replace("\\:", ":")
    return str(Path(sdk or Path.home() / "Library/Android/sdk") / "platform-tools" / ("adb.exe" if os.name == "nt" else "adb"))


class Handler(BaseHTTPRequestHandler):
    def reply(self, status, body, kind="text/plain"):
        self.send_response(status)
        self.send_header("Content-Type", kind + "; charset=utf-8")
        self.end_headers()
        self.wfile.write(body.encode("utf-8"))

    def do_GET(self):
        if self.path == "/":
            self.reply(200, (ROOT / "guide/index.html").read_text(), "text/html")
        elif self.path == "/LEARN.md":
            self.reply(200, (ROOT / "LEARN.md").read_text())
        elif self.path == "/shared":
            self.reply(200, (ROOT / "app/src/main/java/dev/lessons/compose/SharedExamples.kt").read_text())
        else:
            self.reply(404, "Not found")

    def do_POST(self):
        if self.headers.get("Origin") != ORIGIN or self.headers.get("Host") != "127.0.0.1:8765":
            return self.reply(403, "Open the local guide.")
        lesson = self.path.removeprefix("/run/")
        if self.path != "/run/" + lesson or lesson not in LESSONS:
            return self.reply(404, "Lesson not found.")
        try:
            result = subprocess.run([adb_path(), "shell", "am", "start", "-W", "-a",
                                     "android.intent.action.VIEW", "-d", "composelessons://lesson/" + lesson,
                                     "dev.lessons.compose"], capture_output=True, text=True, timeout=20)
            if result.returncode or "Status: ok" not in result.stdout:
                return self.reply(409, "Check the APK installation and device connection. " + result.stderr + result.stdout)
            self.reply(200, lesson + " opened.")
        except (OSError, subprocess.TimeoutExpired) as error:
            self.reply(503, "Could not start ADB: " + str(error))


if __name__ == "__main__":
    print("Open the guide: " + ORIGIN, flush=True)
    ThreadingHTTPServer(("127.0.0.1", 8765), Handler).serve_forever()

