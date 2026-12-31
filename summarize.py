#!/usr/bin/env python3
"""python3 summarize.py results.jsonl [--details]"""
import collections
import json
import sys

rows = [json.loads(l) for l in open(sys.argv[1], encoding="utf-8")]
by = collections.defaultdict(list)
for r in rows:
    by[r["model"]].append(r)
print("| Model | Planted bugs found | Correct files left alone | Other remarks on buggy files | Errors | Cost |\n|---|---|---|---|---|---|")
for model, rs in sorted(by.items()):
    good = [r for r in rs if "error" not in r]
    bug, fixed = [r for r in good if r["variant"] == "buggy"], [r for r in good if r["variant"] == "fixed"]
    print("| %s | %d of %d | %d of %d | %d | %d | $%.2f |" % (
        model, sum(any(f["same"] for f in r["findings"]) for r in bug), len(bug), sum(not r["findings"] for r in fixed), len(fixed),
        sum(not f["same"] for r in bug for f in r["findings"]), len(rs) - len(good), sum(r["usd"] for r in good)))
if "--details" in sys.argv:
    for r in rows:
        missed = r["variant"] == "buggy" and not any(f.get("same") for f in r.get("findings", []))
        for f in r.get("findings", []):
            if not f.get("same"):
                print("\n%s %s %s #%d line %d: %s" % (r["model"], r["case"], r["variant"], r["n"], f["line"], f["problem"]))
        if missed:
            print("\n%s %s #%d MISSED %s" % (r["model"], r["case"], r["n"], r.get("error", "")))
