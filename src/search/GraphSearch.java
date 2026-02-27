package search;

import java.util.LinkedHashSet;
import java.util.Set;

public class GraphSearch implements Search {
	protected final Frontier frontier;
	protected int generatedNodeCount;

	public GraphSearch(Frontier frontier) {
		this.frontier = frontier;
		this.generatedNodeCount = 0;
	}

	public Node findSolution(Node root, GoalTest goalTest) {
		frontier.clear();
		generatedNodeCount = 0;
		if (root == null)
			return null;

		Set<State> explored = new LinkedHashSet<State>();
		Set<State> frontierStates = new LinkedHashSet<State>();

		frontier.add(root);
		frontierStates.add(root.state);
		generatedNodeCount++;

		while (!frontier.isEmpty()) {
			Node node = frontier.remove();
			frontierStates.remove(node.state);
			if (goalTest.isGoal(node.state))
				return node;

			if (explored.add(node.state)) {
				for (Action action : node.state.getApplicableActions()) {
					State childState = node.state.getActionResult(action);
					if (!explored.contains(childState) && !frontierStates.contains(childState)) {
						Node child = new Node(node, action, childState);
						generatedNodeCount++;
						frontier.add(child);
						frontierStates.add(childState);
					}
				}
			}
		}
		return null;
	}

	public int getGeneratedNodeCount() {
		return generatedNodeCount;
	}
}
