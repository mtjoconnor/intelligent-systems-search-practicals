package npuzzle;

import search.BreadthFirstFrontier;
import search.DepthFirstFrontier;
import search.Frontier;
import search.GoalTest;
import search.GraphSearch;
import search.IterativeDeepeningTreeSearch;
import search.Node;
import search.Search;
import search.TreeSearch;

public class Practical1Comparison {
	public static void main(String[] args) {
		System.out.println("Practical 1 search comparison on 8-puzzle");
		System.out.println();

		Tiles initialConfiguration = new Tiles(new int[][] {
			{ 1, 2, 3 },
			{ 4, 5, 6 },
			{ 7, 0, 8 }
		});
		GoalTest goalTest = new TilesGoalTest();

		Frontier breadthTreeFrontier = new BreadthFirstFrontier();
		Frontier breadthGraphFrontier = new BreadthFirstFrontier();
		Frontier depthTreeFrontier = new DepthFirstFrontier();
		Frontier depthGraphFrontier = new DepthFirstFrontier();

		runSearch("Breadth-first tree search", new TreeSearch(breadthTreeFrontier), breadthTreeFrontier, initialConfiguration, goalTest);
		runSearch("Breadth-first graph search", new GraphSearch(breadthGraphFrontier), breadthGraphFrontier, initialConfiguration, goalTest);
		runSearch("Depth-first tree search", new TreeSearch(depthTreeFrontier), depthTreeFrontier, initialConfiguration, goalTest);
		runSearch("Depth-first graph search", new GraphSearch(depthGraphFrontier), depthGraphFrontier, initialConfiguration, goalTest);
		runIterativeDeepeningSearch(initialConfiguration, goalTest);
	}

	protected static void runSearch(String searchName, Search search, Frontier frontier, Tiles initialConfiguration, GoalTest goalTest) {
		System.out.println("=== " + searchName + " ===");
		Node root = new Node(null, null, initialConfiguration);
		Node solution = search.findSolution(root, goalTest);
		printResult(search, solution);
		System.out.println("Maximum frontier size: " + frontier.getMaximumSize());
		System.out.println();
	}

	protected static void runIterativeDeepeningSearch(Tiles initialConfiguration, GoalTest goalTest) {
		System.out.println("=== Iterative deepening tree search (optional) ===");
		IterativeDeepeningTreeSearch search = new IterativeDeepeningTreeSearch();
		Node root = new Node(null, null, initialConfiguration);
		Node solution = search.findSolution(root, goalTest);
		printResult(search, solution);
		System.out.println("Maximum frontier size: " + search.getMaximumFrontierSize());
		System.out.println();
	}

	protected static void printResult(Search search, Node solution) {
		new NPuzzlePrinting().printSolution(solution);
		System.out.println("Solution depth: " + (solution == null ? "none" : Integer.toString(solution.depth)));
		System.out.println("Solution path cost: " + (solution == null ? "none" : Integer.toString(solution.pathCost)));
		System.out.println("Generated nodes: " + search.getGeneratedNodeCount());
	}
}
