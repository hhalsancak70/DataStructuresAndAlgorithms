package Structures;

//Node class for the Circular Doubly Linked List
class Node2<T> {
	T data;
	Node2<T> prev;
	Node2<T> next;

	// Constructor for creating a new node
	public Node2(T data) {
		this.data = data;
		this.prev = this.next = null;
	}
}

//Circular Doubly Linked List class
public class CDoublyLinkedList<T> {
	private Node2<T> header;

	// Constructor for creating an empty CDLL
	public CDoublyLinkedList() {
		header = new Node2<>(null); // Dummy header node
		header.prev = header;
		header.next = header;
	}

	// Function to append a node at the end
	public void append(T data) {
		Node2<T> newNode = new Node2<>(data);
		Node2<T> last = header.prev;
		// Adjust the pointers to insert the new node at the end
		newNode.next = header;
		newNode.prev = last;
		last.next = newNode;
		header.prev = newNode;
	}

	// Function to delete a node by value
	public void delete(T data) {
		Node2<T> current = header.next;
		// Traverse through the list to find the node with the given data
		while (current != header) {
			if (current.data.equals(data)) {
				current.prev.next = current.next;
				current.next.prev = current.prev;
				return; // Node deleted, exit
			}
			current = current.next;
		}
	}

	// Function to display the list in the required format
	public void display() {
		Node2<T> current = header.next;
		System.out.print("header <->");

		// Traverse and print all node data
		while (current != header) {
			System.out.print(" " + current.data + " <->");
			current = current.next;
		}

		System.out.println(" header");
	}

	// Main method to test the CDLL implementation
	public static void main(String[] args) {
		// Test with String type
		CDoublyLinkedList<String> StrCDLL = new CDoublyLinkedList<>();
		StrCDLL.append("hello");
		StrCDLL.append("from");
		StrCDLL.append("the earth");
		StrCDLL.display(); // Output: header <-> "hello" <-> "from" <-> "the earth" <-> header

		StrCDLL.delete("from");
		StrCDLL.display(); // Output: header <-> "hello" <-> "the earth" <-> header

		// Test with Integer type
		CDoublyLinkedList<Integer> IntCDLL = new CDoublyLinkedList<>();
		IntCDLL.append(4);
		IntCDLL.append(8);
		IntCDLL.append(15);
		IntCDLL.append(16);
		IntCDLL.display(); // Output: header <-> 4 <-> 8 <-> 15 <-> 16 <-> header

		IntCDLL.delete(8);
		IntCDLL.display(); // Output: header <-> 4 <-> 15 <-> 16 <-> header
	}
}