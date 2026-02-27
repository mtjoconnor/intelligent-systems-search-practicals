package search;

public class Node {
	public final Node parent;
	public final Action action;
	public final State state;
	public final int depth;
	public final int pathCost;
	public int value;
	
	public Node(Node parent, Action action, State state) {
		this.parent = parent;
		this.action = action;
		this.state = state;
		if (parent == null) {
			this.depth = 0;
			this.pathCost = 0;
		}
		else {
			this.depth = parent.depth + 1;
			this.pathCost = parent.pathCost + action.cost();
		}
		this.value = 0;
	}
}
