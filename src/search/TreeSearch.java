package search;

public class TreeSearch implements Search {
	protected final Frontier frontier;
	protected int generatedNodeCount;

	public TreeSearch(Frontier frontier) {
		this.frontier = frontier;
		this.generatedNodeCount = 0;
	}

	public Node findSolution(Node root, GoalTest goalTest) {
		frontier.clear();
		generatedNodeCount = 0;
		if (root == null)
			return null;

		frontier.add(root);
		generatedNodeCount++;
		while (!frontier.isEmpty()) {
			Node node = frontier.remove();
			if (goalTest.isGoal(node.state))
				return node;

			for (Action action : node.state.getApplicableActions()) {
				State childState = node.state.getActionResult(action);
				Node child = new Node(node, action, childState);
				generatedNodeCount++;
				frontier.add(child);
			}
		}
		return null;
	}

	public int getGeneratedNodeCount() {
		return generatedNodeCount;
	}
}
