package search;

public class IterativeDeepeningTreeSearch implements Search {
	protected int generatedNodeCount;
	protected int maximumFrontierSize;

	public IterativeDeepeningTreeSearch() {
		this.generatedNodeCount = 0;
		this.maximumFrontierSize = 0;
	}

	public Node findSolution(Node root, GoalTest goalTest) {
		generatedNodeCount = 0;
		maximumFrontierSize = 0;
		if (root == null)
			return null;

		for (int depthLimit = 0; ; depthLimit++) {
			DepthFirstFrontier frontier = new DepthFirstFrontier();
			frontier.add(root);
			generatedNodeCount++;

			boolean cutoffOccurred = false;
			while (!frontier.isEmpty()) {
				Node node = frontier.remove();
				if (goalTest.isGoal(node.state)) {
					maximumFrontierSize = Math.max(maximumFrontierSize, frontier.getMaximumSize());
					return node;
				}

				if (node.depth < depthLimit) {
					for (Action action : node.state.getApplicableActions()) {
						State childState = node.state.getActionResult(action);
						Node child = new Node(node, action, childState);
						generatedNodeCount++;
						frontier.add(child);
					}
				}
				else if (!node.state.getApplicableActions().isEmpty()) {
					cutoffOccurred = true;
				}
			}

			maximumFrontierSize = Math.max(maximumFrontierSize, frontier.getMaximumSize());
			if (!cutoffOccurred)
				return null;
		}
	}

	public int getGeneratedNodeCount() {
		return generatedNodeCount;
	}

	public int getMaximumFrontierSize() {
		return maximumFrontierSize;
	}
}
