package btree;

/**
 * BTreeNode.java
 * 
 * Represents a single node in the B-Tree.
 * Each node contains:
 * - Multiple keys
 * - Child pointers
 * - Leaf indicator
 * - Current number of keys
 * 
 * Author: Suresh
 */

public class BTreeNode {

    // Minimum degree of the B-Tree
    int t;

    // Array of keys
    int[] keys;

    // Array of child references
    BTreeNode[] children;

    // Current number of keys
    int numberOfKeys;

    // True if node is leaf
    boolean isLeaf;

    /**
     * Constructor
     * 
     * @param t Minimum degree
     * @param isLeaf Whether node is leaf
     */
    public BTreeNode(int t, boolean isLeaf) {

        this.t = t;
        this.isLeaf = isLeaf;

        // Maximum keys = 2t - 1
        this.keys = new int[2 * t - 1];

        // Maximum children = 2t
        this.children = new BTreeNode[2 * t];

        this.numberOfKeys = 0;
    }

    /**
     * Traverse all nodes in subtree rooted with this node
     */
    public void traverse() {

        int i;

        for (i = 0; i < numberOfKeys; i++) {

            // Traverse child before printing key
            if (!isLeaf) {
                children[i].traverse();
            }

            System.out.print(keys[i] + " ");
        }

        // Traverse last child
        if (!isLeaf) {
            children[i].traverse();
        }
    }

    /**
     * Search a key in subtree rooted with this node
     * 
     * @param key Key to search
     * @return BTreeNode containing key or null
     */
    public BTreeNode search(int key) {

        int i = 0;

        // Find first key greater than or equal to key
        while (i < numberOfKeys && key > keys[i]) {
            i++;
        }

        // If key found
        if (i < numberOfKeys && keys[i] == key) {
            return this;
        }

        // If leaf node, key not found
        if (isLeaf) {
            return null;
        }

        // Search in child
        return children[i].search(key);
    }

    /**
     * Insert a new key into non-full node
     * 
     * @param key Key to insert
     */
    public void insertNonFull(int key) {

        int i = numberOfKeys - 1;

        // If node is leaf
        if (isLeaf) {

            // Shift keys greater than key
            while (i >= 0 && keys[i] > key) {

                keys[i + 1] = keys[i];
                i--;
            }

            // Insert key
            keys[i + 1] = key;
            numberOfKeys++;

        } else {

            // Find child to insert into
            while (i >= 0 && keys[i] > key) {
                i--;
            }

            i++;

            // If child is full, split it
            if (children[i].numberOfKeys == (2 * t - 1)) {

                splitChild(i, children[i]);

                // Decide which child gets new key
                if (keys[i] < key) {
                    i++;
                }
            }

            children[i].insertNonFull(key);
        }
    }

    /**
     * Split child node
     * 
     * @param index Index of child
     * @param fullChild Full child node
     */
    public void splitChild(int index, BTreeNode fullChild) {

        // Create new node
        BTreeNode newNode = new BTreeNode(fullChild.t, fullChild.isLeaf);

        // New node gets t-1 keys
        newNode.numberOfKeys = t - 1;

        // Copy last t-1 keys
        for (int j = 0; j < t - 1; j++) {
            newNode.keys[j] = fullChild.keys[j + t];
        }

        // Copy children if not leaf
        if (!fullChild.isLeaf) {

            for (int j = 0; j < t; j++) {
                newNode.children[j] = fullChild.children[j + t];
            }
        }

        // Reduce keys in full child
        fullChild.numberOfKeys = t - 1;

        // Shift children to make space
        for (int j = numberOfKeys; j >= index + 1; j--) {
            children[j + 1] = children[j];
        }

        // Link new child
        children[index + 1] = newNode;

        // Shift keys
        for (int j = numberOfKeys - 1; j >= index; j--) {
            keys[j + 1] = keys[j];
        }

        // Move middle key up
        keys[index] = fullChild.keys[t - 1];

        // Increment key count
        numberOfKeys++;
    }

    /**
     * Display node details
     */
    public void displayNode() {

        System.out.print("[ ");

        for (int i = 0; i < numberOfKeys; i++) {
            System.out.print(keys[i] + " ");
        }

        System.out.println("]");
    }
}