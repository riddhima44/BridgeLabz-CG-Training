from pathlib import Path
from datetime import datetime
import re
import subprocess

ROOT = Path(__file__).resolve().parents[1]
README = ROOT / "README.md"
START = "<!-- AUTO-GENERATED-START -->"
END = "<!-- AUTO-GENERATED-END -->"


def problem_title(path):
    name = re.sub(r"^Day\\d+-", "", path.stem)
    name = re.sub(r"(?<=[a-z0-9])(?=[A-Z])", " ", name)
    name = name.replace("_", " ").replace("-", " ")
    return re.sub(r"\\s+", " ", name).strip()


def file_date(path):
    try:
        value = subprocess.check_output(
            ["git", "log", "-1", "--format=%cs", "--", str(path.relative_to(ROOT))],
            cwd=ROOT, text=True
        ).strip()
        if value:
            return datetime.strptime(value, "%Y-%m-%d").strftime("%d-%m-%Y")
    except (subprocess.CalledProcessError, ValueError):
        pass
    return "Date not available"


def build_sections():
    groups = {}
    for path in ROOT.rglob("*.java"):
        if any(part in {".git", ".github"} for part in path.parts):
            continue
        match = re.match(r"Day(\\d+)-", path.stem, re.IGNORECASE)
        if not match:
            continue
        day = int(match.group(1))
        groups.setdefault(day, []).append(path)

    sections = []
    total = 0
    for day in sorted(groups):
        files = sorted(groups[day], key=lambda p: p.name.lower())
        total += len(files)
        dates = [file_date(path) for path in files]
        date = next((d for d in dates if d != "Date not available"), "Date not available")

        lines = [
            f"## Day {day} – Java Programming Practice",
            "",
            f"**Date:** {date}",
            "",
            "### Programs Completed",
            "",
            "| S.No. | File Name | Problem Name |",
            "|:---:|---|---|",
        ]
        for index, path in enumerate(files, 1):
            relative = path.relative_to(ROOT).as_posix()
            link = relative.replace(" ", "%20")
            lines.append(
                f"| {index} | [{path.name}]({link}) | {problem_title(path)} |"
            )
        lines += ["", f"**Status:** Completed {len(files)} programs.", "", "---", ""]
        sections.extend(lines)

    return "\\n".join(sections).rstrip(), len(groups), total


def main():
    current = README.read_text(encoding="utf-8") if README.exists() else (
        "# BridgeLabz-CG-Training\\n\\n"
        "A day-wise record of my Java programming practice during BridgeLabz training.\\n\\n"
        "## Training Progress\\n\\n"
        "| Details | Count |\\n|---|:---:|\\n"
        "| Training Days | 0 |\\n| Programs Completed | 0 |\\n"
        "| Programming Language | Java |\\n\\n---\\n\\n"
        f"{START}\\n{END}\\n"
    )

    generated, day_count, program_count = build_sections()
    current = re.sub(
        r"(?<=\\| Training Days \\| )\\d+(?= \\|)",
        str(day_count), current, count=1
    )
    current = re.sub(
        r"(?<=\\| Programs Completed \\| )\\d+(?= \\|)",
        str(program_count), current, count=1
    )

    if START not in current or END not in current:
        raise SystemExit("README is missing the auto-generated markers.")

    before, rest = current.split(START, 1)
    _, after = rest.split(END, 1)
    updated = before + START + "\\n" + generated + "\\n" + END + after
    README.write_text(updated, encoding="utf-8")


if __name__ == "__main__":
    main()
