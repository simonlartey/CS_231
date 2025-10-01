
/*
File Name:   BSTMap.java
Author:      Simon Lartey
Date:        11/03/2024
  Description: This file contains an implementation of a Binary Search Tree (BST)
               data structure that maps a set of keys to specific values. The BST
               supports insertion, retrieval, removal, and traversal in sorted order,
               as well as depth calculation. This class implements the MapSet interface.
How to Run:  N/A
*/

import java.util.ArrayList;
import java.util.Comparator;

/**
 * A Binary Search Tree that maps a set of keys to specific values.
 *
 * @param <K> The type of keys maintained by this map.
 * @param <V> The type of mapped values.
 */
public class BSTMap<K, V> implements MapSet<K, V> {

    /**
     * A Node in the Binary Search Tree, holding a key-value pair.
     */
    public static class Node<K, V> extends KeyValuePair<K, V> {
        Node<K, V> leftChild;    // Reference to the left child node
        Node<K, V> rightChild;   // Reference to the right child node

        public Node(K key, V value) {
            super(key, value);  // Initialize the key-value pair
            leftChild = null;
            rightChild = null;
        }
    }

    private Node<K, V> root;         // Root node of the tree
    private int size;                // Number of nodes in the tree
    private Comparator<K> comparator; // Comparator to organize nodes by key

    /**
     * Constructor with a custom comparator.
     * If the comparator is null, a default natural ordering comparator is used.
     *
     * @param comparator The comparator for ordering keys in the tree.
     */
    @SuppressWarnings("unchecked")
    public BSTMap(Comparator<K> comparator) {
        if (comparator != null) {
            this.comparator = comparator;
        } else {
            this.comparator = new Comparator<K>() {
                @Override
                public int compare(K o1, K o2) {
                    return ((Comparable<K>) o1).compareTo(o2);
                }
            };
        }
        this.root = null;
        this.size = 0;
    }

    /**
     * Default constructor with natural ordering.
     */
    public BSTMap() {
        this(null);
    }

    /**
     * Helper method for converting the BST to a formatted string in ascending order.
     *
     * @param cur      The current node in the traversal.
     * @param curDepth The current depth in the tree.
     * @param sb       A StringBuilder to accumulate the formatted output.
     */
    private void toString(Node<K, V> cur, int curDepth, StringBuilder sb) {
        if (cur == null)
            return;

        toString(cur.leftChild, curDepth + 1, sb); // Visit left subtree
        sb.append("\t".repeat(curDepth) + cur + "\n"); // Add current node
        toString(cur.rightChild, curDepth + 1, sb); // Visit right subtree
    }

    /**
     * Returns a string representation of the BST in ascending order.
     */
    public String toString() {
        if (size() == 0) return "(empty BST)";
        StringBuilder sb = new StringBuilder();
        toString(this.root, 0, sb);
        return sb.toString();
    }

    /**
     * Returns the number of nodes in the tree.
     *
     * @return The size of the BST.
     */
    public int size() {
        return size;
    }

    /**
     * Clears all nodes from the tree and resets size to zero.
     */
    public void clear() {
        size = 0;
        root = null;
    }

    /**
     * Adds a key-value pair to the BST. If the key already exists, updates the value.
     *
     * @param key   The key to add or update.
     * @param value The value associated with the key.
     * @return The previous value if the key was present, otherwise null.
     */
    public V put(K key, V value) {
        if (value == null) return null; // Ignore if value is null
        if (root == null) {
            root = new Node<>(key, value); // Create root if tree is empty
            size++;
            return null;
        }
        return put(key, value, root);
    }

    /**
     * Recursive helper for adding a key-value pair to the tree.
     *
     * @param key   The key to add.
     * @param value The value associated with the key.
     * @param cur   The current node during traversal.
     * @return The previous value if the key was present, otherwise null.
     */
    private V put(K key, V value, Node<K, V> cur) {
        int cmp = comparator.compare(key, cur.getKey());
        if (cmp < 0) {
            if (cur.leftChild != null) {
                return put(key, value, cur.leftChild);
            } else {
                cur.leftChild = new Node<>(key, value);
                size++;
                return null;
            }
        } else if (cmp > 0) {
            if (cur.rightChild != null) {
                return put(key, value, cur.rightChild);
            } else {
                cur.rightChild = new Node<>(key, value);
                size++;
                return null;
            }
        } else {
            V oldValue = cur.getValue();
            cur.setValue(value); // Update value if key already exists
            return oldValue;
        }
    }

    /**
     * Retrieves the value associated with a key.
     *
     * @param key The key to search for.
     * @return The value if the key exists, otherwise null.
     */
    public V get(K key) {
        return get(key, root);
    }

    /**
     * Recursive helper to find a key in the tree.
     *
     * @param key The key to search for.
     * @param cur The current node during traversal.
     * @return The value if the key exists, otherwise null.
     */
    private V get(K key, Node<K, V> cur) {
        if (cur == null) return null;
        int cmp = comparator.compare(key, cur.getKey());
        if (cmp < 0) {
            return get(key, cur.leftChild);
        } else if (cmp > 0) {
            return get(key, cur.rightChild);
        } else {
            return cur.getValue();
        }
    }

    /**
     * Checks if the tree contains a specific key.
     *
     * @param key The key to search for.
     * @return True if the key exists, otherwise false.
     */
    public boolean containsKey(K key) {
        return containsKey(key, root);
    }

    private boolean containsKey(K key, Node<K, V> cur) {
        if (cur == null) return false;
        int cmp = comparator.compare(key, cur.getKey());
        if (cmp < 0) {
            return containsKey(key, cur.leftChild);
        } else if (cmp > 0) {
            return containsKey(key, cur.rightChild);
        } else {
            return true;
        }
    }

    /**
     * Returns a list of all keys in the BST in sorted order.
     */
    public ArrayList<K> keySet() {
        ArrayList<K> keys = new ArrayList<>();
        keySet(root, keys);
        return keys;
    }

    private void keySet(Node<K, V> cur, ArrayList<K> output) {
        if (cur == null) return;
        keySet(cur.leftChild, output);
        output.add(cur.getKey());
        keySet(cur.rightChild, output);
    }

    /**
     * Returns a list of all values in the BST in sorted order of keys.
     */
    public ArrayList<V> values() {
        ArrayList<V> values = new ArrayList<>();
        values(root, values);
        return values;
    }

    private void values(Node<K, V> cur, ArrayList<V> output) {
        if (cur == null) return;
        values(cur.leftChild, output);
        output.add(cur.getValue());
        values(cur.rightChild, output);
    }

    /**
     * Returns a list of all key-value pairs in the BST in sorted order of keys.
     */
    public ArrayList<KeyValuePair<K, V>> entrySet() {
        ArrayList<KeyValuePair<K, V>> entries = new ArrayList<>();
        entrySet(root, entries);
        return entries;
    }

    private void entrySet(Node<K, V> cur, ArrayList<KeyValuePair<K, V>> output) {
        if (cur == null) return;
        entrySet(cur.leftChild, output);
        output.add(cur);
        entrySet(cur.rightChild, output);
    }

    /**
     * Returns the maximum depth (height) of the BST.
     */
    public int maxDepth() {
        return maxDepth(root);
    }

    private int maxDepth(Node<K, V> cur) {
        if (cur == null) return 0;
        int leftDepth = maxDepth(cur.leftChild);
        int rightDepth = maxDepth(cur.rightChild);
        return Math.max(leftDepth, rightDepth) + 1;
    }

    /**
     * Removes a key from the BST, returning the associated value, or null if the key is not found.
     *
     * @param key The key to remove.
     * @return The value associated with the removed key, or null if the key was not found.
     */
    public V remove(K key) {
        if (root == null) return null; // If the tree is empty, nothing to remove
    
        Node<K, V> dummyParent = new Node<>(null, null); // Temporary dummy parent
        Node<K, V> nodeToRemove = findNode(key, root, dummyParent);
    
        if (nodeToRemove == null) return null; // If the key doesn't exist, return null
    
        V removedValue = nodeToRemove.getValue(); // Store the value to return after removal
        handleReplacement(nodeToRemove, dummyParent); // Remove the node
        size--; // Decrement size after successful removal
        return removedValue;
    }
    

    /**
     * Helper method to find a node with a specified key.
     *
     * @param key The key to search for.
     * @param cur The current node in traversal.
     * @param parent The parent of the node being searched.
     * @return The node with the specified key, or null if not found.
     */
    private Node<K, V> findNode(K key, Node<K, V> cur, Node<K, V> parent) {
        if (cur == null) return null;
        int cmp = comparator.compare(key, cur.getKey());
        if (cmp < 0) {
            return findNode(key, cur.leftChild, cur); // Pass cur as parent in the left subtree
        } else if (cmp > 0) {
            return findNode(key, cur.rightChild, cur); // Pass cur as parent in the right subtree
        } else {
            return cur; // Found the node
        }
    }
    

    /**
     * Helper method to handle node replacement when removing a node.
     *
     * @param toDelete The node to be deleted.
     * @param toDeleteParent The parent of the node to be deleted.
     */
    private void handleReplacement(Node<K, V> toDelete, Node<K, V> toDeleteParent) {
        Node<K, V> replacement;
    
        if (toDelete.leftChild == null) {
            // Case 1: No left child; replace with right child
            replacement = toDelete.rightChild;
        } else if (toDelete.rightChild == null) {
            // Case 2: No right child; replace with left child
            replacement = toDelete.leftChild;
        } else {
            // Case 3: Node has two children, find the in-order successor
            Node<K, V> minRight = toDelete.rightChild;
            Node<K, V> minRightParent = toDelete;
    
            // Find the leftmost child in the right subtree
            while (minRight.leftChild != null) {
                minRightParent = minRight;
                minRight = minRight.leftChild;
            }
    
            // Move the in-order successor into toDelete's position
            if (minRightParent != toDelete) {
                minRightParent.leftChild = minRight.rightChild;
                minRight.rightChild = toDelete.rightChild;
            }
            minRight.leftChild = toDelete.leftChild;
            replacement = minRight;
        }
    
        // Connect replacement node to the parent
        if (toDeleteParent.leftChild == toDelete) {
            toDeleteParent.leftChild = replacement;
        } else if (toDeleteParent.rightChild == toDelete) {
            toDeleteParent.rightChild = replacement;
        } else {
            // If there is no parent, this was the root node
            root = replacement;
        }
    }
}    
