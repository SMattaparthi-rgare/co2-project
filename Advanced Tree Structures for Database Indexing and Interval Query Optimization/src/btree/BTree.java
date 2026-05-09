package btree;

/**
 * BTree.java
 * 
 * Main B-Tree implementation.
 * Supports:
 * - Insert
 * - Search
 * - Traversal
 * - Tree display
 * 
 * Author: Suresh
 */

public class BTree {

    // Root node
    private BTreeNode root;

    // Minimum degree
    private int t;

    /**
     * Constructor
     * 
     * @param t Minimum degree
     */
    public BTree(int t) {

        this.root = null;
        this.t = t;
    }

    /**
     * Traverse the complete B-Tree
     */
    public void traverse() {

        if (root != null) {
            root.traverse();
        }

        System.out.println();
    }

    /**
     * Search a key in B-Tree
     * 
     * @param key Key to search
     * @return Node containing key or null
     */
    public BTreeNode search(int key) {

        if (root == null) {
            return null;
        }

        return root.search(key);
    }

    /**
     * Insert a key into B-Tree
     * 
     * @param key Key to insert
     */
    public void insert(int key) {

        // If tree is empty
        if (root == null) {

            root = new BTreeNode(t, true);

            root.keys[0] = key;
            root.numberOfKeys = 1;

        } else {

            // If root is full
            if (root.numberOfKeys == (2 * t - 1)) {

                // Create new root
                BTreeNode newRoot = new BTreeNode(t, false);

                // Old root becomes child
                newRoot.children[0] = root;

                // Split old root
                newRoot.splitChild(0, root);

                // Decide child for insertion
                int i = 0;

                if (newRoot.keys[0] < key) {
                    i++;
                }

                newRoot.children[i].insertNonFull(key);

                // Update root
                root = newRoot;

            } else {

                // Insert into non-full root
                root.insertNonFull(key);
            }
        }
    }

    /**
     * Display B-Tree structure
     */
    public void displayTree() {

        System.out.println("\n========== B-TREE STRUCTURE ==========");

        if (root == null) {

            System.out.println("Tree is empty.");
            return;
        }

        displayRecursive(root, 0);

        System.out.println("======================================");
    }

    /**
     * Recursive tree display helper
     * 
     * @param node Current node
     * @param level Tree level
     */
    private void displayRecursive(BTreeNode node, int level) {

        if (node == null) {
            return;
        }

        // Indentation for levels
        for (int i = 0; i < level; i++) {
            System.out.print("    ");
        }

        // Print node keys
        System.out.print("Level " + level + ": ");

        node.displayNode();

        // Recursively display children
        if (!node.isLeaf) {

            for (int i = 0; i <= node.numberOfKeys; i++) {

                if (node.children[i] != null) {
                    displayRecursive(node.children[i], level + 1);
                }
            }
        }
    }

    /**
     * Get root node
     * 
     * @return Root node
     */
    public BTreeNode getRoot() {
        return root;
    }

    /**
     * Get minimum degree
     * 
     * @return Minimum degree
     */
    public int getMinimumDegree() {
        return t;
    }

    /**
     * Check if tree is empty
     * 
     * @return true if empty
     */
    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Count total nodes in tree
     * 
     * @return Total node count
     */
    public int countNodes() {

        return countNodesRecursive(root);
    }

    /**
     * Recursive node count helper
     * 
     * @param node Current node
     * @return Node count
     */
    private int countNodesRecursive(BTreeNode node) {

        if (node == null) {
            return 0;
        }

        int count = 1;

        if (!node.isLeaf) {

            for (int i = 0; i <= node.numberOfKeys; i++) {

                count += countNodesRecursive(node.children[i]);
            }
        }

        return count;
    }

    /**
     * Count total keys in tree
     * 
     * @return Total key count
     */
    public int countKeys() {

        return countKeysRecursive(root);
    }

    /**
     * Recursive key count helper
     * 
     * @param node Current node
     * @return Key count
     */
    private int countKeysRecursive(BTreeNode node) {

        if (node == null) {
            return 0;
        }

        int count = node.numberOfKeys;

        if (!node.isLeaf) {

            for (int i = 0; i <= node.numberOfKeys; i++) {

                count += countKeysRecursive(node.children[i]);
            }
        }

        return count;
    }
}