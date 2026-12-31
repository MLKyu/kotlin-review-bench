# kotlin-review-bench

Does an AI code reviewer find the bug, and does it leave correct code alone?

20 short Kotlin files, each in two versions: one with a planted bug and one without. A check proves the difference: it
fails on `buggy.kt` and passes on `fixed.kt` for all 20. The reviewer sees one file at a time and is told neither that a
bug was planted nor which version it has.

## Results

2026-12-31, two reviews of every file per model, through Claude Code.

| Model | Planted bugs found | Correct files left alone | Cost |
|---|---|---|---|
| Haiku | 40 of 40 | 27 of 40 | $0.09 |
| Sonnet | 40 of 40 | 34 of 40 | $1.31 |
| Opus | 40 of 40 | **40 of 40** | $2.34 |

- **Finding these bugs was not the hard part.** All three found every one, so this set is too easy to rank them by that.
- **The difference is noise.** Most remarks on correct files are true in theory and useless in practice, such as an
  overflow in a download larger than 90 petabytes. Someone still has to read them.

## What went wrong the first time

In the first round Opus left only 32 of 40 correct files alone. Reading its remarks showed that it was often right: some of
our "correct" files had real problems we had not planted, such as a daily limit that never resets. We fixed or clarified
seven cases, proved all 20 again, and repeated everything. The first round is kept in [results/round-1](results/round-1).

## Limits

- The seven cases were changed **after** reading the reviewers' remarks. That makes the second column look better than it
  would on code the models had no part in cleaning.
- The cases were written with Claude, reviewed by Claude, and matched to the planted bug by Claude (Opus). Only the checks
  are independent of a model.
- Files of 10 to 40 lines whose comments state what should happen. Real changes are longer and say less.
- 20 cases, two reviews each. Small differences mean nothing.

## Run it

```bash
KOTLINC=/path/to/kotlinc python3 verify.py      # prove the cases
python3 review.py mine.jsonl --model haiku      # 40 reviews on your account
python3 summarize.py mine.jsonl --details       # scores, and every remark on correct code
```
