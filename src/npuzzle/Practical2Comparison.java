package npuzzle;

import search.AStarFunction;
import search.BestFirstFrontier;
import search.Frontier;
import search.GoalTest;
import search.GraphSearch;
import search.Node;
import search.NodeFunction;
import search.Search;
import search.TreeSearch;

public class Practical2Comparison {
	public static void main(String[] args) {
		System.out.println("Practical 2 A* comparison on 8-puzzle");
		System.out.println();

		Tiles initialConfiguration = new Tiles(new int[][] {
			{ 7, 4, 2 },
			{ 8, 1, 3 },
			{ 5, 0, 6 }
		});
		GoalTest goalTest = new TilesGoalTest();
		NodeFunction heuristicFunction = new MisplacedTilesHeuristicFunction();
		NodeFunction aStarFunction = new AStarFunction(heuristicFunction);

		Frontier treeFrontier = new BestFirstFrontier(aStarFunction);
		Frontier graphFrontier = new BestFirstFrontier(aStarFunction);

		runSearch("A* tree search", new TreeSearch(treeFrontier), treeFrontier, initialConfiguration, goalTest);
		runSearch("A* graph search", new GraphSearch(graphFrontier), graphFrontier, initialConfiguration, goalTest);
	}

	protected static void runSearch(String searchName, Search search, Frontier frontier, Tiles initialConfiguration, GoalTest goalTest) {
		System.out.println("=== " + searchName + " ===");
		Node root = new Node(null, null, initialConfiguration);
		Node solution = search.findSolution(root, goalTest);
		new NPuzzlePrinting().printSolution(solution);
		System.out.println("Solution depth: " + (solution == null ? "none" : Integer.toString(solution.depth)));
		System.out.println("Solution path cost: " + (solution == null ? "none" : Integer.toString(solution.pathCost)));
		System.out.println("Generated nodes: " + search.getGeneratedNodeCount());
		System.out.println("Maximum frontier size: " + frontier.getMaximumSize());
		System.out.println();
	}
}
