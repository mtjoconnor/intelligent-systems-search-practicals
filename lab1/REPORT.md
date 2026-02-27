# Practical 1 Report

## Checklist Coverage

### Task 1: Frontier abstraction
- Implemented `search.Frontier` with add/clear/isEmpty/remove/max-size methods.
- Implemented `search.DepthFirstFrontier`.
- Implemented `search.BreadthFirstFrontier`.

### Task 2: State equality
- Extended `search.State` with `equals(Object)` and `hashCode()`.
- Implemented equality/hash code in:
  - `npuzzle.Tiles`
  - `tour.TourState`

### Task 3: Search abstraction
- Implemented `search.Search` with `findSolution(...)` and generated-node metric.
- Implemented `search.TreeSearch`.
- Implemented `search.GraphSearch`.
- Added frontier max-size metric support through `search.Frontier#getMaximumSize`.

### Task 4 (Optional): Iterative deepening
- Implemented `search.IterativeDeepeningTreeSearch` (non-recursive, uses `DepthFirstFrontier`).
- Extended `search.Node` with `depth` and set it in constructor.

### Task 5: Efficiency comparison on n-puzzle
- Implemented runner: `npuzzle.Practical1Comparison`.
- The runner executes:
  - breadth-first tree search
  - breadth-first graph search
  - depth-first tree search
  - depth-first graph search
  - iterative deepening tree search (optional)
- Prints:
  - solution
  - generated nodes
  - maximum frontier size

## Results (Reference Run)

Configuration used: `[[1,2,3],[4,5,6],[7,0,8]]`

- Breadth-first tree: generated `10`, max frontier `7`
- Breadth-first graph: generated `8`, max frontier `5`
- Depth-first tree: generated `4`, max frontier `3`
- Depth-first graph: generated `4`, max frontier `3`
- Iterative deepening (optional): generated `5`, max frontier `3`

## Discussion

Graph search reduced generated nodes and frontier size versus tree search for breadth-first search because repeated states were filtered.  
For this specific near-goal puzzle, depth-first variants were cheapest because the move ordering reaches the goal immediately.  
Iterative deepening repeated shallow work and therefore generated slightly more nodes than depth-first graph/tree on this case.
