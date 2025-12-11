package Structures;

public class ArrayStack {
	// Implement Integer ArrayStack class
	private Integer[] stack;
	private int top;
	private int capacity;

	// Constructor to initialize stack
	public ArrayStack(int size) {
		stack = new Integer[size];
		capacity = size;
		top = -1;
	}

	// Implement push(Integer element) to insert an element at the top of the stack
	public void push(Integer element) {
		if (top == capacity - 1) {
			System.out.println("Stack Overflow");
			return;
		}
		stack[++top] = element;
	}

	// Implement pop() to remove and return the top element from the stack
	public int pop() {
		if (isEmpty()) {
			System.out.println("Stack Underflow");
			return -1;
		}
		return stack[top--];
	}

	// Implement size() to return the number of elements in the stack
	public int size() {
		return top + 1;
	}

	// Implement isEmpty() to check if the stack is empty
	public Boolean isEmpty() {
		return top == -1;
	}

	// Implement printStack() to print the elements in the stack
	public void printStack() {
		if (isEmpty()) {
			System.out.println("Stack is empty");
			return;
		}
		for (int i = 0; i <= top; i++) {
			System.out.print(stack[i] + " ");
		}
		System.out.println();
	}

	// Test all functions in the main method
	public static void main(String[] args) {
		ArrayStack stack = new ArrayStack(5);
		stack.push(10); // Add 10
		stack.push(20); // Add 20
		stack.push(30); // Add 30
		stack.push(40); // Add 40
		stack.printStack(); // Should print 10 20 30 40
		stack.pop(); // Remove 40
		stack.printStack(); // Should print 10 20 30
		System.out.println("Size: " + stack.size()); // Should print Size: 3
		System.out.println("Is Empty: " + stack.isEmpty()); // Should print Is Empty: false
	}
}
