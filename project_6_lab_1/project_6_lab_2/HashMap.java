/*
 * File: HashMap.java
 * Author: Simon Lartey
 * Date: 11/07/2024
 * Description: This file contains the simplified implementation of a HashMap data structure for lab checkpoint testing.
 */

 import java.util.ArrayList;

 public class HashMap<K, V> implements MapSet<K, V> {
     private int size;
     private Node<K, V>[] hashMap;
     private double maxLoadFactor;
 
     private static class Node<K, V> extends KeyValuePair<K, V> {
         Node<K, V> next;
 
         public Node(K key, V value) {
             super(key, value);
             this.next = null;
         }
     }
 
     public HashMap() {
         this(16);
     }
 
     public HashMap(int capacity) {
         this(capacity, 0.75);
     }
 
     public HashMap(int initialCapacity, double loadFactor) {
         this.hashMap = new Node[initialCapacity];
         this.maxLoadFactor = loadFactor;
         this.size = 0;
     }
 
     public int capacity() {
         return hashMap.length;
     }
 
     private int hash(K key) {
         return Math.abs(key.hashCode() % capacity());
     }
 
     public String toString() {
         String output = "";
         for (int i = 0; i < this.capacity(); i++) {
             Node<K, V> temp = this.hashMap[i];
             output += "bin " + i + ": ";
             while (temp != null) {
                 output += temp.toString() + " | ";
                 temp = temp.next;
             }
             output += "\n";
         }
         return output;
     }
 
     public int size() {
         return size;
     }
 
     public void clear() {
         for (int i = 0; i < capacity(); i++) {
             hashMap[i] = null;
         }
         size = 0;
     }
 
     public V put(K key, V value) {
         if (value == null) return null;
         
         int index = hash(key);
         Node<K, V> temp = hashMap[index];
 
         while (temp != null) {
             if (temp.getKey().equals(key)) {
                 V oldValue = temp.getValue();
                 temp.setValue(value);
                 return oldValue;
             }
             temp = temp.next;
         }
 
         Node<K, V> newNode = new Node<>(key, value);
         newNode.next = hashMap[index];
         hashMap[index] = newNode;
         size++;
         return null;
     }
 
     public V get(K key) {
         int index = hash(key);
         Node<K, V> temp = hashMap[index];
 
         while (temp != null) {
             if (temp.getKey().equals(key)) {
                 return temp.getValue();
             }
             temp = temp.next;
         }
         return null;
     }
 
     // Stub methods to satisfy the MapSet interface, with minimal implementations for now
     public ArrayList<K> keySet() {
         return new ArrayList<>();
     }
 
     public ArrayList<V> values() {
         return new ArrayList<>();
     }
 
     public ArrayList<KeyValuePair<K, V>> entrySet() {
         return new ArrayList<>();
     }
 
     public boolean containsKey(K key) {
         return get(key) != null;
     }
 
     public V remove(K key) {
         int index = hash(key);
         Node<K, V> temp = hashMap[index];
         Node<K, V> prev = null;
         while (temp != null) {
             if (temp.getKey().equals(key)) {
                 if (prev == null) {
                     hashMap[index] = temp.next;
                 } else {
                     prev.next = temp.next;
                 }
                 size--;
                 return temp.getValue();
             }
             prev = temp;
             temp = temp.next;
         }
         return null;
     }
 
     public int maxDepth() {
         return 0; // Placeholder value
     }
 }
 