from html.parser import HTMLParser
from pathlib import Path
import unittest


class Audit(HTMLParser):
    def __init__(self): super().__init__(); self.labels=[]; self.ids=set(); self.main=0; self.title=False
    def handle_starttag(self,tag,attrs):
        a=dict(attrs)
        if "id" in a: self.ids.add(a["id"])
        if tag=="label": self.labels.append(a.get("for"))
        if tag=="main": self.main+=1
    def handle_data(self,data):
        if data.strip()=="Profile settings": self.title=True


class MarkupTests(unittest.TestCase):
    def test_semantics_and_label_target(self):
        parser=Audit(); parser.feed(Path(__file__).parents[1].joinpath("profile.html").read_text())
        self.assertEqual(parser.main,1); self.assertIn("display-name",parser.ids); self.assertIn("display-name",parser.labels)
    def test_document_has_language_and_viewport(self):
        source=Path(__file__).parents[1].joinpath("profile.html").read_text()
        self.assertIn('<html lang="en">',source); self.assertIn('name="viewport"',source)


if __name__ == "__main__": unittest.main()
