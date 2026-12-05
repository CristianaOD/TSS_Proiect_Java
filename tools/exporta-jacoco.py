"""Exportă rapoartele JaCoCo după rularea celor patru profiluri Maven."""
from pathlib import Path
import xml.etree.ElementTree as ET
from zipfile import ZipFile, ZIP_DEFLATED

root = Path(__file__).resolve().parents[1]
out = root / "docs" / "jacoco"
out.mkdir(exist_ok=True)
profiles = {"echivalenta": "Clase de echivalență", "frontiera": "Valori de frontieră",
            "cauza-efect": "Graf cauză–efect", "mcdc": "MC/DC"}
source = (root / "src/main/java/tss/PatratPerfect.java").read_text("utf-8").splitlines()


def ratio(covered, missed):
    total = int(covered) + int(missed)
    return f"{covered}/{total}" if total else "–"


with ZipFile(out / "rapoarte.zip", "w", ZIP_DEFLATED) as archive:
    for profile, title in profiles.items():
        folder = root / "target/site/jacoco" / profile
        report = ET.parse(folder / "jacoco.xml")
        cls = report.find(".//class[@name='tss/PatratPerfect']")
        rows = [f"# JaCoCo · {title}", "",
                f"Date din `jacoco.xml` pentru `mvn -P{profile} verify`. Valorile indică elementele acoperite din total. Semnul „–” indică absența ramurilor.", "",
                "| Metodă | Instrucțiuni | Linii | Ramuri |", "|---|---:|---:|---:|"]
        for item in [*cls.findall("method"), cls]:
            name = "Total clasă" if item is cls else item.get("name").replace("<init>", "Constructor implicit")
            counts = {c.get("type"): ratio(c.get("covered"), c.get("missed")) for c in item.findall("counter")}
            rows.append(f"| {name} | {counts['INSTRUCTION']} | {counts['LINE']} | {counts.get('BRANCH','–')} |")
        rows += ["", "## Acoperire pe linie", "", "| Linie | Cod Java | Instrucțiuni | Ramuri |", "|---:|---|---:|---:|"]
        for line in report.findall(".//sourcefile[@name='PatratPerfect.java']/line"):
            n = int(line.get("nr"))
            code = source[n-1].strip().replace("|", "\\|")
            rows.append(f"| {n} | `{code}` | {ratio(line.get('ci'),line.get('mi'))} | {ratio(line.get('cb'),line.get('mb'))} |")
        rows += ["", "## Raport HTML interactiv", "",
                 f"Deschide [arhiva celor patru rapoarte](rapoarte.zip), apasă **Download raw file**, extrage tot conținutul și deschide `{profile}/index.html` în browser.", ""]
        (out / f"{profile}.md").write_text("\n".join(rows), encoding="utf-8")
        for path in folder.rglob("*"):
            if path.is_file():
                data = path.read_bytes()
                if path.suffix in (".html", ".xml"):
                    for session in report.findall("sessioninfo"):
                        data = data.replace(session.get("id").encode(), profile.encode())
                archive.writestr(path.relative_to(folder.parent).as_posix(), data)
