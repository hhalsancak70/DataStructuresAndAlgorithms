package Structures;

public class ArrayMerge {
	// Function to print the array
	public static void printArray(int[] array) {
		System.out.print("After inserting the second array into the first array: {");
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i]);
			if (i < array.length - 1) {
				System.out.print(", ");
			}
		}
		System.out.println("}");
	}

	// Function to insert second array into the first array at a given index
	public static void insertArray(int[] first, int[] second, int index_i) {
		// Create a new array to hold the result
		int[] result = new int[first.length + second.length];

		// Copy elements from the first array before index_i
		for (int i = 0; i < index_i; i++) {
			result[i] = first[i];
		}

		// Copy the entire second array
		for (int i = 0; i < second.length; i++) {
			result[index_i + i] = second[i];
		}

		// Copy the remaining elements from the first array after index_i
		for (int i = index_i; i < first.length; i++) {
			result[second.length + i] = first[i];
		}
		printArray(result);
	}

	public static void main(String[] args) {
		int[] first = { 1, 3, 5, 7, 9, 11 };
		int[] second = { 2, 4, 6 };
		// Call the insertArray function
		insertArray(first, second, 3);
	}
}