package Structures;

//Node class for doubly linked list
class Node1<T> {
	T data;
	Node1<T> prev;
	Node1<T> next;

	public Node1(T data) {
		this.data = data;
		this.prev = null;
		this.next = null;
	}
}

//DoublyLinkedList class
public class DoublyLinkedList<T> {
	private Node1<T> header;
	private Node1<T> trailer;

	// Constructor to initialize header and trailer
	public DoublyLinkedList() {
		header = new Node1<>(null);
		trailer = new Node1<>(null);
		header.next = trailer;
		trailer.prev = header;
	}

	// Function to append data to the list
	public void append(T data) {
		Node1<T> newNode = new Node1<>(data);
		Node1<T> last = trailer.prev;
		last.next = newNode;
		newNode.prev = last;
		newNode.next = trailer;
		trailer.prev = newNode;
	}

	// Function to delete a node with the given data
	public void delete(T data) {
		Node1<T> current = header.next;
		while (current != trailer) {
			if (current.data.equals(data)) {
				current.prev.next = current.next;
				current.next.prev = current.prev;
				return;
			}
			current = current.next;
		}
	}

	// Function to display the elements of the list
	public void display() {
		Node1<T> current = header.next;
		System.out.print("header <-> ");
		while (current != trailer) {
			System.out.print(current.data);
			if (current.next != trailer) {
				System.out.print(" <-> ");
			}
			current = current.next;
		}
		System.out.println(" <-> trailer");
	}

	// Main method to test the doubly linked list
	public static void main(String[] args) {
		// Create a String type DLL
		DoublyLinkedList<String> StrDLL = new DoublyLinkedList<>();
		StrDLL.append("hello");
		StrDLL.append("from");
		StrDLL.append("the earth");
		StrDLL.display();
		StrDLL.delete("from");
		StrDLL.display();

		// Create an Integer type DLL
		DoublyLinkedList<Integer> IntDLL = new DoublyLinkedList<>();
		IntDLL.append(4);
		IntDLL.append(8);
		IntDLL.append(15);
		IntDLL.append(16);
		IntDLL.display();
		IntDLL.delete(8);
		IntDLL.display();
	}
}
