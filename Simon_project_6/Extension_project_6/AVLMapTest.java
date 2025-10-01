
/*
 * File: AVLMapTest.java
 * Author: Simon Lartey
 * Date: 11/07/2024
 * Description: This file contains test cases for the AVLMap class, which implements
 *              a self-balancing AVL Tree map structure. The tests verify the
 *              functionality and balancing behavior of the AVLMap across various
 *              operations such as insertion, retrieval, checking for keys, removal,
 *              and checking tree depth.
 */

public class AVLMapTest {
    public static void main(String[] args) {
        // Run all test cases
        testInsertionAndBalance();
        testRetrieval();
        testContainsKey();
        testRemoval();
        testMaxDepth();
        System.out.println("All tests completed.");
    }


    /**
     * Test the insertion of elements and verify that the AVL tree balances itself.
     * Inserts several elements into the AVLMap and checks if the keys are sorted and balanced.
     * Expected outcome: The keys should appear in sorted order, demonstrating balancing.
     */
    private static void testInsertionAndBalance() {
        System.out.println("Running testInsertionAndBalance...");

        AVLMap<Integer, String> avlMap = new AVLMap<>();
        avlMap.put(10, "Ten");
        avlMap.put(20, "Twenty");
        avlMap.put(5, "Five");
        avlMap.put(15, "Fifteen");
        avlMap.put(25, "Twenty-Five");

        System.out.println("Keys after insertion (should be balanced): " + avlMap.keySet());
        System.out.println("Expected keys in sorted order: [5, 10, 15, 20, 25]");
        System.out.println("Test passed if the keys are balanced and in sorted order.");
    }


     /**
     * Test retrieval of values based on keys.
     * Retrieves values for keys that exist and one that does not.
     * Expected outcome: Values for existing keys should be correct, and non-existing key should return null.
     */
    private static void testRetrieval() {
        System.out.println("Running testRetrieval...");

        AVLMap<Integer, String> avlMap = new AVLMap<>();
        avlMap.put(10, "Ten");
        avlMap.put(20, "Twenty");
        avlMap.put(5, "Five");

        String value1 = avlMap.get(10);
        String value2 = avlMap.get(20);
        String value3 = avlMap.get(5);
        String value4 = avlMap.get(15); // Not in map, should return null

        System.out.println("Value for key 10: " + value1 + " (Expected: Ten)");
        System.out.println("Value for key 20: " + value2 + " (Expected: Twenty)");
        System.out.println("Value for key 5: " + value3 + " (Expected: Five)");
        System.out.println("Value for key 15: " + value4 + " (Expected: null)");
    }



    /**
     * Test if certain keys are present in the map.
     * Inserts some keys and checks for their presence, as well as for a key that was not added.
     * Expected outcome: Keys that were added should be found, and keys not added should return false.
     */
    private static void testContainsKey() {
        System.out.println("Running testContainsKey...");

        AVLMap<Integer, String> avlMap = new AVLMap<>();
        avlMap.put(10, "Ten");
        avlMap.put(20, "Twenty");
        avlMap.put(5, "Five");

        boolean contains10 = avlMap.containsKey(10);
        boolean contains20 = avlMap.containsKey(20);
        boolean contains5 = avlMap.containsKey(5);
        boolean contains15 = avlMap.containsKey(15); // Not in map, should be false

        System.out.println("Contains key 10: " + contains10 + " (Expected: true)");
        System.out.println("Contains key 20: " + contains20 + " (Expected: true)");
        System.out.println("Contains key 5: " + contains5 + " (Expected: true)");
        System.out.println("Contains key 15: " + contains15 + " (Expected: false)");
    }


     /**
     * Test the removal of a key from the map.
     * Inserts several keys, removes one, and checks the remaining keys and structure.
     * Expected outcome: The removed key should no longer be present, and other keys should remain intact.
     */
    private static void testRemoval() {
        System.out.println("Running testRemoval...");

        AVLMap<Integer, String> avlMap = new AVLMap<>();
        avlMap.put(10, "Ten");
        avlMap.put(20, "Twenty");
        avlMap.put(5, "Five");

        System.out.println("Keys before removal: " + avlMap.keySet());

        String removedValue = avlMap.remove(5);
        System.out.println("Removed key 5, value: " + removedValue + " (Expected: Five)");

        boolean contains5AfterRemoval = avlMap.containsKey(5);
        System.out.println("Contains key 5 after removal: " + contains5AfterRemoval + " (Expected: false)");

        System.out.println("Keys after removal: " + avlMap.keySet());
    }


     /**
     * Test the maximum depth of the AVL Tree.
     * Inserts a series of elements and checks the tree's depth.
     * Expected outcome: The max depth should be relatively low due to balancing, likely <= 4 for this test.
     */
    private static void testMaxDepth() {
        System.out.println("Running testMaxDepth...");

        AVLMap<Integer, String> avlMap = new AVLMap<>();
        avlMap.put(10, "Ten");
        avlMap.put(20, "Twenty");
        avlMap.put(5, "Five");
        avlMap.put(15, "Fifteen");
        avlMap.put(25, "Twenty-Five");
        avlMap.put(3, "Three");
        avlMap.put(7, "Seven");

        int maxDepth = avlMap.maxDepth();
        System.out.println("Max depth of AVL Tree: " + maxDepth);
        System.out.println("Expected max depth: Should be balanced, likely <= 4 for this test.");
    }
}
