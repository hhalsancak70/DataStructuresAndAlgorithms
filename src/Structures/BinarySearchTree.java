package Structures;

class Node8 {
	int value;
	Node8 left, right;

	// Constructor
	public Node8(int value) {
		this.value = value;
		this.left = null;
		this.right = null;
	}
}

public class BinarySearchTree {
	Node8 root;

	// Constructor
	public BinarySearchTree() {
		this.root = null;
	}

	// Insert Method
	public Node8 insert(Node8 root, int element) {
		if (root == null) {
			return new Node8(element); // Create a new node if tree/subtree is empty
		}
		if (element < root.value) {
			root.left = insert(root.left, element); // Recur for left subtree
		} else if (element > root.value) {
			root.right = insert(root.right, element); // Recur for right subtree
		}
		return root; // Return the unchanged root node
	}

	// Delete Method
	public Node8 delete(Node8 root, int element) {
		if (root == null) {
			return null; // Element not found
		}
		if (element < root.value) {
			root.left = delete(root.left, element); // Recur for left subtree
		} else if (element > root.value) {
			root.right = delete(root.right, element); // Recur for right subtree
		} else {
			// Node with one child or no child
			if (root.left == null) {
				return root.right;
			} else if (root.right == null) {
				return root.left;
			}
			// Node with two children
			// Find the in-order successor (smallest in the right subtree)
			root.value = findMin(root.right);
			root.right = delete(root.right, root.value); // Delete the successor
		}
		return root; // Return the updated root
	}

	// helper function for delete
	private int findMin(Node8 root) {
		int minValue = root.value;
		while (root.left != null) {
			root = root.left;
			minValue = root.value;
		}
		return minValue;
	}

	// isBST Method
	public boolean isBST(Node8 root) {
		return isBSTHelper(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
	}

	private boolean isBSTHelper(Node8 root, int min, int max) {
		if (root == null) {
			return true; // Empty tree is a BST
		}
		if (root.value <= min || root.value >= max) {
			return false; // Violates BST property
		}
		// Check subtrees with updated min and max values
		return isBSTHelper(root.left, min, root.value) && isBSTHelper(root.right, root.value, max);
	}

	// In-order Traversal Method
	public void inorderTraversal(Node8 root) {
		if (root != null) {
			inorderTraversal(root.left);
			System.out.print(root.value + " ");
			inorderTraversal(root.right);
		}
	}

	// Main Method to Test All Functions
	public static void main(String[] args) {
		// Create the specified tree
		BinarySearchTree bst = new BinarySearchTree();
		bst.root = bst.insert(bst.root, 40);
		bst.root = bst.insert(bst.root, 30);
		bst.root = bst.insert(bst.root, 50);
		bst.root = bst.insert(bst.root, 25);
		bst.root = bst.insert(bst.root, 35);
		bst.root = bst.insert(bst.root, 45);
		bst.root = bst.insert(bst.root, 60);

		// test inorder
		System.out.println("In-order Traversal of the tree:"); // expected 25 30 35 40 45 50 60
		bst.inorderTraversal(bst.root);
		System.out.println();

		// Test isBST
		System.out.println("Is the tree a BST? " + bst.isBST(bst.root)); // Expected: true

		// Test Delete
		System.out.println("Deleting 50...");
		bst.delete(bst.root, 50);
		System.out.println("In-order Traversal after deletion:");
		bst.inorderTraversal(bst.root); // expected 25 30 35 40 45 60
		System.out.println();
		System.out.println("Is the tree a BST after deletion? " + bst.isBST(bst.root)); // Expected: true
	}
}