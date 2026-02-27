package tour;

import java.util.Set;

import search.AStarFunction;
import search.BestFirstFrontier;
import search.Frontier;
import search.GoalTest;
import search.GraphSearch;
import search.Node;
import search.NodeFunction;
import search.Search;
import search.TreeSearch;

public class Practical2OptionalRomaniaComparison {
	public static void main(String[] args) {
		System.out.println("Practical 2 optional A* comparison on Romania tour");
		System.out.println();

		Cities romania = SetUpRomania.getRomaniaMapSmall();
		City startCity = romania.getState("Bucharest");
		Set<City> citiesToVisit = romania.getAllCities();

		GoalTest goalTest = new TourGoalTest(citiesToVisit, startCity);
		NodeFunction heuristic = new RomaniaTourHeuristicFunction(citiesToVisit, startCity);
		NodeFunction aStarFunction = new AStarFunction(heuristic);

		Frontier treeFrontier = new BestFirstFrontier(aStarFunction);
		Frontier graphFrontier = new BestFirstFrontier(aStarFunction);

		runSearch("A* tree search (optional)", new TreeSearch(treeFrontier), treeFrontier, startCity, goalTest);
		runSearch("A* graph search (optional)", new GraphSearch(graphFrontier), graphFrontier, startCity, goalTest);
	}

	protected static void runSearch(String searchName, Search search, Frontier frontier, City startCity, GoalTest goalTest) {
		System.out.println("=== " + searchName + " ===");
		Node root = new Node(null, null, new TourState(startCity));
		Node solution = search.findSolution(root, goalTest);
		new TourPrinting().printSolution(solution);
		System.out.println("Solution depth: " + (solution == null ? "none" : Integer.toString(solution.depth)));
		System.out.println("Solution path cost: " + (solution == null ? "none" : Integer.toString(solution.pathCost)));
		System.out.println("Generated nodes: " + search.getGeneratedNodeCount());
		System.out.println("Maximum frontier size: " + frontier.getMaximumSize());
		System.out.println();
	}
}
