# Data Structures and Algorithms - Java Implementations

This repository contains a collection of fundamental Data Structures and Algorithms implemented in Java. These source files cover standard computer science topics ranging from basic array manipulations and linked lists to complex tree structures and priority queues.

Each file is a standalone implementation that includes the data structure logic and a `main` method for testing and demonstration purposes.

## 📂 Repository Contents

The implementations are categorized by topic below:

### 🔗 Linked Lists
Different variations of linked list implementations.
* **`SinglyLinkedList.java`**: Basic Singly Linked List with append, delete, and display operations.
* **`DoublyLinkedList.java`**: Doubly Linked List implementation allowing traversal in both directions.
* **`CDoublyLinkedList.java`**: **Circular** Doubly Linked List implementation.
* **`DLLPositionalList.java`**: A Positional List implementation based on a Doubly Linked List (includes sentinel nodes).
* **`ReverseSLL.java`**: An algorithm to reverse a Singly Linked List using recursion.

### 📚 Stacks and Queues
Linear data structures for managing data flow.
* **`ArrayStack.java`**: Stack implementation using an array (LIFO - Last In First Out).
* **`ArrayQueue.java`**: Queue implementation using an array (FIFO - First In First Out).
* **`DLLDequeue.java`**: Double-ended Queue (Dequeue) implementation using a Doubly Linked List.
* **`LLPQ.java`**: Priority Queue implementation using a Linked List.

### 🌳 Trees
Hierarchical data structures.
* **`BinaryTree.java`**: Basic Binary Tree implementation with PreOrder and PostOrder traversals, and height calculation.
* **`BinarySearchTree.java`**: Binary Search Tree (BST) implementation including insertion, deletion, search, and validation (`isBST`).

### 🔢 Arrays and Algorithms
General algorithms and array manipulations.
* **`ArrayMerge.java`**: Logic for merging two arrays at specific indices.
* **`Permutations.java`**: A recursive algorithm to generate all permutations of a given string.

## 🚀 How to Run

Ensure you have **Java Development Kit (JDK)** installed on your machine. Since these are standalone files, you can compile and run them directly from the terminal.

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/your-username/your-repo-name.git](https://github.com/your-username/your-repo-name.git)
    cd your-repo-name
    ```

2.  **Compile a file:**
    ```bash
    javac BinarySearchTree.java
    ```

3.  **Run the class:**
    ```bash
    java BinarySearchTree
    ```

## 🛠 Requirements
* Java SE 8 or higher.
