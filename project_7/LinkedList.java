/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This program implements a LinkedList with methods for stack and queue functionality,
 *              as well as iterators for traversal. It supports dynamic node-based storage.
 * 
 * How to run: N/A
 */

 import java.util.Iterator; // Defines the Iterator interface
 import java.util.Objects;
 
 public class LinkedList<T> implements Stack<T>, Queue<T>, Iterable<T> {
 
       // ======================== Node Class ========================
    /**
     * A private static nested class representing a node in the linked list.
     * Each node contains data and a reference to the next node.
     */
     private static class Node<T> {
         private Node<T> next; // Reference to the next node
         private T item;       // The data stored in the node
 
         
        /**
         * Constructs a node with the given data and initializes the next reference to null.
         * 
         * @param item the data to store in the node.
         */
         public Node(T item) {
             this.next = null;
             this.item = item;
         }
 
        
         /**
         * Returns the data stored in the node.
         * 
         * @return the data in the node.
         */
         public T getData() {
             return this.item;
         }
 
          /**
         * Sets the reference to the next node.
         * 
         * @param n the next node.
         */
         public void setNext(Node<T> n) {
             this.next = n;
         }
 
          /**
         * Returns the reference to the next node.
         * 
         * @return the next node.
         */

         public Node<T> getNext() {
             return this.next;
         }
     }
 


    // ======================== LinkedList Fields ========================
     private Node<T> head; // The first node in the list
     private Node<T> tail; // The last node in the list
     private int size;     // The number of elements in the list
 
   
     
    // ======================== Constructor ========================
    /**
     * Constructs an empty linked list by initializing the fields.
     */
     public LinkedList() {
         this.head = null;
         this.tail = null;
         this.size = 0;
     }
 
     
     
    // ======================== Utility Methods ========================
    /**
     * Returns the number of elements in the list.
     * 
     * @return the size of the list.
     */
     public int size() {
         return this.size;
     }
 
     
     
    /**
     * Clears all elements from the list, resetting it to an empty state.
     */
     public void clear() {
         this.head = null;
         this.tail = null;
         this.size = 0;
     }
 
     
     
     /**
     * Checks if the list is empty.
     * 
     * @return true if the list is empty, otherwise false.
     */
     public boolean isEmpty() {
         return size == 0;
     }
 
      /**
     * Returns a string representation of the list in the format "item1 --> item2 --> ...".
     * 
     * @return a string representation of the list.
     */
     public String toString() {
         String res = "";
         Node<T> temp = head;
         if (isEmpty()) {
             return null;
         }
         while (temp.next != null) {
             res += String.valueOf(temp.getData()) + " --> ";
             temp = temp.next;
         }
         return res;
     }
 
     
     
    // ======================== Stack Interface Methods ========================
    /**
     * Returns the item at the top of the stack without removing it.
     * 
     * @return the item at the top of the stack.
     */
     public T peek() {
         if (isEmpty()) {
             return null;
         }
         return get(0);
     }
 
     
     
    /**
     * Removes and returns the item at the top of the stack.
     * 
     * @return the item at the top of the stack.
     */
     public T pop() {
         if (isEmpty()) {
             return null;
         }
         T top = remove();
         return top;
     }
 
     
     
    /**
     * Adds the given item to the top of the stack.
     * 
     * @param item the item to add.
     */
     public void push(T item) {
         add(item);
     }
 
    
     // ======================== Queue Interface Methods ========================
    /**
     * Adds the given item to the end of the queue.
     * 
     * @param item the item to add.
     */

     public void offer(T item) {
         addLast(item);
     }
 
     /**
      * Removes and returns the item at the front of the queue.
      * 
      * @return the item at the front of the queue.
      */
     public T poll() {
         return remove();
     }
 
    
     /**
     * Adds the given item to the end of the list.
     * 
     * @param item the item to add.
     */
     public void addLast(T item) {
         if (isEmpty()) {
             Node<T> new_node = new Node<>(item);
             this.head = new_node;
             this.tail = new_node;
         } else {
             Node<T> new_node = new Node<>(item);
             this.tail.next = new_node;
             this.tail = new_node;
         }
         this.size++;
     }
 
     
    /**
     * Removes and returns the last item in the list.
     * 
     * @return the last item in the list.
     */
     public T removeLast() {
         if (isEmpty()) {
             return null;
         }
         Node<T> temp = head;
         Node<T> removedItem;
 
         if (size == 1) {
             removedItem = head;
             head = null;
             tail = null;
         }
 
         while (temp.next != tail) {
             temp = temp.getNext();
         }
 
         removedItem = temp.getNext();
         removedItem.setNext(null);
         tail = temp;
         size--;
         return removedItem.getData();
     }
 
     // Returns the last item in the list.
     public T getLast() {
         return tail.getData();
     }
 
     // Adds the given item to the beginning of the list.
     public void add(T item) {
         if (isEmpty()) {
             Node<T> new_node = new Node<>(item);
             this.head = new_node;
             this.tail = new_node;
         }
         Node<T> new_node = new Node<>(item);
         new_node.next = this.head;
         this.head = new_node;
         this.size++;
     }
 
     // Inserts the item at the specified index in the list.
     public void add(int index, T item) {
         Node<T> newNode = new Node<>(item);
         Node<T> temp = head;
 
         if (index < 0 || index > size) {
             return;
         }
 
         if (index == size) {
             addLast(item);
             return;
         }
 
         if (index == 0) {
             newNode.setNext(head);
             head = newNode;
         } else {
             for (int i = 0; i < index - 1; i++) {
                 temp = temp.getNext();
             }
             newNode.setNext(temp.getNext());
             temp.setNext(newNode);
         }
         size++;
     }



     /**
 * Adds the given item to the beginning of the list.
 * 
 * @param item the item to add.
 */
public void addFirst(T item) {
    Node<T> newNode = new Node<>(item);

    if (isEmpty()) {
        // If the list is empty, head and tail both point to the new node
        this.head = newNode;
        this.tail = newNode;
    } else {
        // Prepend the new node to the current head
        newNode.setNext(this.head);
        this.head = newNode;
    }
    this.size++;
}

 
     // Checks if the list contains the specified item.
     public boolean contains(Object o) {
         Node<T> temp = head;
 
         while (temp.next != null) {
             if (temp.getData().equals(o)) {
                 return true;
             }
             temp = temp.getNext();
         }
         return false;
     }
 
     // Returns the item at the specified index in the list.
     public T get(int index) {
         if (index < 0 || index >= size) {
             return null;
         }
 
         if (index == size - 1) {
             return getLast();
         }
 
         Node<T> temp = head;
 
         for (int i = 0; i < index; i++) {
             temp = temp.getNext();
         }
         return temp.getData();
     }
 
     // Removes and returns the first item in the list.
     public T remove() {
         if (isEmpty()) {
             return null;
         }
         T removedItem = head.getData();
         head = head.getNext();
 
         size--;
         if (isEmpty()) {
             this.head = null;
             this.tail = null;
         }
         return removedItem;
     }
 
     // Removes and returns the item at the specified index in the list.
     public T remove(int index) {
         if (index < 0 || index >= size) {
             return null;
         }
         if (index == 0) {
             return remove();
         }
         if (index == size - 1) {
             return removeLast();
         }
 
         Node<T> temp = head;
         for (int i = 0; i < index - 1; i++) {
             temp = temp.getNext();
         }
         T removedItem = temp.getNext().getData();
         temp.setNext(temp.getNext().getNext());
         size--;
         return removedItem;
     }
 
     // Checks if this list is equal to another object.
     public boolean equals(Object o) {
         if (!(o instanceof LinkedList)) {
             return false;
         }
 
         LinkedList<?> otherList = (LinkedList<?>) o;
         if (size != otherList.size) {
             return false;
         }
 
         Node<T> thisTemp = head;
         Node<?> otherTemp = otherList.head;
 
         while (thisTemp != null) {
             if (!Objects.equals(thisTemp.getData(), otherTemp.getData())) {
                 return false;
             }
             thisTemp = thisTemp.getNext();
             otherTemp = otherTemp.getNext();
         }
         return true;
     }
 
     
     

    // Additional core methods like `contains`, `get`, `remove(int index)` are unchanged.

    // ======================== Iterator Implementation ========================
    /**
     * A private nested class for traversing the linked list.
     */

     private class LLIterator implements Iterator<T> {
 
         private Node<T> current_node; // The current node being traversed
 
        
        /**
         * Constructs an iterator starting at the given node.
         * 
         * @param head the starting node.
         */
         public LLIterator(Node<T> head) {
             this.current_node = head;
         }
 
        /**
         * Checks if there are more elements to traverse.
         * @return true if there are more elements, otherwise false.
         */

         public boolean hasNext() {
             return this.current_node != null;
         }
 
        /**
         * Returns the next item in the list and advances the traversal.
         * @return the next item in the list.
         */
         public T next() {
             T data = current_node.getData();
             current_node = current_node.getNext();
             return data;
         }
 
         //Not implemented for this iterator.
         public void remove() {
         }
     }
 
    /**
     * Returns an iterator for this linked list.
     * 
     * @return an iterator starting at the head of the list.
     */
     public Iterator<T> iterator() {
         return new LLIterator(this.head);
     }
 }
 