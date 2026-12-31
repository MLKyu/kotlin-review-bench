#!/usr/bin/env python3
"""Prove that every case is what it claims: check.kt must fail on buggy.kt and pass on fixed.kt.

  python3 verify.py            needs kotlinc on the PATH, or KOTLINC=/path/to/kotlinc
"""
import glob
import os
import re
import subprocess
import sys
import tempfile

HERE = os.path.dirname(os.path.abspath(__file__))
KOTLINC = os.environ.get("KOTLINC", "kotlinc")


def main():
    names = sorted(os.path.basename(d) for d in glob.glob(os.path.join(HERE, "cases", "*")))
    with tempfile.TemporaryDirectory() as tmp:
        runs = []
        for name in names:
            for variant in ("buggy", "fixed"):
                package = "c%s.%s" % (name[:2], variant)
                for source in (variant, "check"):
                    text = open(os.path.join(HERE, "cases", name, source + ".kt"), encoding="utf-8").read()
                    if source == "check":
                        text = "import support.eq\n" + text
                    with open(os.path.join(tmp, "%s.%s.kt" % (package, source)), "w", encoding="utf-8") as f:
                        f.write("package %s\n\n%s" % (package, text))
                runs.append('run("%s", "%s") { %s.check() }' % (name, variant, package))
        with open(os.path.join(tmp, "main.kt"), "w") as f:
            f.write("package support\n\nfun <T> eq(want: T, got: T) { if (want != got) throw AssertionError(\"want $want, got $got\") }\n"
                    "fun run(name: String, variant: String, check: () -> Unit) {\n"
                    "    val failure = try { check(); null } catch (e: Throwable) { e }\n"
                    "    println(\"$name|$variant|\" + (failure ?: \"pass\"))\n}\nfun main() {\n    " + "\n    ".join(runs) + "\n}\n")
        home = os.path.dirname(os.path.dirname(os.path.realpath(subprocess.check_output(["which", KOTLINC], universal_newlines=True).strip())))
        coroutines = os.path.join(home, "lib", "kotlinx-coroutines-core-jvm.jar")
        jar = os.path.join(tmp, "cases.jar")
        built = subprocess.run([KOTLINC, "-nowarn", "-cp", coroutines, "-include-runtime", "-d", jar] + sorted(glob.glob(tmp + "/*.kt")),
                               stdout=subprocess.PIPE, stderr=subprocess.STDOUT, universal_newlines=True)
        if built.returncode:
            sys.exit(re.sub(re.escape(tmp) + "/", "", built.stdout))
        java = os.path.join(os.environ["JAVA_HOME"], "bin", "java") if os.environ.get("JAVA_HOME") else "java"
        out = subprocess.run([java, "-cp", jar + os.pathsep + coroutines, "support.MainKt"], stdout=subprocess.PIPE,
                             universal_newlines=True, timeout=120).stdout
    wrong = 0
    for line in out.splitlines():
        name, variant, result = line.split("|", 2)
        ok = (result == "pass") == (variant == "fixed")
        wrong += not ok
        if variant == "buggy" or not ok:
            print("%s %-24s %-6s %s" % ("ok " if ok else "BAD", name, variant, result[:110]))
    print("%d cases, %d wrong" % (len(names), wrong))
    sys.exit(bool(wrong) or len(out.splitlines()) != 2 * len(names))


if __name__ == "__main__":
    main()
