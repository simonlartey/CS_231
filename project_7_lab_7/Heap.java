/*
File Name:   Heap.java
Author:      Francis O'Hara
Date:        4/23/24
Description:  A generic Heap class that implements a priority queue using a binary heap structure.
*               Supports both min-heap and max-heap configurations and provides basic priority queue
*               operations such as insertion, retrieval of the highest (or lowest) priority element,
*               and priority updates. The heap is implemented with an ArrayList, allowing dynamic resizing.
*               The class uses a Comparator to handle element ordering, making it adaptable to any data type
How to Run:  N/A
*/



import java.util.ArrayList;
import java.util.Comparator;

// Generic Heap class implementing a PriorityQueue interface using a binary heap structure
public class Heap<T> implements PriorityQueue<T> {
    private final Comparator<T> comparator; // Comparator for determining order
    private final ArrayList<T> heap; // Internal ArrayList to store heap elements
    private final boolean maxHeap; // Flag indicating whether this is a max-heap

    // Constructor for a custom heap with specified Comparator and maxHeap flag
    public Heap(Comparator<T> comparator, boolean maxHeap) {
        this.comparator = comparator;
        this.maxHeap = maxHeap;
        this.heap = new ArrayList<>(); // Initializes an empty heap
    }

    // Constructor for a min-heap (default) with a specified Comparator
    public Heap(Comparator<T> comparator) {
        this(comparator, false);  // Defaults to min-heap if maxHeap is not specified
    }

    // Swaps elements at two specified indices within the heap
    private void swap(int idx1, int idx2) {
        T temp = heap.get(idx1);
        heap.set(idx1, heap.get(idx2));
        heap.set(idx2, temp);
    }

    // Returns the parent index of the element at the given index
    private int getParentIdx(int idx) {
        return (idx - 1) / 2;
    }

    // Returns the left child index of the element at the given index
    private int getLeftChildIdx(int idx) {
        return 2 * idx + 1;
    }

    // Returns the right child index of the element at the given index
    private int getRightChildIdx(int idx) {
        return 2 * idx + 2;
    }

    // Compares two elements based on heap type (min-heap or max-heap)
    private boolean compare(T a, T b) {
        // Uses comparator directly for min-heap; reverses for max-heap
        return maxHeap ? comparator.compare(a, b) > 0 : comparator.compare(a, b) < 0;
    }

    // Bubbles up an element at the specified index to maintain heap order
    private void bubbleUp(int idx) {
        int parentIdx = getParentIdx(idx);
        while (idx > 0 && compare(heap.get(idx), heap.get(parentIdx))) {
            swap(idx, parentIdx); // Swaps with parent if order property is violated
            idx = parentIdx;
            parentIdx = getParentIdx(idx); // Updates index to continue bubbling up
        }
    }

    // Bubbles down an element at the specified index to maintain heap order
    private void bubbleDown(int idx) {
        int leftChildIdx = getLeftChildIdx(idx);
        int rightChildIdx = getRightChildIdx(idx);
        int targetIdx = idx;

        // Check if left child exists and should be the new target
        if (leftChildIdx < heap.size() && compare(heap.get(leftChildIdx), heap.get(targetIdx))) {
            targetIdx = leftChildIdx;
        }
        // Check if right child exists and should be the new target
        if (rightChildIdx < heap.size() && compare(heap.get(rightChildIdx), heap.get(targetIdx))) {
            targetIdx = rightChildIdx;
        }
        // Swap and continue bubbling down if a child has higher priority
        if (targetIdx != idx) {
            swap(idx, targetIdx);
            bubbleDown(targetIdx); // Recursive call to continue bubbling down
        }
    }

    // Returns the number of elements in the heap
    @Override
    public int size() {
        return heap.size();
    }

    // Returns the root element of the heap (highest priority) without removing it
    @Override
    public T peek() {
        return heap.isEmpty() ? null : heap.get(0); // Returns null if heap is empty
    }

    // Inserts a new element into the heap and maintains heap order
    @Override
    public void offer(T item) {
        heap.add(item);          // Adds the item to the end of the heap
        bubbleUp(heap.size() - 1); // Bubbles up the new item to its correct position
    }

    // Removes and returns the root element (highest priority) from the heap
    @Override
    public T poll() {
        if (heap.isEmpty()) {
            return null; // Returns null if heap is empty
        }
        T root = heap.get(0);    // Saves the root element to return later
        T lastItem = heap.remove(heap.size() - 1); // Removes the last element
        if (!heap.isEmpty()) {
            heap.set(0, lastItem); // Moves last element to root
            bubbleDown(0);         // Bubbles down the new root to maintain heap order
        }
        return root;               // Returns the original root element
    }

    // Updates the priority of an existing element and repositions it in the heap
    @Override
    public void updatePriority(T item) {
        int idx = heap.indexOf(item); // Finds the index of the item in the heap
        if (idx == -1) return;        // Returns if item is not found in the heap
        
        bubbleUp(idx);                // First attempt to bubble up if needed
        bubbleDown(idx);              // Then attempt to bubble down if needed
    }

    // Returns a string representation of the heap structure with depth formatting
    @Override
    public String toString() {
        return toString(0, 0);
    }

    // Helper method to recursively build string representation of the heap
    private String toString(int idx, int depth) {
        if (idx >= size()) return ""; // Base case: return empty string if index is out of bounds
        
        String left = toString(getLeftChildIdx(idx), depth + 1); // Builds left subtree
        String right = toString(getRightChildIdx(idx), depth + 1); // Builds right subtree
        String myself = "\t".repeat(depth) + heap.get(idx) + "\n"; // Current element with depth formatting
        
        return right + myself + left; // Combines right subtree, current element, and left subtree
    }
}
