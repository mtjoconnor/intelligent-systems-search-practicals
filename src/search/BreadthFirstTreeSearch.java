package search;

public class BreadthFirstTreeSearch {
	public static Node findSolution(State initialConfiguration, GoalTest goalTest) {
		Search search = new TreeSearch(new BreadthFirstFrontier());
		return search.findSolution(new Node(null, null, initialConfiguration), goalTest);
	}
}
