package Structures;

class Node9 {
	char data;
	int priority;
	Node9 next;

	public Node9(char d, int p) {
		data = d;
		priority = p;
		next = null;
	}
}

class LLPQ {
	private Node9 head;
	private int size;

	public LLPQ() {
		head = null;
		size = 0;
	}

	public void insert(char addedData, int priority) {
		Node9 newNode = new Node9(addedData, priority);
		if (head == null || priority < head.priority) {
			newNode.next = head;
			head = newNode;
		} else {
			Node9 current = head;
			while (current.next != null && priority >= current.next.priority) {
				current = current.next;
			}
			newNode.next = current.next;
			current.next = newNode;
		}
		size++;
	}

	public char removeMin() {
		if (isEmpty()) {
			throw new IllegalStateException("Priority Queue is empty. Cannot remove minimum element.");
		}
		Node9 temp = head;
		char removedData = temp.data;
		head = head.next;
		temp.next = null; // Disconnect the removed node
		size--;
		return removedData;
	}

	public char min() {
		if (isEmpty()) {
			throw new IllegalStateException("Priority Queue is empty. Cannot get minimum element.");
		}
		return head.data;
	}

	public int size() {
		return size;
	}

	public void printQueue() {
		Node9 current = head;
		while (current != null) {
			System.out.print("(" + current.data + "," + current.priority + ")");
			if (current.next != null) {
				System.out.print("->");
			}
			current = current.next;
		}
		System.out.println("NULL");
	}

	public boolean isEmpty() {
		return size == 0;
	}

	public static void main(String[] args) {
		// Creating and testing the given Priority Queue
		LLPQ pq = new LLPQ();
		pq.insert('A', 1);
		pq.insert('G', 2);
		pq.insert('U', 3);
		pq.insert('C', 4);
		pq.insert('E', 5);
		System.out.print("Priority Queue created: ");
		pq.printQueue();
		System.out.println("Removed element with highest priority: " + pq.removeMin());
		System.out.println("Minimum element in the Priority Queue: " + pq.min());
		System.out.println("Size of the Priority Queue: " + pq.size());
	}
}
