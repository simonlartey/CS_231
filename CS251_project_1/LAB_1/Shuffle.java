/*simon lartey
 CS231
 */

 import java.util.ArrayList;
 import java.util.Random;
 
 public class Shuffle {
     public static void main(String[] args) {
         // Create a new ArrayList to hold Integer values
         ArrayList<Integer> arr0 = new ArrayList<>();
         
         // Create a new Random object
         Random rand = new Random();
         
         // Loop to generate and add 10 random numbers to the ArrayList
         System.out.println("Generated random numbers:");
         for (int i = 0; i < 10; i++) {
             int randomNum = rand.nextInt(100); // Generate a random integer between 0 and 99
             arr0.add(randomNum);  // Add the random number to the ArrayList
             System.out.println(randomNum);  // Print the random number as it's generated
         }
         
         // Create a second ArrayList arr1 and copy the elements from arr0
         ArrayList<Integer> arr1 = new ArrayList<>(arr0);  // arr1 is a new list, initialized with elements from arr0
         
         // Create a third variable arr2 that references the same list as arr0
         ArrayList<Integer> arr2 = arr0;  // arr2 is a reference to the same list as arr0
         
         // Print all three ArrayLists to confirm they are equal
         System.out.println("\nValues in arr0 (first list):");
         System.out.println(arr0);
         
         System.out.println("\nValues in arr1 (second list):");
         System.out.println(arr1);
         
         System.out.println("\nValues in arr2 (third variable, referencing arr0):");
         System.out.println(arr2);



          // Compare using '==' operator (memory reference comparison)
        System.out.println("\nComparing using '==' operator:");
        System.out.println("arr0 == arr1: " + (arr0 == arr1));  // False because arr0 and arr1 are different objects
        System.out.println("arr1 == arr2: " + (arr1 == arr2));  // False because arr1 and arr2 are different objects
        System.out.println("arr2 == arr0: " + (arr2 == arr0));  // True because arr2 and arr0 point to the same object

        // Compare using 'equals()' method (content comparison)
        System.out.println("\nComparing using 'equals()' method:");
        System.out.println("arr0.equals(arr1): " + (arr0.equals(arr1)));  // True because arr0 and arr1 have the same content
        System.out.println("arr1.equals(arr2): " + (arr1.equals(arr2)));  // True because arr1 and arr2 have the same content
        System.out.println("arr2.equals(arr0): " + (arr2.equals(arr0)));  // True because arr2 and arr0 are the same object with the same content
    


     }
 }
 