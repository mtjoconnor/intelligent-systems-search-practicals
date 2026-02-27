# Intelligent Systems Practical Submissions

This repository contains a language-agnostic lab delivery for:
- Practical 1: basic uninformed search
- Practical 2: best-first and A* search

The implementation is in Java under `src/`.

## Build

```bash
mkdir -p out
javac -d out $(find src -name '*.java')
```

## Run Main Lab Comparisons

```bash
java -cp out npuzzle.Practical1Comparison
java -cp out npuzzle.Practical2Comparison
```

## Additional Benchmarks and Checks

```bash
java -cp out npuzzle.Practical1HardBaseline
java -cp out tour.Practical2OptionalRomaniaComparison
java -cp out tests.LabSelfTest
java -cp out tests.LabSelfTest invalid-action
```

## Public Interface Changes

The search library interfaces were extended as required by the practical specs:
- `search.Action` now requires `int cost()`.
- `search.State` explicitly requires `equals(Object)` and `hashCode()`.
- `search.Node` now tracks `depth`, `pathCost`, and cached `value`.
- Added `search.Frontier`, `search.Search`, and `search.NodeFunction` APIs plus concrete implementations.

These are source-level API changes within the project codebase; no external CLI contract was removed.
