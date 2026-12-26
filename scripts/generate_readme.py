from pathlib import Path
from datetime import datetime
import re
import subprocess
import html

ROOT = Path(__file__).resolve().parents[1]
README = ROOT / "README.md"
START = "<!-- AUTO-GENERATED-START -->"
END = "<!-- AUTO-GENERATED-END -->"
FENCE = chr(96) * 3


def problem_title(path):
    name = re.sub(r"^Day\d+-", "", path.stem, flags=re.IGNORECASE)
    name = re.sub(r"(?<=[a-z0-9])(?=[A-Z])", " ", name)
    name = name.replace("_", " ").replace("-", " ")
    return re.sub(r"\s+", " ", name).strip()


def extract_question(path):
    """Read a Question: section from a leading Java block or // comment."""
    try:
        source = path.read_text(encoding="utf-8")
    except (OSError, UnicodeDecodeError):
        return ""

    source = source.lstrip("\ufeff\n\r\t ")
    comment = ""

    block = re.match(r"/\*\*?(.*?)\*/", source, flags=re.DOTALL)
    if block:
        comment = block.group(1)
    else:
        line_comment = re.match(r"(?:(?://).*?(?:\r?\n|$))+", source)
        if line_comment:
            comment = line_comment.group(0)

    if not comment:
        return ""

    cleaned_lines = []
    for line in comment.splitlines():
        line = re.sub(r"^\s*\* ?", "", line)
        line = re.sub(r"^\s*// ?", "", line)
        cleaned_lines.append(line.rstrip())

    cleaned = "\n".join(cleaned_lines)
    match = re.search(r"(?im)^\s*Question\s*:\s*(.*)$", cleaned)
    if not match:
        return ""

    return cleaned[match.start(1):].strip()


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
        match = re.match(r"Day(\d+)-", path.stem, re.IGNORECASE)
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
        questions = []
        for index, path in enumerate(files, 1):
            relative = path.relative_to(ROOT).as_posix()
            link = relative.replace(" ", "%20")
            title = problem_title(path)
            lines.append(f"| {index} | [{path.name}]({link}) | {title} |")
            question = extract_question(path)
            if question:
                questions.append((path.name, title, question))

        if questions:
            lines += ["", "### Problem Statements", ""]
            for filename, title, question in questions:
                safe_summary = html.escape(f"{filename} — {title}")
                safe_question = html.escape(question)
                lines += [
                    "<details>",
                    f"<summary>{safe_summary}</summary>",
                    "",
                    FENCE + "text",
                    safe_question,
                    FENCE,
                    "",
                    "</details>",
                    "",
                ]

        lines += ["", f"**Status:** Completed {len(files)} programs.", "", "---", ""]
        sections.extend(lines)

    return "\n".join(sections).rstrip(), len(groups), total


def main():
    current = README.read_text(encoding="utf-8")
    generated, day_count, program_count = build_sections()

    current = re.sub(
        r"(?m)^(\| Training Days \| )\d+(\s*\|)$",
        rf"\g<1>{day_count}\g<2>", current, count=1
    )
    current = re.sub(
        r"(?m)^(\| Programs Completed \| )\d+(\s*\|)$",
        rf"\g<1>{program_count}\g<2>", current, count=1
    )

    if START not in current or END not in current:
        raise SystemExit("README is missing the auto-generated markers.")

    before, rest = current.split(START, 1)
    _, after = rest.split(END, 1)
    updated = before + START + "\n" + generated + "\n" + END + after
    README.write_text(updated, encoding="utf-8")


if __name__ == "__main__":
    main()
