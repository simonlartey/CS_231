/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This program implements a binary heap data structure using an ArrayList. 
 *              It supports operations for adding, removing, and updating priority of items 
 *              while maintaining heap properties through bubble-up and bubble-down methods.
 * 
 * How to run: N/A
 */

 import java.util.Comparator;
 import java.util.ArrayList;
 
 public class Heap<T> implements PriorityQueue<T> {
 
     private Comparator<T> comparator; // Comparator to define the ordering of the heap
     private ArrayList<T> heap;        // ArrayList to store the heap data
     private int size;                 // Number of elements in the heap
 
     /**
      * Constructs a new Heap with the specified comparator and heap type (min or max).
      * If no comparator is provided, natural ordering is used.
      * 
      * @param comparator the comparator to determine heap order.
      * @param maxHeap true for max-heap, false for min-heap.
      */
     public Heap(Comparator<T> comparator, boolean maxHeap) {
         this.size = 0;
         if (comparator == null) {
             this.comparator = new Comparator<T>() {
                 @SuppressWarnings("unchecked")
                 @Override
                 public int compare(T o1, T o2) {
                     return ((Comparable<T>) o1).compareTo(o2);
                 }
             };
         } else {
             this.comparator = comparator;
         }
 
         if (maxHeap) {
             this.comparator = this.comparator.reversed();
         }
 
         this.heap = new ArrayList<>();
     }
 
     /**
      * Constructs a new min-heap with the specified comparator.
      * 
      * @param comparator the comparator to determine heap order.
      */
     public Heap(Comparator<T> comparator) {
         this(comparator, false);
     }
 
     /**
      * Swaps two elements in the heap at the given indices.
      * 
      * @param idx1 index of the first element.
      * @param idx2 index of the second element.
      */
     private void swap(int idx1, int idx2) {
         T temp = heap.get(idx1);
         heap.set(idx1, heap.get(idx2));
         heap.set(idx2, temp);
     }
 
     /**
      * Returns the index of the parent for the given index.
      * 
      * @param idx the child index.
      * @return the parent index.
      */
     private int getParentIdx(int idx) {
         return (idx - 1) / 2;
     }
 
     /**
      * Returns the index of the left child for the given index.
      * 
      * @param idx the parent index.
      * @return the left child index.
      */
     private int getLeftChildIdx(int idx) {
         return 2 * idx + 1;
     }
 
     /**
      * Returns the index of the right child for the given index.
      * 
      * @param idx the parent index.
      * @return the right child index.
      */
     private int getRightChildIdx(int idx) {
         return 2 * idx + 2;
     }
 
     /**
      * Moves the element at the given index up to restore heap order.
      * 
      * @param idx the index of the element to move up.
      */
     private void bubbleUp(int idx) {
         if (idx == 0) return; // Root node
 
         int parentIdx = getParentIdx(idx);
         if (comparator.compare(heap.get(idx), heap.get(parentIdx)) < 0) {
             swap(idx, parentIdx);
             bubbleUp(parentIdx);
         }
     }
 
     /**
      * Moves the element at the given index down to restore heap order.
      * 
      * @param idx the index of the element to move down.
      */
     private void bubbleDown(int idx) {
         int leftIdx = getLeftChildIdx(idx);
         int rightIdx = getRightChildIdx(idx);
         int smallest = idx;
 
         if (leftIdx < size && comparator.compare(heap.get(leftIdx), heap.get(smallest)) < 0) {
             smallest = leftIdx;
         }
         if (rightIdx < size && comparator.compare(heap.get(rightIdx), heap.get(smallest)) < 0) {
             smallest = rightIdx;
         }
 
         if (smallest != idx) {
             swap(idx, smallest);
             bubbleDown(smallest);
         }
     }
 
     /**
      * Returns the number of elements in the heap.
      * 
      * @return the size of the heap.
      */
     @Override
     public int size() {
         return size;
     }
 
     /**
      * Returns the root element without removing it.
      * 
      * @return the root element, or null if the heap is empty.
      */
     @Override
     public T peek() {
         if (heap.isEmpty()) return null;
         return heap.get(0);
     }
 
     /**
      * Adds a new element to the heap and restores heap order.
      * 
      * @param item the item to add.
      */
     @Override
     public void offer(T item) {
         heap.add(item);
         size++;
         bubbleUp(size - 1);
     }
 
     /**
      * Removes and returns the root element while restoring heap order.
      * 
      * @return the root element, or null if the heap is empty.
      */
     @Override
     public T poll() {
         if (heap.isEmpty()) return null;
 
         T root = heap.get(0);
         heap.set(0, heap.get(size - 1));
         heap.remove(size - 1);
         size--;
 
         if (size > 0) {
             bubbleDown(0);
         }
 
         return root;
     }
 
     /**
      * Updates the priority of a given item in the heap.
      * Finds the item, then restores heap order using bubbleUp and bubbleDown.
      * 
      * @param item the item to update.
      */
     @Override
     public void updatePriority(T item) {
         for (int i = 0; i < size; i++) {
             if (heap.get(i).equals(item)) {
                 bubbleUp(i);
                 bubbleDown(i);
                 return;
             }
         }
     }
 
     /**
      * Returns a string representation of the heap.
      * 
      * @return the heap as a tree-like structure.
      */
     @Override
     public String toString() {
         return toString(0, 0);
     }
 
     private String toString(int idx, int depth) {
         if (idx >= size) {
             return "";
         }
         String left = toString(getLeftChildIdx(idx), depth + 1);
         String right = toString(getRightChildIdx(idx), depth + 1);
 
         String myself = "\t".repeat(depth) + heap.get(idx) + "\n";
         return right + myself + left;
     }
 }
 