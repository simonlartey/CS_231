/*
File Name:   BSTMapTester.java
Author:      Colby College CS Department, Updated by Simon Lartey
Date:        11/03/2024
  Description: This file contains a suite of test cases for the BSTMap class, 
               designed to validate the correctness of insertion, retrieval, 
               deletion, traversal, and other core functionalities of the 
               binary search tree implementation.
 
How to Run:  java -ea BSTMapTester
*/
import java.util.ArrayList;

/**
 * A test suite for the BSTMap class to verify its functionality.
 */
public class BSTMapTester {

    /**
     * Test1: Verifies basic insertion into BSTMap and structure format.
     * Expected result: correctly formatted BSTMap with 7 nodes in specific structure.
     */
    public static void test1() {
        System.out.println("-".repeat(30) + "\nTest1: Basic Insertion and Structure");

        // Expected structure of the BST after inserting nodes in a specific order
        String expectedResult = "\t\t<1 -> 1>\n\t<2 -> 2>\n\t\t<3 -> 3>\n<4 -> 4>\n\t\t<5 -> 5>\n\t<6 -> 6>\n\t\t<7 -> 7>";
        System.out.println("Expected result: \n" + expectedResult);
        System.out.println("-".repeat(10));

        // Create BSTMap and insert elements in specific order
        MapSet<Integer, String> map = new BSTMap<>();
        for (int i : new int[]{4, 2, 6, 1, 3, 5, 7}) {
            map.put(i, "" + i);
        }

        // Display the actual structure of the BST and compare with expected output
        System.out.println("Your result: \n" + map);
        System.out.println("-".repeat(30));
    }

    /**
     * Test2: Verifies insertion in sorted order and checks tree depth.
     * Expected result: depth should reflect a linked-list-like structure of 7 nodes.
     */
    public static void test2() {
        System.out.println("-".repeat(30) + "\nTest2: Sorted Insertion and Depth Check");

        // Insert elements in ascending order to create a degenerate (linked-list-like) tree
        BSTMap<Integer, String> map = new BSTMap<>();
        for (int i : new int[]{1, 2, 3, 4, 5, 6, 7}) {
            map.put(i, "" + i);
        }

        // Verify the structure, size, and depth of the resulting BST
        System.out.println(map);
        System.out.println("Expected size: 7, Actual size: " + map.size());
        System.out.println("Expected maxDepth: 7, Actual maxDepth: " + map.maxDepth());
        System.out.println("entrySet: " + map.entrySet());
        System.out.println("-".repeat(30));
    }

    /**
     * Test3: Tests removing elements one by one, verifying size and structure.
     * Expected result: BSTMap size should decrease and structure should update after each removal.
     */
    public static void test3() {
        System.out.println("-".repeat(30) + "\nTest3: Removing Elements One by One");
    
        // Initialize BSTMap with multiple nodes
        BSTMap<Integer, String> map = new BSTMap<>();
        for (int i : new int[]{4, 2, 6, 1, 3, 5, 7, 8, 9}) {
            map.put(i, "" + i);
        }
    
        // Display initial tree structure and size
        System.out.println("Initial map: " + map);
        System.out.println("Initial size: " + map.size());
    
        // Remove specific elements and verify the size and structure after each removal
        for (int i : new int[]{3, 6, 1}) {
            map.remove(i);
            System.out.println("After removing " + i + ", size: " + map.size());
            System.out.println("Contains " + i + "? " + map.containsKey(i));
            
            // Explicitly call toString to ensure structure displays correctly
            System.out.println("Current map: \n" + map.toString());
        }
        System.out.println("-".repeat(30));
    }
    
    

    /**
     * Test4: Verifies that correct values are returned when specific keys are removed.
     * Expected result: removed value should match the expected value, and the tree structure should update.
     */
    public static void test4() {
        System.out.println("-".repeat(30) + "\nTest4: Correct Values on Removal");

        // Initialize BSTMap with specific key-value pairs
        BSTMap<Integer, String> map = new BSTMap<>();
        for (int i : new int[]{4, 2, 6, 1, 3, 5, 7}) {
            map.put(i, "Value " + i);
        }

        // Display initial tree structure and size
        System.out.println("Initial map: " + map);
        System.out.println("Initial size: " + map.size());

        // Remove elements and verify removed values and updated structure
        for (int i : new int[]{4, 5, 7}) {
            String removedValue = map.remove(i);
            System.out.println("Expected value for removed key " + i + ": Value " + i);
            System.out.println("Actual removed value: " + removedValue);
            System.out.println("Contains " + i + "? " + map.containsKey(i));
            System.out.println("Current map after removal: \n" + map);
        }
        System.out.println("-".repeat(30));
    }

    /**
     * Test5: Verifies the keySet and values methods to ensure they return keys and values in sorted order.
     * Expected result: keys and values should be in ascending order.
     */
    public static void test5() {
        System.out.println("-".repeat(30) + "\nTest5: KeySet and Values");

        // Initialize BSTMap and insert elements
        BSTMap<Integer, String> map = new BSTMap<>();
        for (int i : new int[]{3, 1, 4, 2}) {
            map.put(i, "Value " + i);
        }

        // Retrieve and display sorted keys and values
        ArrayList<Integer> keys = map.keySet();
        ArrayList<String> values = map.values();

        System.out.println("Expected keys: [1, 2, 3, 4]");
        System.out.println("Actual keys: " + keys);
        System.out.println("Expected values: [Value 1, Value 2, Value 3, Value 4]");
        System.out.println("Actual values: " + values);
        System.out.println("-".repeat(30));
    }

    /**
     * Test6: Tests the clear method to ensure that size and maxDepth are reset correctly.
     * Expected result: map should be empty with size and maxDepth of 0.
     */
    public static void test6() {
        System.out.println("-".repeat(30) + "\nTest6: Clear Method");

        // Initialize BSTMap and insert elements
        BSTMap<Integer, String> map = new BSTMap<>();
        for (int i : new int[]{1, 2, 3, 4, 5}) {
            map.put(i, "Value " + i);
        }

        // Display initial map structure
        System.out.println("Initial map: " + map);

        // Clear the map and verify it is empty
        map.clear();
        System.out.println("After clear, map: " + map);
        System.out.println("Expected size after clear: 0, Actual size: " + map.size());
        System.out.println("Expected maxDepth after clear: 0, Actual maxDepth: " + map.maxDepth());
        System.out.println("-".repeat(30));
    }

    /**
     * Test7: Tests handling of non-existent keys and null values.
     * Expected result: null returned for non-existent keys, and map handles null values without errors.
     */
    public static void test7() {
        System.out.println("-".repeat(30) + "\nTest7: Handling Non-existent Keys and Null Values");

        // Initialize BSTMap and insert elements, including a null value
        BSTMap<Integer, String> map = new BSTMap<>();
        map.put(1, "One");
        map.put(2, null);  // Adding a null value to verify handling

        // Verify behavior with non-existent keys and null values
        System.out.println("Contains key 3? " + map.containsKey(3) + " (expected: false)");
        System.out.println("Value for key 3: " + map.get(3) + " (expected: null)");
        System.out.println("Value for key 2 (null value): " + map.get(2) + " (expected: null)");

        // Attempt to remove a non-existent key and verify map remains unchanged
        map.remove(3);
        System.out.println("After attempting to remove non-existent key 3, map: " + map);
        System.out.println("Expected size should still be 1, Actual size: " + map.size());
        System.out.println("-".repeat(30));
    }

    /**
     * The main method runs all test cases to validate BSTMap functionality.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
    }
}
