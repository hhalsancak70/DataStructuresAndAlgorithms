package Structures;

class Node4 {
	int val;
	Node4 next;

	// constructor
	Node4(int val) {
		this.val = val;
	}
}

public class ReverseSLL {
	public static Node4 reverseList(Node4 head) {
		if (head == null || head.next == null)
			return head; // Base case
		Node4 reversedHead = reverseList(head.next);
		head.next.next = head; // Reverse the link
		head.next = null;
		return reversedHead;
	}

	public static void main(String[] args) {
		Node4 head = new Node4(4);
		head.next = new Node4(6);
		head.next.next = new Node4(8);
		head.next.next.next = new Node4(10);
		head.next.next.next.next = new Node4(12);
		Node4 reversed = reverseList(head);
		System.out.print("header->");
		while (reversed != null) {
			System.out.print(reversed.val + "-> ");
			reversed = reversed.next;
		}
		System.out.print("null");
		// Output:12 10 8 6 4
	}
}
