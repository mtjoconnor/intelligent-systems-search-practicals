package search;

import java.util.ArrayDeque;
import java.util.Deque;

public class BreadthFirstFrontier implements Frontier {
	protected final Deque<Node> queue;
	protected int maximumSize;

	public BreadthFirstFrontier() {
		this.queue = new ArrayDeque<Node>();
		this.maximumSize = 0;
	}

	public void add(Node node) {
		queue.addLast(node);
		maximumSize = Math.max(maximumSize, queue.size());
	}

	public void clear() {
		queue.clear();
	}

	public boolean isEmpty() {
		return queue.isEmpty();
	}

	public Node remove() {
		return queue.removeFirst();
	}

	public int getMaximumSize() {
		return maximumSize;
	}
}
