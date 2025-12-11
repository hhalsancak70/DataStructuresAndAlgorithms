package Structures;

class Node7<E> {
	E value;
	Node7<E> left, right;

	// Constructor for Node
	Node7(E value) {
		this.value = value;
		this.left = this.right = null;
	}
}

public class BinaryTree<E> {
	Node7<E> root;

	// Constructor for BinaryTree
	BinaryTree() {
		this.root = null;
	}

	// PreOrder Traversal: Root -> Left -> Right
	void preOrderTraversal(Node7<E> root) {
		if (root == null)
			return;
		System.out.print(root.value + " ");
		preOrderTraversal(root.left);
		preOrderTraversal(root.right);
	}

	// PostOrder Traversal: Left -> Right -> Root
	void postOrderTraversal(Node7<E> root) {
		if (root == null)
			return;
		postOrderTraversal(root.left);
		postOrderTraversal(root.right);
		System.out.print(root.value + " ");
	}

	// Find the height of the tree
	int height(Node7<E> root) {
		if (root == null)
			return -1;
		int leftHeight = height(root.left);
		int rightHeight = height(root.right);
		return Math.max(leftHeight, rightHeight) + 1;
	}

	// Search for an element in the tree
	boolean find(Node7<E> root, E element) {
		if (root == null)
			return false;
		if (root.value.equals(element))
			return true;
		return find(root.left, element) || find(root.right, element);
	}

	public static void main(String[] args) {
		BinaryTree<Integer> tree = new BinaryTree<>();
		// Create the binary tree as shown in the assignment
		tree.root = new Node7<>(1);
		tree.root.left = new Node7<>(2);
		tree.root.right = new Node7<>(3);
		tree.root.left.left = new Node7<>(4);
		tree.root.left.right = new Node7<>(5);
		tree.root.right.left = new Node7<>(6);
		tree.root.right.right = new Node7<>(7);
		tree.root.left.right.left = new Node7<>(8);
		tree.root.left.right.right = new Node7<>(9);

		// Test PreOrder Traversal
		System.out.println("PreOrder Traversal:");
		tree.preOrderTraversal(tree.root);

		// Test PostOrder Traversal
		System.out.println("\nPostOrder Traversal:");
		tree.postOrderTraversal(tree.root);

		// Test height of the tree
		System.out.println("\nHeight of the tree: " + tree.height(tree.root));

		// Test search for elements found and not found
		System.out.println("Find 5: " + tree.find(tree.root, 5));
		System.out.println("Find 10: " + tree.find(tree.root, 10));
	}
}
