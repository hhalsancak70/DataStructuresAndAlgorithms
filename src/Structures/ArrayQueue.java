package Structures;

public class ArrayQueue {
	// Implement String ArrayQueue class
	private String[] queue;
	private int front;
	private int rear;
	private int capacity;
	private int count;

	// Constructor to initialize queue
	public ArrayQueue(int size) {
		queue = new String[size];
		capacity = size;
		front = 0;
		rear = -1;
		count = 0;
	}

	// Implement enqueue(String S) to insert element S at the end of the queue
	public void enqueue(String s) {
		if (count == capacity) {
			System.out.println("Queue Overflow");
			return;
		}
		rear = (rear + 1) % capacity;
		queue[rear] = s;
		count++;
	}

	// Implement dequeue() to remove and return the element at the front of the
	// queue
	public String dequeue() {
		if (isEmpty()) {
			System.out.println("Queue Underflow");
			return null;
		}
		String item = queue[front];
		front = (front + 1) % capacity;
		count--;
		return item;
	}

	// Implement size() to return the number of elements in the queue
	public int size() {
		return count;
	}

	// Implement isEmpty() to check if the queue is empty
	public boolean isEmpty() {
		return count == 0;
	}

	// Implement printQueue() to print the elements in the queue
	public void printQueue() {
		if (isEmpty()) {
			System.out.println("Queue is empty");
			return;
		}
		for (int i = 0; i < count; i++) {
			System.out.print(queue[(front + i) % capacity] + " ");
		}
		System.out.println();
	}

	// Test all functions in the main method
	public static void main(String[] args) {
		ArrayQueue queue = new ArrayQueue(5);
		queue.enqueue("10"); // Add 10
		queue.enqueue("20"); // Add 20
		queue.enqueue("30"); // Add 30
		queue.enqueue("40"); // Add 40
		queue.printQueue(); // Should print 10 20 30 40
		queue.dequeue(); // Remove 10
		queue.printQueue(); // Should print 20 30 40
		System.out.println("Size: " + queue.size()); // Should print Size: 3
		System.out.println("Is Empty: " + queue.isEmpty()); // Should print Is Empty: false
	}
}