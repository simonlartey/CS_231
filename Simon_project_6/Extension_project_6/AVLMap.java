/*
 * File: AVLMap.java
 * Author: Simon Lartey
 * Date: 11/07/2024
 * Description: This file contains an implementation of a self-balancing AVL Tree
 *              as a map structure (AVLMap) that maintains efficient operations
 *              for insertion, deletion, and search by balancing the tree with rotations.
 */


import java.util.ArrayList;
import java.util.Comparator;



/**
 * AVLMap class implementing the MapSet interface.
 * This class uses an AVL Tree (a self-balancing binary search tree) to store key-value pairs.
 * It provides efficient insert, remove, and search operations with balanced tree properties,
 * ensuring O(log n) complexity for operations.
 *
 * @param <K> Type of keys in the map
 * @param <V> Type of values in the map
 */
public class AVLMap<K, V> implements MapSet<K, V> {


    /**
     * Node class representing a single node in the AVL Tree.
     * Each node stores a key-value pair and pointers to left and right child nodes.
     * Additionally, each node maintains a height field to support balancing.
     */

    private class Node<K, V> extends KeyValuePair<K, V> {
        Node<K, V> left, right;
        int height;

        Node(K key, V value) {
            super(key, value);
            height = 1; // Initial height for a new node
        }
    }

    private Node<K, V> root;   // Root node of the AVL Tree
    private int size;          // Number of elements in the AVL Tree
    private Comparator<K> comparator;   // Comparator to order the keys



    /**
     * Default constructor that uses natural ordering for the keys.
     */
    public AVLMap() {
        this(null);
    }


     /**
     * Constructor that accepts a custom comparator for ordering keys.
     * If no comparator is provided, the natural ordering is used.
     *
     * @param comparator Comparator to define key order
     */
    public AVLMap(Comparator<K> comparator) {
        this.comparator = (comparator != null) ? comparator : (k1, k2) -> ((Comparable<K>) k1).compareTo(k2);
        root = null;
        size = 0;
    }


    /**
     * Helper method to get the height of a node.
     *
     * @param node The node whose height is queried
     * @return Height of the node, or 0 if the node is null
     */
    private int height(Node<K, V> node) {
        return (node == null) ? 0 : node.height;
    }


        /**
     * Helper method to calculate the balance factor of a node.
     * Balance factor = height of left subtree - height of right subtree.
     *
     * @param node The node to check for balance
     * @return Balance factor of the node
     */

    private int balanceFactor(Node<K, V> node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }


     /**
     * Updates the height of a node based on the heights of its children.
     *
     * @param node The node whose height needs to be updated
     */
    
    private void updateHeight(Node<K, V> node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

     /**
     * Performs a right rotation around the given node to balance the tree.
     *
     * @param y The node to rotate
     * @return The new root of the rotated subtree
     */
    private Node<K, V> rotateRight(Node<K, V> y) {
        Node<K, V> x = y.left;
        y.left = x.right;
        x.right = y;
        updateHeight(y);
        updateHeight(x);
        return x;
    }

     /**
     * Performs a left rotation around the given node to balance the tree.
     *
     * @param x The node to rotate
     * @return The new root of the rotated subtree
     */
    private Node<K, V> rotateLeft(Node<K, V> x) {
        Node<K, V> y = x.right;
        x.right = y.left;
        y.left = x;
        updateHeight(x);
        updateHeight(y);
        return y;
    }


    /**
     * Balances the given node based on its balance factor.
     * Uses rotations to maintain AVL properties.
     *
     * @param node The node to balance
     * @return The balanced node
     */

    private Node<K, V> balance(Node<K, V> node) {
        updateHeight(node);
        int balance = balanceFactor(node);

        // Left heavy
        if (balance > 1) {
            if (balanceFactor(node.left) < 0) {
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node);
        }
        // Right heavy
        if (balance < -1) {
            if (balanceFactor(node.right) > 0) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }
        return node; // Node is balanced
    }

   
    
     /**
     * Inserts a key-value pair into the AVL Tree, balancing as necessary.
     *
     * @param key   Key to insert
     * @param value Value to associate with the key
     * @return The previous value associated with the key, or null if it is a new entry
     */
    @Override

    public V put(K key, V value) {
        if (value == null) return null;
        Node<K, V> insertedNode = new Node<>(key, value);
        root = insert(root, insertedNode);
        size++;
        return null;
    }



     /**
     * Recursive helper method for inserting a node into the tree and balancing it.
     *
     * @param node          Current node being checked
     * @param insertedNode  New node to insert
     * @return The balanced subtree root
     */

    private Node<K, V> insert(Node<K, V> node, Node<K, V> insertedNode) {
        if (node == null) return insertedNode;

        int cmp = comparator.compare(insertedNode.getKey(), node.getKey());
        if (cmp < 0) {
            node.left = insert(node.left, insertedNode);
        } else if (cmp > 0) {
            node.right = insert(node.right, insertedNode);
        } else {
            node.setValue(insertedNode.getValue()); // Update value if key already exists
            return node;
        }
        return balance(node);
    }

    // Retrieve the value associated with the specified key
    @Override
    public V get(K key) {
        Node<K, V> node = getNode(root, key);
        return (node == null) ? null : node.getValue();
    }


     /**
     * Helper method to find a node with the specified key.
     *
     * @param node Current node being checked
     * @param key  Key to search for
     * @return The node containing the key, or null if not found
     */

    private Node<K, V> getNode(Node<K, V> node, K key) {
        if (node == null) return null;
        int cmp = comparator.compare(key, node.getKey());
        if (cmp < 0) return getNode(node.left, key);
        if (cmp > 0) return getNode(node.right, key);
        return node;
    }

    // Check if a key exists in the map
    @Override
    public boolean containsKey(K key) {
        return getNode(root, key) != null;
    }

    // Return all keys in sorted order
    @Override
    public ArrayList<K> keySet() {
        ArrayList<K> keys = new ArrayList<>();
        inOrderKeyTraversal(root, keys);
        return keys;
    }

    private void inOrderKeyTraversal(Node<K, V> node, ArrayList<K> list) {
        if (node == null) return;
        inOrderKeyTraversal(node.left, list);
        list.add(node.getKey());
        inOrderKeyTraversal(node.right, list);
    }

    // Return all values in sorted order of keys
    @Override
    public ArrayList<V> values() {
        ArrayList<V> values = new ArrayList<>();
        inOrderValueTraversal(root, values);
        return values;
    }

    private void inOrderValueTraversal(Node<K, V> node, ArrayList<V> list) {
        if (node == null) return;
        inOrderValueTraversal(node.left, list);
        list.add(node.getValue());
        inOrderValueTraversal(node.right, list);
    }

    // Return all key-value pairs in sorted order of keys
    @Override
    public ArrayList<KeyValuePair<K, V>> entrySet() {
        ArrayList<KeyValuePair<K, V>> entries = new ArrayList<>();
        inOrderEntryTraversal(root, entries);
        return entries;
    }

    private void inOrderEntryTraversal(Node<K, V> node, ArrayList<KeyValuePair<K, V>> list) {
        if (node == null) return;
        inOrderEntryTraversal(node.left, list);
        list.add(node);
        inOrderEntryTraversal(node.right, list);
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        root = null;
        size = 0;
    }

     // Other methods (e.g., containsKey, keySet, values, entrySet, etc.) provide sorted traversal, depth calculations, 
    // and removals with similar logic, using in-order traversal for sorted access.
  
    /**
     * Removes a key from the AVL Tree, if present, and balances the tree as necessary.
     *
     * @param key Key to remove
     * @return The value associated with the removed key, or null if the key was not present
     */
    @Override
    
    public V remove(K key) {
        Node<K, V> node = getNode(root, key);
        if (node == null) {
            return null;
        }
        V removedValue = node.getValue(); // Store the value to return later
        root = remove(root, key);
        size--;
        return removedValue;
    }


     /**
     * Recursive helper for removing a node from the tree and rebalancing.
     *
     * @param node Current node being checked
     * @param key  Key to remove
     * @return The balanced subtree root
     */
    private Node<K, V> remove(Node<K, V> node, K key) {
        if (node == null) return null;

        int cmp = comparator.compare(key, node.getKey());
        if (cmp < 0) {
            node.left = remove(node.left, key);
        } else if (cmp > 0) {
            node.right = remove(node.right, key);
        } else {
            // Node to be removed found
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            // Find the smallest node in the right subtree
            Node<K, V> minNode = getMin(node.right);
            node = new Node<>(minNode.getKey(), minNode.getValue()); // Replace with minNode's key and value
            node.right = remove(node.right, minNode.getKey());
        }
        return balance(node);
    }

    private Node<K, V> getMin(Node<K, V> node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    @Override
    public int maxDepth() {
        return height(root);
    }
}
