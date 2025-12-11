package Structures;

//Node Class (Position is equivalent to Node)
class Node6<E> {
	E element;
	Node6<E> prev, next;

	public Node6(E element, Node6<E> prev, Node6<E> next) {
		this.element = element;
		this.prev = prev;
		this.next = next;
	}

	public E getElement() {
		return element;
	}
}

//DLL Class (Doubly Linked List)
class DLL<E> {
	protected Node6<E> header, trailer; // Sentinel nodes
	protected int size = 0;

	public DLL() {
		header = new Node6<>(null, null, null);
		trailer = new Node6<>(null, header, null);
		header.next = trailer;
	}

	public int getSize() {
		return size;
	}

	public boolean isEmpty() {
		return size == 0;
	}
}

//DLLPositionalList Class
public class DLLPositionalList<E> extends DLL<E> {
	public Node6<E> addFirst(E element) {
		Node6<E> newNode = new Node6<>(element, header, header.next);
		if (!isEmpty())
			header.next.prev = newNode;
		header.next = newNode;
		if (size == 0)
			trailer.prev = newNode;
		size++;
		return newNode;
	}

	public Node6<E> addLast(E element) {
		Node6<E> newNode = new Node6<>(element, trailer.prev, trailer);
		if (!isEmpty())
			trailer.prev.next = newNode;
		trailer.prev = newNode;
		if (size == 0)
			header.next = newNode;
		size++;
		return newNode;
	}

	public Node6<E> addAfter(Node6<E> node, E element) {
		if (node == trailer)
			throw new IllegalArgumentException("Cannot add after the trailer");
		Node6<E> newNode = new Node6<>(element, node, node.next);
		if (node.next != null)
			node.next.prev = newNode;
		node.next = newNode;
		if (node == trailer.prev)
			trailer.prev = newNode;
		size++;
		return newNode;
	}

	public Node6<E> addBefore(Node6<E> node, E element) {
		if (node == header)
			throw new IllegalArgumentException("Cannot add before the header");
		Node6<E> newNode = new Node6<>(element, node.prev, node);
		if (node.prev != null)
			node.prev.next = newNode;
		node.prev = newNode;
		if (node == header.next)
			header.next = newNode;
		size++;
		return newNode;
	}

	public Node6<E> first() {
		return isEmpty() ? null : header.next;
	}

	public Node6<E> last() {
		return isEmpty() ? null : trailer.prev;
	}

	public E remove(Node6<E> node) {
		if (node == header || node == trailer)
			throw new IllegalArgumentException("Cannot remove sentinel nodes");
		Node6<E> prevNode = node.prev;
		Node6<E> nextNode = node.next;
		if (prevNode != null)
			prevNode.next = nextNode;
		if (nextNode != null)
			nextNode.prev = prevNode;
		if (node == header.next)
			header.next = nextNode;
		if (node == trailer.prev)
			trailer.prev = prevNode;
		size--;
		return node.element;
	}

	public E set(Node6<E> node, E newValue) {
		E oldValue = node.element;
		node.element = newValue;
		return oldValue;
	}

	public void printPositionalList() {
		Node6<E> current = header.next;
		while (current != trailer) {
			System.out.print(current.getElement() + (current.next != trailer ? ", " : ""));
			current = current.next;
		}
		System.out.println();
	}

	// Main for Testing
	public static void main(String[] args) {
		DLLPositionalList<Integer> list = new DLLPositionalList<>();
		// Test cases as per the example
		Node6<Integer> p1 = list.addFirst(10); // Add 10 at the beginning

		list.addFirst(20); // Add 20 at the beginning
		list.addFirst(30); // Add 30 at the beginning
		list.addLast(40); // Add 40 at the end
		list.printPositionalList(); // Expected: 30, 20, 10, 40
		list.remove(list.last()); // Remove the last (40)
		list.remove(list.first()); // Remove the first (30)
		list.printPositionalList(); // Expected: 20, 10
		System.out.println("First: " + list.first().getElement()); // Expected: 20
		System.out.println("Last: " + list.last().getElement()); // Expected: 10
	}
}