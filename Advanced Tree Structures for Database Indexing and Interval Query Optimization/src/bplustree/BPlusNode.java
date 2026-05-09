package bplustree;

/**
 * BPlusNode.java
 * 
 * Abstract base class for all B+ Tree nodes.
 * Parent class for:
 * - BPlusInternalNode
 * - BPlusLeafNode
 * 
 * Features:
 * - Common key storage
 * - Node properties
 * - Utility methods
 * 
 * Author: Suresh
 */

public abstract class BPlusNode {

    // Maximum number of keys allowed
    protected int maxKeys;

    // Current number of keys
    protected int keyCount;

    // Array of keys
    protected int[] keys;

    // Parent reference
    protected BPlusInternalNode parent;

    // Indicates whether node is leaf
    protected boolean isLeaf;

    /**
     * Constructor
     * 
     * @param maxKeys Maximum keys allowed
     * @param isLeaf Whether node is leaf
     */
    public BPlusNode(int maxKeys, boolean isLeaf) {

        this.maxKeys = maxKeys;
        this.isLeaf = isLeaf;

        this.keys = new int[maxKeys + 1];

        this.keyCount = 0;

        this.parent = null;
    }

    /**
     * Check whether node is full
     * 
     * @return true if full
     */
    public boolean isFull() {

        return keyCount == maxKeys;
    }

    /**
     * Check whether node is underflow
     * 
     * @return true if under minimum capacity
     */
    public boolean isUnderflow() {

        int minimumKeys = (int) Math.ceil(maxKeys / 2.0);

        return keyCount < minimumKeys;
    }

    /**
     * Get key at given index
     * 
     * @param index Key index
     * @return Key value
     */
    public int getKey(int index) {

        if (index < 0 || index >= keyCount) {

            throw new IndexOutOfBoundsException(
                    "Invalid key index."
            );
        }

        return keys[index];
    }

    /**
     * Set key at given index
     * 
     * @param index Key index
     * @param value Key value
     */
    public void setKey(int index, int value) {

        if (index < 0 || index >= keys.length) {

            throw new IndexOutOfBoundsException(
                    "Invalid key index."
            );
        }

        keys[index] = value;
    }

    /**
     * Insert key in sorted order
     * 
     * @param key Key to insert
     */
    protected void insertKey(int key) {

        int i = keyCount - 1;

        // Shift keys right
        while (i >= 0 && keys[i] > key) {

            keys[i + 1] = keys[i];

            i--;
        }

        keys[i + 1] = key;

        keyCount++;
    }

    /**
     * Remove key from node
     * 
     * @param key Key to remove
     * @return true if removed
     */
    protected boolean removeKey(int key) {

        int index = findKeyIndex(key);

        if (index == -1) {
            return false;
        }

        // Shift left
        for (int i = index; i < keyCount - 1; i++) {

            keys[i] = keys[i + 1];
        }

        keyCount--;

        return true;
    }

    /**
     * Find key index
     * 
     * @param key Key to search
     * @return Index or -1
     */
    public int findKeyIndex(int key) {

        for (int i = 0; i < keyCount; i++) {

            if (keys[i] == key) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Check if key exists
     * 
     * @param key Key to search
     * @return true if exists
     */
    public boolean containsKey(int key) {

        return findKeyIndex(key) != -1;
    }

    /**
     * Get first key
     * 
     * @return First key
     */
    public int getFirstKey() {

        if (keyCount == 0) {

            throw new IllegalStateException(
                    "Node contains no keys."
            );
        }

        return keys[0];
    }

    /**
     * Get last key
     * 
     * @return Last key
     */
    public int getLastKey() {

        if (keyCount == 0) {

            throw new IllegalStateException(
                    "Node contains no keys."
            );
        }

        return keys[keyCount - 1];
    }

    /**
     * Print node keys
     */
    public void printKeys() {

        System.out.print("[ ");

        for (int i = 0; i < keyCount; i++) {

            System.out.print(keys[i]);

            if (i != keyCount - 1) {
                System.out.print(" | ");
            }
        }

        System.out.println(" ]");
    }

    /**
     * Display node details
     */
    public void displayNodeInfo() {

        System.out.println("\n========== NODE INFO ==========");

        System.out.println("Leaf Node          : " + isLeaf);

        System.out.println("Key Count          : " + keyCount);

        System.out.println("Maximum Keys       : " + maxKeys);

        System.out.print("Keys               : ");

        for (int i = 0; i < keyCount; i++) {

            System.out.print(keys[i] + " ");
        }

        System.out.println();

        System.out.println("================================");
    }

    /**
     * Abstract method for splitting node
     * 
     * @return New split node
     */
    public abstract BPlusNode split();

    /**
     * Abstract search method
     * 
     * @param key Key to search
     * @return true if found
     */
    public abstract boolean search(int key);

    /**
     * Get key count
     * 
     * @return Key count
     */
    public int getKeyCount() {

        return keyCount;
    }

    /**
     * Check if node is leaf
     * 
     * @return true if leaf
     */
    public boolean isLeaf() {

        return isLeaf;
    }

    /**
     * Get parent node
     * 
     * @return Parent node
     */
    public BPlusInternalNode getParent() {

        return parent;
    }

    /**
     * Set parent node
     * 
     * @param parent Parent node
     */
    public void setParent(BPlusInternalNode parent) {

        this.parent = parent;
    }

    /**
     * Get all keys
     * 
     * @return Key array
     */
    public int[] getKeys() {

        return keys;
    }
}