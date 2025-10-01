
/*
 * File:        HashMapTester.java
 * Author:      Simon Lartey
 * Date:        11/08/2024
 * Description: A test suite for the HashMap class, verifying key functionalities such as insertion, 
 *              retrieval, resizing, removal, and correctness under various scenarios. 
 *              The class includes multiple test cases to ensure that the HashMap implementation 
 *              behaves as expected under a variety of operations and input sizes.
 * How to Run:  java HashMapTester
 */


public class HashMapTester {
    
    /** 
     * Testing put and resize 
     */
    public static void test1(){
        //Adds some values, makes sure they're in the Hashmap, makes sure it resizes
        System.out.println("-".repeat(30) + "\nTest1: ");
        String expected = "Hashmap after adding 5, 100, 3\nbin 0: <100 -> 2> | \nbin 1: <5 -> 1> | \nbin 2: <30 -> 3> | \nbin 3: \n\nHashmap after adding 12\nbin 0: \nbin 1: \nbin 2: \nbin 3: \nbin 4: <100 -> 2> | <12 -> 4> | \nbin 5: <5 -> 1> | \nbin 6: <30 -> 3> | \nbin 7: \n\nHashmap after adding 4, 6\nbin 0: \nbin 1: \nbin 2: \nbin 3: \nbin 4: <100 -> 2> | <12 -> 4> | <4 -> 5> | \nbin 5: <5 -> 1> | \nbin 6: <30 -> 3> | <6 -> 6> | \nbin 7: \n";
        System.out.println("Expected output: " + expected );
        System.out.println("-".repeat(15) + "\n");
        String actual = ""; 
        //Start it with 4 bins so it's small.
        MapSet<Integer, String> map = new HashMap<>(4, 0.75);
        map.put( 5, "" + 1 );
        map.put( 100, "" + 2 );
        map.put( 30, "" + 3 );
        actual += "Hashmap after adding 5, 100, 3\n" + map ;
        map.put( 12, "" + 4 );
        actual += "\nHashmap after adding 12\n" + map ;
        map.put( 4, "" + 5 );
        map.put( 6, "" + 6 );
        actual += "\nHashmap after adding 4, 6\n" + map ; 
        System.out.println("Actual output: " + actual );
        System.out.println("For test 1: expected and actual output are equal == " + actual.equals( expected ) );
    }

    /** 
     * Testing get 
     */
    public static void test2(){
        //Adds some values, gets them, and makes sure the key is correct
        System.out.println("-".repeat(30) + "\nTest2: ");
        MapSet<Integer, String> map = new HashMap<>(4, 0.75);
        map.put( 5, "" + 1 );
        map.put( 100, "" + 2 );
        map.put( 30, "" + 3 );
        map.put( 12, "" + 4 );
        System.out.println("For test 2: the following values should be equal: " ); 
        System.out.println( "Get 5   --- Key is " + map.get( 5 ) + ", should be 1" );
        System.out.println( "Get 100 --- Key is " + map.get( 100 ) + ", should be 2" );
        System.out.println( "Get 30  --- Key is " + map.get( 30 ) + ", should be 3" );
        System.out.println( "Get 12  --- Key is " + map.get( 12 ) + ", should be 4" );
    }

  /** 
     * Test 3: Checking `size`, `capacity`, and `entrySet` after `put` operations.
     * This test verifies the correctness of size, capacity, and the entry set contents 
     * after several key-value pairs are added to the HashMap.
     */
    public static void test3(){
        System.out.println("-".repeat(30) + "\nTest3: ");
        
        HashMap<Integer, String> map = new HashMap<>(4, 0.75);
        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");
        map.put(4, "D");
        
        // Print map status, size, capacity, and entry set
        System.out.println("HashMap after adding keys 1, 2, 3, 4:\n" + map);
        System.out.println("Size should be 4: " + map.size());
        System.out.println("Capacity should be 4: " + map.capacity());
        System.out.println("Entry set should contain 4 key-value pairs: " + map.entrySet());
    }

    /** 
     * Test 4: Testing `remove` and verifying size.
     * This test adds several key-value pairs, removes a few, and checks that
     * the size updates accordingly and that the remaining elements are correct.
     */
    public static void test4(){
        System.out.println("-".repeat(30) + "\nTest4: ");
        
        HashMap<Integer, String> map = new HashMap<>(4, 0.75);
        for (int i = 1; i <= 20; i++) {
            map.put(i, "Value" + i);
        }
        
        // Print size after adding elements
        System.out.println("Size after adding 20 elements: " + map.size());
        
        // Remove specific keys and check if size updates correctly
        map.remove(1);
        map.remove(10);
        map.remove(20);
        System.out.println("Size after removing 3 elements: " + map.size());
        System.out.println("HashMap after removals:\n" + map);
    }

    /** 
     * Test 5: Removing at scale.
     * This test adds a large number of key-value pairs (e.g., 1000),
     * then removes them one at a time, verifying the size and correctness of each removal.
     */
    public static void test5(){
        System.out.println("-".repeat(30) + "\nTest5: ");
        
        HashMap<Integer, String> map = new HashMap<>(100, 0.75);
        
        // Add a large number of key-value pairs
        for (int i = 0; i < 1000; i++) {
            map.put(i, "Val" + i);
        }
        
        // Check initial size after additions
        System.out.println("Initial size (should be 1000): " + map.size());
        
        // Remove each key one by one, checking size after each removal
        for (int i = 0; i < 1000; i++) {
            map.remove(i);
            if (map.size() != 1000 - i - 1) {
                System.out.println("Error: Size mismatch after removing key " + i);
            }
        }
        
        // Final check on size after all removals
        System.out.println("Final size after all removals (should be 0): " + map.size());
    }

    /**
     * Main method to run all tests sequentially.
     */
    public static void main(String[] args){
        test1();
        test2();
        test3();
        test4();
        test5();
    }

}