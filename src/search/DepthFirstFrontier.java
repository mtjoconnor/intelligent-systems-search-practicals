package search;

import java.util.ArrayDeque;
import java.util.Deque;

public class DepthFirstFrontier implements Frontier {
	protected final Deque<Node> stack;
	protected int maximumSize;

	public DepthFirstFrontier() {
		this.stack = new ArrayDeque<Node>();
		this.maximumSize = 0;
	}

	public void add(Node node) {
		stack.addLast(node);
		maximumSize = Math.max(maximumSize, stack.size());
	}

	public void clear() {
		stack.clear();
	}

	public boolean isEmpty() {
		return stack.isEmpty();
	}

	public Node remove() {
		return stack.removeLast();
	}

	public int getMaximumSize() {
		return maximumSize;
	}
}
