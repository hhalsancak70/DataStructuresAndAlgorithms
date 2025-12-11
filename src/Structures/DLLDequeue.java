package Structures;

//Node class for Doubly Linked List
class Node5<E> {
	E data;
	Node5<E> prev;
	Node5<E> next;

	public Node5(E data) {
		this.data = data;
		this.prev = null;
		this.next = null;
	}
}

//Doubly Linked List-based Dequeue class
public class DLLDequeue<E> {
	private Node5<E> head;
	private Node5<E> tail;
	private int size;

	public DLLDequeue() {
		this.head = null;
		this.tail = null;
		this.size = 0;
	}

	// Add an element to the front
	public void addFirst(E element) {
		Node5<E> newNode = new Node5<>(element);
		if (isEmpty()) {
			head = tail = newNode;
		} else {
			newNode.next = head;
			head.prev = newNode;
			head = newNode;
		}
		size++;
	}

	// Add an element to the back
	public void addLast(E element) {
		Node5<E> newNode = new Node5<>(element);
		if (isEmpty()) {
			head = tail = newNode;
		} else {
			newNode.prev = tail;
			tail.next = newNode;
			tail = newNode;
		}
		size++;
	}

	// Remove and return the element at the front
	public E removeFirst() {
		if (isEmpty()) {
			System.out.println("Dequeue is empty");
		}
		E data = head.data;
		head = head.next;
		if (head == null) {
			tail = null;
		} else {
			head.prev = null;
		}
		size--;
		return data;
	}

	// Remove and return the element at the back
	public E removeLast() {
		if (isEmpty()) {
			System.out.println("Dequeue is empty");
		}
		E data = tail.data;
		tail = tail.prev;
		if (tail == null) {
			head = null;
		} else {
			tail.next = null;
		}
		size--;
		return data;
	}

	// Return the element at the front
	public E first() {
		if (isEmpty()) {
			System.out.println("Dequeue is empty");
		}
		return head.data;
	}

	// Return the element at the back
	public E last() {
		if (isEmpty()) {
			System.out.println("Dequeue is empty");
		}
		return tail.data;
	}

	// Return the size of the dequeue
	public int size() {
		return size;
	}

	// Check if the dequeue is empty
	public boolean isEmpty() {
		return size == 0;
	}

	// Print the elements in the dequeue
	public void printDequeue() {
		Node5<E> current = head;
		while (current != null) {
			System.out.print(current.data + " ");
			current = current.next;
		}
		System.out.println();
	}

	// Test all methods in the main function
	public static void main(String[] args) {
		DLLDequeue<Integer> dequeue = new DLLDequeue<>();
		dequeue.addFirst(10); // 10
		dequeue.addFirst(20); // 20, 10
		dequeue.addFirst(30); // 30, 20, 10
		dequeue.addLast(40); // 30, 20, 10, 40
		dequeue.printDequeue(); // 30 20 10 40
		System.out.println("Removed First: " + dequeue.removeFirst()); // Removes 30
		System.out.println("Removed Last: " + dequeue.removeLast()); // Removes 40
		dequeue.printDequeue(); // 20 10
		System.out.println("First Element: " + dequeue.first()); // 20
		System.out.println("Last Element: " + dequeue.last()); // 10
		System.out.println("Size: " + dequeue.size()); // 2
		System.out.println("Is Empty: " + dequeue.isEmpty()); // false
	}
}
