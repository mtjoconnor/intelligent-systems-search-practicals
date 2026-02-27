# Practical 2 Report

## Checklist Coverage

### Task 1: Best-first search support
- Added `search.NodeFunction` interface.
- Extended `search.Node` with cached node value field (`value`).
- Implemented `search.BestFirstFrontier` using `PriorityQueue` and `NodeFunction`.

### Task 2: A* node function
- Extended `search.Action` with `cost()`.
- Implemented action costs in:
  - `npuzzle.Movement` (unit cost)
  - `tour.Road` (road length; optional domain)
- Extended `search.Node` with path cost (`pathCost`) and constructor logic for `g(n)`.
- Implemented `search.AStarFunction` to compute `g(n) + h(n)`.

### Task 2 (n-puzzle heuristic)
- Implemented `npuzzle.MisplacedTilesHeuristicFunction`.

### Task 3 (Optional): Romania tour heuristic
- Implemented `tour.RomaniaTourHeuristicFunction` using:
  - current city -> furthest remaining required city
  - furthest required city -> goal city

### Task 4: A* efficiency comparison
- Implemented required runner: `npuzzle.Practical2Comparison`:
  - A* tree search
  - A* graph search
- Added baseline runner for direct comparison against uninformed search values from Practical 1 on the same harder puzzle:
  - `npuzzle.Practical1HardBaseline`
- Added optional Romania runner:
  - `tour.Practical2OptionalRomaniaComparison`

## Results (Reference Run)

### Required n-puzzle A*
Configuration: `[[7,4,2],[8,1,3],[5,0,6]]`

- A* tree: depth `13`, generated `964`, max frontier `613`
- A* graph: depth `13`, generated `224`, max frontier `91`

### Practical 1 baselines on same harder puzzle

- Breadth-first tree baseline: depth `13`, generated `2298274`, max frontier `1473871`
- Breadth-first graph baseline: depth `13`, generated `4359`, max frontier `1592`

### Optional Romania tour A* (small map)

- A* tree: depth `12`, path cost `1392`, generated `235`, max frontier `142`
- A* graph: depth `12`, path cost `1392`, generated `141`, max frontier `72`

## Discussion

On the harder n-puzzle, A* with misplaced-tiles heuristic cut search effort sharply versus uninformed breadth-first baselines, especially in graph mode.  
A* graph search reduced generated nodes from `4359` (BFS graph baseline) to `224`, and maximum frontier from `1592` to `91`, while preserving the same solution depth.  
A* tree search still improved dramatically over BFS tree search (`964` vs `2298274` generated nodes), showing the value of heuristic guidance even without duplicate-state filtering.
