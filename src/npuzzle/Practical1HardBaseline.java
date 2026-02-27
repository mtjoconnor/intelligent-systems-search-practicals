package npuzzle;

import search.BreadthFirstFrontier;
import search.Frontier;
import search.GoalTest;
import search.GraphSearch;
import search.Node;
import search.Search;
import search.TreeSearch;

public class Practical1HardBaseline {
	public static void main(String[] args) {
		System.out.println("Practical 1 uninformed baselines on harder 8-puzzle");
		System.out.println();

		Tiles initialConfiguration = new Tiles(new int[][] {
			{ 7, 4, 2 },
			{ 8, 1, 3 },
			{ 5, 0, 6 }
		});
		GoalTest goalTest = new TilesGoalTest();

		Frontier treeFrontier = new BreadthFirstFrontier();
		Frontier graphFrontier = new BreadthFirstFrontier();

		runSearch("Breadth-first tree search baseline", new TreeSearch(treeFrontier), treeFrontier, initialConfiguration, goalTest);
		runSearch("Breadth-first graph search baseline", new GraphSearch(graphFrontier), graphFrontier, initialConfiguration, goalTest);
	}

	protected static void runSearch(String searchName, Search search, Frontier frontier, Tiles initialConfiguration, GoalTest goalTest) {
		System.out.println("=== " + searchName + " ===");
		Node solution = search.findSolution(new Node(null, null, initialConfiguration), goalTest);
		System.out.println("Solution depth: " + (solution == null ? "none" : Integer.toString(solution.depth)));
		System.out.println("Solution path cost: " + (solution == null ? "none" : Integer.toString(solution.pathCost)));
		System.out.println("Generated nodes: " + search.getGeneratedNodeCount());
		System.out.println("Maximum frontier size: " + frontier.getMaximumSize());
		System.out.println();
	}
}
