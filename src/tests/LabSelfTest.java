package tests;

import npuzzle.MisplacedTilesHeuristicFunction;
import npuzzle.Movement;
import npuzzle.Tiles;
import npuzzle.TilesGoalTest;
import search.AStarFunction;
import search.Action;
import search.BestFirstFrontier;
import search.BreadthFirstFrontier;
import search.Frontier;
import search.GoalTest;
import search.GraphSearch;
import search.Node;
import search.NodeFunction;
import search.Search;
import search.TreeSearch;
import tour.Cities;
import tour.City;
import tour.SetUpRomania;
import tour.TourState;

public class LabSelfTest {
	public static void main(String[] args) {
		if (args.length == 0 || "all".equals(args[0])) {
			runAllChecks();
			return;
		}
		if ("invalid-action".equals(args[0])) {
			runInvalidActionCheck();
			return;
		}

		System.err.println("Unknown mode. Use: all or invalid-action");
		System.exit(2);
	}

	protected static void runAllChecks() {
		testTilesEquality();
		testTourStateEquality();
		testFrontierOrdering();
		testAStarFunction();
		testGraphSearchAvoidsDuplicates();
		System.out.println("PASS: all checks passed");
	}

	protected static void runInvalidActionCheck() {
		Tiles state = makeNearGoalTiles();
		try {
			state.getActionResult(new Action() {
				public int cost() {
					return 1;
				}
			});
			throw new AssertionError("Expected ClassCastException for invalid action type");
		}
		catch (ClassCastException expected) {
			System.out.println("PASS: caught ClassCastException for invalid action");
		}
	}

	protected static void testTilesEquality() {
		Tiles first = makeNearGoalTiles();
		Tiles second = makeNearGoalTiles();
		Tiles different = new Tiles(new int[][] {
			{ 1, 2, 3 },
			{ 4, 5, 6 },
			{ 0, 7, 8 }
		});

		assertTrue(first.equals(second), "Tiles equality should match identical layouts");
		assertTrue(first.hashCode() == second.hashCode(), "Equal tile states must have equal hash codes");
		assertTrue(!first.equals(different), "Different tile layouts should not be equal");
	}

	protected static void testTourStateEquality() {
		Cities romania = SetUpRomania.getRomaniaMapSmall();
		City bucharest = romania.getState("Bucharest");
		TourState first = new TourState(bucharest);
		TourState second = new TourState(bucharest);

		assertTrue(first.equals(second), "TourState equality should match identical states");
		assertTrue(first.hashCode() == second.hashCode(), "Equal tour states must have equal hash codes");
	}

	protected static void testFrontierOrdering() {
		Tiles base = makeNearGoalTiles();
		Node root = new Node(null, null, base);
		Node node1 = new Node(root, Movement.UP, base.getActionResult(Movement.UP));
		Node node2 = new Node(root, Movement.LEFT, base.getActionResult(Movement.LEFT));
		Node node3 = new Node(root, Movement.RIGHT, base.getActionResult(Movement.RIGHT));

		Frontier breadthFirst = new BreadthFirstFrontier();
		breadthFirst.add(node1);
		breadthFirst.add(node2);
		breadthFirst.add(node3);
		assertTrue(breadthFirst.remove() == node1, "Breadth-first frontier should remove earliest node");
		assertTrue(breadthFirst.remove() == node2, "Breadth-first frontier should keep FIFO order");
		assertTrue(breadthFirst.remove() == node3, "Breadth-first frontier should remove last enqueued node last");

		Frontier bestFirst = new BestFirstFrontier(new NodeFunction() {
			public int evaluate(Node node) {
				return node.depth;
			}
		});
		Node deepNode = new Node(node1, Movement.DOWN, node1.state.getActionResult(Movement.DOWN));
		bestFirst.add(deepNode);
		bestFirst.add(node1);
		assertTrue(bestFirst.remove() == node1, "Best-first frontier should prioritize lower node values");
	}

	protected static void testAStarFunction() {
		NodeFunction heuristic = new MisplacedTilesHeuristicFunction();
		AStarFunction aStarFunction = new AStarFunction(heuristic);
		Tiles start = makeNearGoalTiles();
		Node root = new Node(null, null, start);
		Node child = new Node(root, Movement.RIGHT, start.getActionResult(Movement.RIGHT));
		int expected = child.pathCost + heuristic.evaluate(child);
		assertTrue(aStarFunction.evaluate(child) == expected, "A* function should compute g(n) + h(n)");
	}

	protected static void testGraphSearchAvoidsDuplicates() {
		GoalTest goalTest = new TilesGoalTest();
		Tiles initialState = makeNearGoalTiles();

		Frontier treeFrontier = new BreadthFirstFrontier();
		Search treeSearch = new TreeSearch(treeFrontier);
		Node treeSolution = treeSearch.findSolution(new Node(null, null, initialState), goalTest);

		Frontier graphFrontier = new BreadthFirstFrontier();
		Search graphSearch = new GraphSearch(graphFrontier);
		Node graphSolution = graphSearch.findSolution(new Node(null, null, initialState), goalTest);

		assertTrue(treeSolution != null, "Tree search should find a solution");
		assertTrue(graphSolution != null, "Graph search should find a solution");
		assertTrue(graphSearch.getGeneratedNodeCount() <= treeSearch.getGeneratedNodeCount(),
			"Graph search should not generate more nodes than tree search on this puzzle");
	}

	protected static Tiles makeNearGoalTiles() {
		return new Tiles(new int[][] {
			{ 1, 2, 3 },
			{ 4, 5, 6 },
			{ 7, 0, 8 }
		});
	}

	protected static void assertTrue(boolean condition, String message) {
		if (!condition)
			throw new AssertionError(message);
	}
}
