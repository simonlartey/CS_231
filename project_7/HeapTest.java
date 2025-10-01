
/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This class tests the implementation of the Heap data structure by performing 
 *              operations such as insertion, retrieval, and removal, and validating the results 
 *              against a control array sorted in ascending order. It evaluates the correctness 
 *              and efficiency of the heap for varying input sizes.
 * 
 * How to run: N/A
 */
import java.util.Arrays;
import java.util.Random;
import java.util.Comparator;

public class HeapTest {

    // Comparator for PriorityQueue
    private static final Comparator<Double> comparator = new Comparator<Double>() {
        @Override
        public int compare(Double o1, Double o2) {
            return o1.compareTo(o2); // Min-heap: smaller values have higher priority
        }
    };

    /**
     * Tests the Heap implementation by performing a series of insertions and removals,
     * and validates the results against a control array sorted in ascending order.
     *
     * @param n the number of elements to test with.
     */
    public static void testHeap(int n) {
        System.out.println("Initializing test with " + n + " elements...");

        // Create a PriorityQueue with the given comparator
        PriorityQueue<Double> heap = new Heap<>(comparator);

        // Generate random data and populate the heap
        double[] controlArray = new double[n];
        Random random = new Random();

        System.out.println("Adding elements to the heap...");
        for (int i = 0; i < n; i++) {
            controlArray[i] = random.nextDouble();
            heap.offer(controlArray[i]);

            // Validate heap size consistency
            if (heap.size() != i + 1) {
                System.out.println("ERROR: Heap size mismatch after insertion!");
            }
        }

        // Sort control array for comparison
        Arrays.sort(controlArray);

        System.out.println("Validating heap elements against control array...");
        for (int i = 0; i < controlArray.length; i++) {
            if (heap.size() == 0) {
                System.out.println("ERROR: Heap is empty before all elements are removed!");
                break;
            }

            Double expected = controlArray[i];
            Double actual = heap.peek();
            Double removed = heap.poll();

            if (!expected.equals(actual) || !expected.equals(removed)) {
                System.out.printf("ERROR: Mismatch at index %d. Expected: %.6f, Found: %.6f (peek: %.6f)%n",
                        i, expected, removed, actual);
            }

            // Validate heap size consistency after removal
            if (heap.size() != controlArray.length - i - 1) {
                System.out.println("ERROR: Heap size mismatch after removal!");
            }
        }

        if (heap.size() == 0) {
            System.out.println("Test passed: All elements were correctly handled by the heap.");
        } else {
            System.out.println("ERROR: Heap is not empty after all elements should have been removed!");
        }

        System.out.println();
    }

    /**
     * Main method to run heap tests with varying sizes.
     */
    public static void main(String[] args) {
        int[] heapSizes = {3, 20, 1000000};

        for (int size : heapSizes) {
            System.out.println("Testing heap with " + size + " elements:");
            long startTime = System.currentTimeMillis();

            testHeap(size);

            long endTime = System.currentTimeMillis();
            System.out.printf("Test completed in %d ms.%n", (endTime - startTime));
            System.out.println("-------------------------------------------------------");
        }
    }
}
