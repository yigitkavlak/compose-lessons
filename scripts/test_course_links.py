"""Check the offline course without a browser, SDK or network connection."""

import json
import re
import unittest
import xml.etree.ElementTree as ET
from html.parser import HTMLParser
from pathlib import Path
from urllib.parse import unquote, urlsplit


ROOT = Path(__file__).resolve().parents[1]
MATERIAL = ROOT / "teaching"


class Page(HTMLParser):
    def __init__(self, name):
        super().__init__()
        self.ids = []
        self.links = []
        self.html = (MATERIAL / name).read_text(encoding="utf8")
        self.feed(self.html)

    def handle_starttag(self, tag, attrs):
        fields = dict(attrs)
        if "id" in fields:
            self.ids.append(fields["id"])
        if tag == "a" and "href" in fields:
            self.links.append(fields["href"])


class CourseLinks(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.steps = json.loads((MATERIAL / "course.json").read_text(encoding="utf8"))
        cls.pages = {name: Page(name) for name in
                     ("Presentation.html", "Workshop.html", "Handbook.html")}
        script = cls.pages["Workshop.html"].html.split("const course=", 1)[1]
        cls.rounds, _ = json.JSONDecoder().raw_decode(script)

    def test_order_and_examples(self):
        slides = self.pages["Presentation.html"]
        book = self.pages["Handbook.html"]
        order = [s["slide"] for s in self.steps]
        self.assertEqual([i for i in slides.ids if i in order], order)
        self.assertEqual(len(self.rounds), len(self.steps))
        course = ROOT / "app/src/main/java/dev/lessons/compose/Course.kt"
        entries = re.findall(
            r'CourseStep\("([^"]+)", "([^"]+)",\s*"([^"]+)", (true|false),'
            r'\s*(?:Lesson\(|original.getValue\()"([^"]+)"', course.read_text(encoding="utf8"))
        self.assertEqual(entries, [(s["section"], s["title"], Path(s["source"]).name,
                                    json.dumps(s["extra"]), s["id"]) for s in self.steps])
        for s, question in zip(self.steps, self.rounds):
            with self.subTest(lesson=s["id"]):
                actual = dict(question, id=question["android"])
                self.assertEqual({key: actual[key] for key in s}, s)
                self.assertIn("Workshop.html#" + question["id"], slides.links)
                self.assertIn("Handbook.html#lesson-" + s["id"], slides.links)
                self.assertIn("Presentation.html#" + s["slide"], book.links)
                self.assertIn("Workshop.html#" + question["id"], book.links)
                self.assertTrue((ROOT / s["source"]).is_file())
                config, = (ROOT / ".run").glob(s["id"] + "-*.run.xml")
                launch = ET.parse(config).find("configuration")
                self.assertEqual(launch.get("name"), s["run"])
                uri = launch.find("option[@name='DEEP_LINK']").get("value")
                self.assertEqual(uri, "composelessons://lesson/" + s["id"] + "?route=all")
                if question["id"] != "build":
                    self.assertTrue(question["options"][question["pos"]])
                    self.assertTrue(question["why"] and question["task"])

    def test_local_links(self):
        targets = {name: set(page.ids) for name, page in self.pages.items()}
        targets["Workshop.html"].update(q["id"] for q in self.rounds)
        targets["Workshop.html"].add("10a")  # Legacy skipping exercise
        for name, page in self.pages.items():
            for link in page.links:
                with self.subTest(page=name, link=link):
                    url = urlsplit(link)
                    if url.netloc == "github.com" and "/compose-lessons/blob/main/" in url.path:
                        self.assertTrue((ROOT / unquote(url.path.split("/blob/main/")[1])).is_file())
                    if url.scheme or url.netloc:
                        continue
                    target = unquote(url.path) or name
                    self.assertTrue((MATERIAL / target).exists())
                    if url.fragment:
                        self.assertIn(unquote(url.fragment), targets[target])


if __name__ == "__main__":
    unittest.main()
