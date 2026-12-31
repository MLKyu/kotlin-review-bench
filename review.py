#!/usr/bin/env python3
"""Ask Claude to review every case, then grade the answers.

  python3 review.py results.jsonl [--model sonnet] [--repeat 1] [--start 0]

Each review is one question without tools. The reviewer sees one file and is told neither that a bug was planted nor which
version it is looking at. The same file is reviewed with and without the bug, so both misses and false alarms show.

Grading: a second question shows a judge the planted bug and one reported problem, and asks if they are the same defect.
"""
import argparse
import concurrent.futures
import difflib
import glob
import json
import os
import subprocess
import tempfile

HERE = os.path.dirname(os.path.abspath(__file__))
REVIEW = """Review this Kotlin file before it is merged. Report only defects: places where the code does not do what its own \
comments and names promise, or fails for inputs it should handle. Leave out style, naming, missing tests and ideas for \
improvement. If there is no defect, return an empty list.

%s"""
JUDGE = """A Kotlin file has a known bug. This is the fix:

%s

A reviewer reported this problem:

line %s: %s

Is the reviewer describing the bug that this fix repairs? Answer false if it is about something else, even if it is on the same line."""
FINDINGS = {"type": "object", "required": ["findings"], "properties": {"findings": {"type": "array", "items": {
    "type": "object", "required": ["line", "problem"], "properties": {"line": {"type": "integer"}, "problem": {"type": "string"}}}}}}
VERDICT = {"type": "object", "required": ["same"], "properties": {"same": {"type": "boolean"}}}


def ask(prompt, schema, model):
    with tempfile.TemporaryDirectory() as empty:
        r = subprocess.run(["claude", "-p", "--model", model, "--output-format", "json", "--json-schema", json.dumps(schema),
                            "--tools", "", "--setting-sources", "project", "--strict-mcp-config", "--no-session-persistence",
                            "--max-budget-usd", "0.5"],
                           input=prompt, cwd=empty, stdout=subprocess.PIPE, universal_newlines=True, timeout=300)
    answer = json.loads(r.stdout)
    if answer.get("is_error") or "structured_output" not in answer:
        raise RuntimeError(str(answer.get("result"))[:200])
    return answer["structured_output"], answer.get("total_cost_usd") or 0


def one(case, variant, n, model, judge):
    row = {"case": case, "variant": variant, "n": n, "model": model}
    text = {v: open(os.path.join(HERE, "cases", case, v + ".kt"), encoding="utf-8").read() for v in ("buggy", "fixed")}
    try:
        numbered = "\n".join("%3d  %s" % (i, l) for i, l in enumerate(text[variant].splitlines(), 1))
        found, usd = ask(REVIEW % numbered, FINDINGS, model)
        row.update(findings=found["findings"], usd=usd)
        if variant == "buggy":
            fix = "\n".join(difflib.unified_diff(text["buggy"].splitlines(), text["fixed"].splitlines(), "before", "after", "", "", 20))
            for f in row["findings"]:
                f["same"] = ask(JUDGE % (fix, f["line"], f["problem"]), VERDICT, judge)[0]["same"]
    except (RuntimeError, ValueError, subprocess.TimeoutExpired) as e:
        row["error"] = repr(e)
    return row


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("out")
    ap.add_argument("--model", default="sonnet")
    ap.add_argument("--judge", default="opus")
    ap.add_argument("--repeat", type=int, default=1)
    ap.add_argument("--start", type=int, default=0)
    a = ap.parse_args()
    cases = sorted(os.path.basename(d) for d in glob.glob(os.path.join(HERE, "cases", "*")))
    jobs = [(c, v, n) for n in range(a.start, a.start + a.repeat) for c in cases for v in ("buggy", "fixed")]
    with concurrent.futures.ThreadPoolExecutor(4) as pool, open(a.out, "a", encoding="utf-8") as out:
        for row in pool.map(lambda j: one(*j, model=a.model, judge=a.judge), jobs):
            out.write(json.dumps(row, ensure_ascii=False) + "\n")
            out.flush()


if __name__ == "__main__":
    main()
