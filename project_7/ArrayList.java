/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This class implements a dynamic ArrayList with features such as 
 *              adding/removing elements from both ends, dynamic resizing, and 
 *              random access. The internal array automatically resizes to 
 *              accommodate growth and efficiently handles shifting elements.
 * 
 * How to run: N/A
 */


@SuppressWarnings("unchecked")
public class ArrayList<E> {

    /**
     * The internal array storing the elements of the ArrayList.
     */
    private E[] arr;

    /**
     * The number of elements currently in the ArrayList.
     */
    private int size;

    /**
     * The index of the first element in the list. This is not always 0 due to 
     * the dynamic resizing and shifting of elements.
     */
    private int firstIndex;

    /**
     * Constructs an empty ArrayList with an initial capacity of 16.
     * The list starts empty, with no elements.
     */
    public ArrayList() {
        arr = (E[]) new Object[16];
        size = 0;

        // `firstIndex` starts at -1 to indicate that the list is initially empty.
        firstIndex = -1;
    }

    /**
     * Returns the number of elements in the ArrayList.
     * 
     * @return the current size of the ArrayList.
     */
    public int size() {
        return size;
    }

    /**
     * Returns the total capacity of the underlying array.
     * 
     * @return the capacity of the internal array.
     */
    public int capacity() {
        return arr.length;
    }

    /**
     * Resizes the internal array to the specified capacity and repositions all
     * elements starting from index 0 in the new array.
     * 
     * @param newCapacity the new capacity of the internal array.
     */
    private void resizeArray(int newCapacity) {
        E[] newArr = (E[]) new Object[newCapacity];

        // Copy elements from the old array to the new one, maintaining order.
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[(firstIndex + i) % capacity()];
        }

        // Reset the first index to 0 as all elements are shifted to start at index 0.
        firstIndex = 0;

        arr = newArr;
    }

    /**
     * Retrieves the element at the specified index.
     * 
     * @param index the index of the element to retrieve.
     * @return the element at the specified index.
     * @throws IndexOutOfBoundsException if the index is out of range (index < 0 or index >= size).
     */
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + " out of bounds for an array with " + size + " elements.");
        }
        return arr[(firstIndex + index) % capacity()];
    }

    /**
     * Adds the specified element to the beginning of the ArrayList.
     * 
     * @param item the element to add.
     */
    public void addFirst(E item) {
        // Resize the array if it's full.
        if (size == capacity()) {
            resizeArray(size * 2);
        }

        // Decrement `firstIndex` to make space for the new element.
        firstIndex--;
        if (firstIndex < 0) {
            firstIndex = capacity() - 1;
        }

        // Insert the new element at the `firstIndex` position.
        arr[firstIndex] = item;
        size++;
    }

    /**
     * Adds the specified element to the end of the ArrayList.
     * 
     * @param item the element to add.
     */
    public void addLast(E item) {
        // Resize the array if it's full.
        if (size == capacity()) {
            resizeArray(size * 2);
        }

        // If the list is empty, reset `firstIndex` to 0.
        if (size == 0) {
            firstIndex = 0;
        }

        // Insert the new element at the position after the last element.
        arr[(firstIndex + size) % capacity()] = item;
        size++;
    }

    /**
     * Removes and returns the first element in the ArrayList.
     * 
     * @return the first element that was removed.
     */
    public E removeFirst() {
        // Retrieve the first element to return.
        E toReturn = arr[firstIndex];

        // Set the first element to null and increment `firstIndex`.
        arr[firstIndex] = null;
        firstIndex++;
        if (firstIndex >= capacity()) {
            firstIndex = 0; // Wrap around if `firstIndex` exceeds capacity.
        }

        size--;
        return toReturn;
    }

    /**
     * Removes and returns the last element in the ArrayList.
     * 
     * @return the last element that was removed.
     */
    public E removeLast() {
        // Calculate the index of the last element.
        int lastIndex = (firstIndex + size - 1) % capacity();

        // Retrieve the last element to return.
        E toReturn = arr[lastIndex];

        // Set the last element to null.
        arr[lastIndex] = null;

        size--;
        return toReturn;
    }

    public static void main(String[] args) {
        // Example usage of ArrayList
        ArrayList<Integer> nums = new ArrayList<>();
        
        nums.addFirst(2);
        nums.addFirst(3);
        nums.addFirst(9);
        nums.addFirst(10);

        nums.addFirst(11);
        nums.addFirst(12);
        nums.addFirst(56);
        nums.addFirst(43);
        nums.addFirst(22);

        for (int i = 0; i < nums.size(); i++) {
            System.out.println(nums.get(i));
        }
    }
}
