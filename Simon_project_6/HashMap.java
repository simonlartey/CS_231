/*
 * File: HashMap.java
 * Author: Simon Lartey
 * Date: 11/07/2024
 * Description: This file contains an implementation of a HashMap data structure
 *              using separate chaining to handle collisions. The implementation
 *              includes methods for resizing based on load factor limits to
 *              maintain efficient performance. Core functionalities such as
 *              insertion, retrieval, removal, resizing, and traversal are
 *              implemented in compliance with the MapSet interface.
 * 
    how to run : N/A
 */

 import java.util.ArrayList;

 public class HashMap<K, V> implements MapSet<K, V> {
     // Fields to store the HashMap's size, array of Nodes, and maximum load factor
     private int size;                   // Number of key-value pairs in the map
     private Node<K, V>[] hashMap;        // Array of linked lists for separate chaining
     private double maxLoadFactor;        // Threshold to trigger resizing
 
     /*
      * Inner Node class that represents each entry in the HashMap with a key-value pair.
      * Extends KeyValuePair to use the provided methods for getting and setting the key-value pair.
      * Each Node has a next pointer to enable separate chaining for collision handling.
      */
     private static class Node<K, V> extends KeyValuePair<K, V> {
         Node<K, V> next;  // Pointer to the next node in the linked list
 
         public Node(K key, V value) {
             super(key, value);
             this.next = null;
         }
     }
 
     // Default constructor: initializes with a default capacity of 16 and load factor of 0.75
     public HashMap() {
         this(16);
     }
 
     // Constructor that accepts initial capacity and uses a default load factor of 0.75
     public HashMap(int capacity) {
         this(capacity, 0.75);
     }
 
     // Constructor that accepts both initial capacity and load factor
     public HashMap(int initialCapacity, double loadFactor) {
         this.hashMap = new Node[initialCapacity];
         this.maxLoadFactor = loadFactor;
         this.size = 0;
     }
 
     // Returns the number of bins (array slots) in the hash table
     public int capacity() {
         return hashMap.length;
     }
 
     /*
      * Hash function to compute an index for the given key.
      * Uses Java's hashCode method and ensures the index is within bounds.
      */
     private int hash(K key) {
         return Math.abs(key.hashCode() % capacity());
     }
 
     /*
      * Inserts a key-value pair into the map, or updates the value if the key already exists.
      * Triggers resizing if the current load factor exceeds the maximum load factor.
      * Returns the previous value associated with the key, or null if the key was not present.
      */
     public V put(K key, V value) {
         if (value == null) return null;  // Ignores null values, as per requirements
 
         // Check if resizing is needed based on the load factor
         if ((double) size / capacity() > maxLoadFactor) {
             resize();
         }
 
         int index = hash(key);  // Compute the bin index for this key
         Node<K, V> temp = hashMap[index];
 
         // Traverse the chain at this bin to look for an existing key
         while (temp != null) {
             if (temp.getKey().equals(key)) {
                 V oldValue = temp.getValue();  // Store old value
                 temp.setValue(value);          // Update with new value
                 return oldValue;               // Return old value
             }
             temp = temp.next;
         }
 
         // If key not found, add new node at the head of the linked list in this bin
         Node<K, V> newNode = new Node<>(key, value);
         newNode.next = hashMap[index];
         hashMap[index] = newNode;
         size++;
 
         return null;  // No previous value found
     }
 
     /*
      * Resizes the hash map by doubling its capacity and rehashing all existing entries.
      * Called when the load factor exceeds the maximum load factor.
      */
     private void resize() {
         int newCapacity = capacity() * 2;               // Double the capacity
         Node<K, V>[] newHashMap = new Node[newCapacity]; // Create a new array with the increased capacity
 
         // Rehash all entries into the new array
         for (Node<K, V> bucket : hashMap) {
             Node<K, V> temp = bucket;
             while (temp != null) {
                 int newIndex = Math.abs(temp.getKey().hashCode() % newCapacity);
                 Node<K, V> nextNode = temp.next; // Save the next node
 
                 // Insert the node into the new array
                 temp.next = newHashMap[newIndex];
                 newHashMap[newIndex] = temp;
 
                 temp = nextNode; // Move to the next node in the old array
             }
         }
 
         // Update the hashMap reference to the new array
         hashMap = newHashMap;
     }
 
     /*
      * Retrieves the value associated with the specified key.
      * Returns null if the key is not found in the map.
      */
     public V get(K key) {
         int index = hash(key);  // Compute the bin index for this key
         Node<K, V> temp = hashMap[index];
 
         // Traverse the chain at this bin to find the key
         while (temp != null) {
             if (temp.getKey().equals(key)) {
                 return temp.getValue();  // Return the value if key is found
             }
             temp = temp.next;
         }
         return null;  // Key not found
     }
 
     // Checks if the map contains a mapping for the specified key
     public boolean containsKey(K key) {
         return get(key) != null;
     }
 
     /*
      * Removes a key-value pair from the map and returns the value associated with the key.
      * If the key is not present, returns null.
      */
     public V remove(K key) {
         int index = hash(key);  // Compute the bin index for this key
         Node<K, V> temp = hashMap[index];
         Node<K, V> prev = null;
 
         // Traverse the chain at this bin to find the key
         while (temp != null) {
             if (temp.getKey().equals(key)) {
                 if (prev == null) {
                     // Key is at the head of the chain
                     hashMap[index] = temp.next;
                 } else {
                     // Key is in the middle or end of the chain
                     prev.next = temp.next;
                 }
                 size--;
                 return temp.getValue();  // Return the removed value
             }
             prev = temp;
             temp = temp.next;
         }
         return null;  // Key not found
     }
 
     /*
      * Returns an ArrayList of all keys in the map.
      * Traverses each bin and collects all keys from each node in each linked list.
      */
     public ArrayList<K> keySet() {
         ArrayList<K> keys = new ArrayList<>();
         for (Node<K, V> bucket : hashMap) {
             Node<K, V> temp = bucket;
             while (temp != null) {
                 keys.add(temp.getKey());
                 temp = temp.next;
             }
         }
         return keys;
     }
 
     /*
      * Returns an ArrayList of all values in the map.
      * Traverses each bin and collects all values from each node in each linked list.
      */
     public ArrayList<V> values() {
         ArrayList<V> values = new ArrayList<>();
         for (Node<K, V> bucket : hashMap) {
             Node<K, V> temp = bucket;
             while (temp != null) {
                 values.add(temp.getValue());
                 temp = temp.next;
             }
         }
         return values;
     }
 
     /*
      * Returns an ArrayList of all key-value pairs in the map.
      * Traverses each bin and collects all key-value pairs from each node in each linked list.
      */
     public ArrayList<KeyValuePair<K, V>> entrySet() {
         ArrayList<KeyValuePair<K, V>> entries = new ArrayList<>();
         for (Node<K, V> bucket : hashMap) {
             Node<K, V> temp = bucket;
             while (temp != null) {
                 entries.add(temp);  // Node extends KeyValuePair, so it can be added directly
                 temp = temp.next;
             }
         }
         return entries;
     }
 
     /*
      * Returns the size of the largest bin (max depth of any linked list in the map).
      * Iterates through each bin and finds the length of the longest linked list.
      */
     public int maxDepth() {
         int maxDepth = 0;
         for (Node<K, V> bucket : hashMap) {
             int depth = 0;
             Node<K, V> temp = bucket;
             while (temp != null) {
                 depth++;
                 temp = temp.next;
             }
             maxDepth = Math.max(maxDepth, depth);
         }
         return maxDepth;
     }
 
     // Returns the number of key-value pairs currently stored in the map
     public int size() {
         return size;
     }
 
     // Clears all entries in the hash map by setting each bin to null and resetting size to zero
     public void clear() {
         for (int i = 0; i < capacity(); i++) {
             hashMap[i] = null;
         }
         size = 0;
     }
 }
 