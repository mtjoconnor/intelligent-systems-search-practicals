package search;

import java.util.PriorityQueue;
import java.util.Comparator;

public class BestFirstFrontier implements Frontier {
	protected final PriorityQueue<Node> priorityQueue;
	protected final NodeFunction nodeFunction;
	protected int maximumSize;

	public BestFirstFrontier(NodeFunction nodeFunction) {
		this.nodeFunction = nodeFunction;
		this.priorityQueue = new PriorityQueue<Node>(new Comparator<Node>() {
			public int compare(Node node1, Node node2) {
				if (node1.value < node2.value)
					return -1;
				if (node1.value > node2.value)
					return 1;
				return 0;
			}
		});
		this.maximumSize = 0;
	}

	public void add(Node node) {
		node.value = nodeFunction.evaluate(node);
		priorityQueue.add(node);
		maximumSize = Math.max(maximumSize, priorityQueue.size());
	}

	public void clear() {
		priorityQueue.clear();
	}

	public boolean isEmpty() {
		return priorityQueue.isEmpty();
	}

	public Node remove() {
		return priorityQueue.remove();
	}

	public int getMaximumSize() {
		return maximumSize;
	}
}
