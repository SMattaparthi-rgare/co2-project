package bplustree;

import java.util.HashSet;
import java.util.Set;

/**
 * BPlusTree.java
 *
 * Complete B+ Tree implementation.
 *
 * Features:
 * - Insert
 * - Search
 * - Range Queries
 * - Sequential Traversal
 * - Leaf Node Chaining
 * - Tree Visualization
 *
 * Author: Suresh
 */

public class BPlusTree {

    // Root node
    private BPlusNode root;

    // Maximum keys per node
    private int maxKeys;

    /**
     * Constructor
     *
     * @param maxKeys Maximum keys allowed
     */
    public BPlusTree(int maxKeys) {

        this.maxKeys = maxKeys;

        this.root = new BPlusLeafNode(maxKeys);
    }

    /**
     * Search key in B+ Tree
     *
     * @param key Key to search
     * @return true if found
     */
    public boolean search(int key) {

        return root.search(key);
    }

    /**
     * Insert key-value pair
     *
     * @param key Key
     * @param value Value
     */
    public void insert(int key, String value) {

        BPlusLeafNode leaf = findLeafNode(key);

        leaf.insert(key, value);

        // Handle overflow
        if (leaf.isFull()) {

            splitLeafNode(leaf);
        }
    }

    /**
     * Find leaf node for insertion/search
     *
     * @param key Key
     * @return Leaf node
     */
    private BPlusLeafNode findLeafNode(int key) {

        BPlusNode current = root;

        while (!current.isLeaf()) {

            BPlusInternalNode internal =
                    (BPlusInternalNode) current;

            int childIndex =
                    internal.findChildIndex(key);

            current =
                    internal.getChild(childIndex);
        }

        return (BPlusLeafNode) current;
    }

    /**
     * Split leaf node
     *
     * @param leaf Leaf node
     */
  private void splitLeafNode(BPlusLeafNode leaf) {

    BPlusLeafNode newLeaf =
            (BPlusLeafNode) leaf.split();

    int promotedKey = newLeaf.getFirstKey();

    if (leaf == root) {

        BPlusInternalNode newRoot =
                new BPlusInternalNode(maxKeys);

        newRoot.setChild(0, leaf);
        newRoot.insert(promotedKey, newLeaf);

        leaf.setParent(newRoot);
        newLeaf.setParent(newRoot);

        root = newRoot;

        // ✅ SAFE CHECKPOINT (VERY IMPORTANT)
        if (!validateStructure()) {
            throw new RuntimeException("B+ Tree corrupted after ROOT split");
        }

        return;
    }

    BPlusInternalNode parent = leaf.getParent();

    newLeaf.setParent(parent);

    parent.insert(promotedKey, newLeaf);

    if (parent.isFull()) {
        splitInternalNode(parent);
    }

    // ✅ SAFE CHECKPOINT (VERY IMPORTANT)
    if (!validateStructure()) {
        throw new RuntimeException("B+ Tree corrupted after leaf split");
    }
}

    /**
     * Split internal node
     *
     * @param internal Internal node
     */
    private void splitInternalNode(
            BPlusInternalNode internal) {

        int promotedKey =
                internal.getMiddleKey();

        BPlusInternalNode newInternal =
                (BPlusInternalNode) internal.split();

        // Root split
        if (internal == root) {

            BPlusInternalNode newRoot =
                    new BPlusInternalNode(maxKeys);

         newRoot.setChild(0, internal);

newRoot.insert(promotedKey, newInternal);

internal.setParent(newRoot);

newInternal.setParent(newRoot);

root = newRoot;

            return;
        }

        // Insert into parent
        BPlusInternalNode parent =
                internal.getParent();

        newInternal.setParent(parent);

        parent.insert(promotedKey, newInternal);

        // Recursive overflow handling
        if (parent.isFull()) {

            splitInternalNode(parent);
        }
        if (!validateStructure()) {
    throw new RuntimeException("Corruption after internal split");
}
    }

    /**
     * Perform range query
     *
     * @param startKey Starting key
     * @param endKey Ending key
     */
    public void rangeQuery(
            int startKey,
            int endKey) {

        BPlusLeafNode leaf =
                findLeafNode(startKey);

        leaf.rangeQuery(startKey, endKey);
    }

    /**
     * Traverse leaf nodes sequentially
     */
    public void traverseSequentially() {

        System.out.println(
                "\n====== SEQUENTIAL TRAVERSAL ======"
        );

        BPlusLeafNode leaf = getFirstLeafNode();

      Set<BPlusLeafNode> visited = new HashSet<>();

while (leaf != null && visited.add(leaf)) {
    leaf.printLeafNode();
    leaf = leaf.getNextLeaf();
}

        System.out.println(
                "=================================="
        );
    }

    /**
     * Get first leaf node
     *
     * @return First leaf
     */
    public BPlusLeafNode getFirstLeafNode() {

        BPlusNode current = root;

        while (!current.isLeaf()) {

            current =
                    ((BPlusInternalNode) current)
                            .getChild(0);
        }

        return (BPlusLeafNode) current;
    }

    /**
     * Print tree structure
     */
    public void printTree() {

        System.out.println(
                "\n========== B+ TREE =========="
        );

        printRecursive(root, 0);

        System.out.println(
                "============================="
        );
    }

    /**
     * Recursive tree printer
     *
     * @param node Current node
     * @param level Tree level
     */
    private void printRecursive(
            BPlusNode node,
            int level) {

        if (node == null) {
            return;
        }

        // Indentation
        for (int i = 0; i < level; i++) {

            System.out.print("    ");
        }

        // Print node type
        if (node.isLeaf()) {

            System.out.print("Leaf  : ");

        } else {

            System.out.print("Index : ");
        }

        node.printKeys();

        // Print children recursively
        if (!node.isLeaf()) {

            BPlusInternalNode internal =
                    (BPlusInternalNode) node;

            for (int i = 0;
                 i <= internal.getKeyCount();
                 i++) {

                printRecursive(
                        internal.getChild(i),
                        level + 1
                );
            }
        }
    }

    /**
     * Delete key from tree
     * Simplified delete version
     *
     * @param key Key to delete
     * @return true if deleted
     */
    public boolean delete(int key) {

        BPlusLeafNode leaf =
                findLeafNode(key);

        boolean deleted =
                leaf.delete(key);

        if (deleted) {

            System.out.println(
                    "Key deleted successfully: "
                            + key
            );

        } else {

            System.out.println(
                    "Key not found: "
                            + key
            );
        }

        return deleted;
    }

    /**
     * Count total keys
     *
     * @return Total key count
     */
    public int countTotalKeys() {

        int total = 0;

        BPlusLeafNode leaf =
                getFirstLeafNode();

        while (leaf != null) {

            total += leaf.getKeyCount();

            leaf = leaf.getNextLeaf();
        }

        return total;
    }

    /**
     * Display tree statistics
     */
    public void displayStatistics() {

        System.out.println(
                "\n======= B+ TREE STATISTICS ======="
        );

        System.out.println(
                "Maximum Keys Per Node : "
                        + maxKeys
        );

        System.out.println(
                "Total Keys            : "
                        + countTotalKeys()
        );

        System.out.println(
                "Root Node Type        : "
                        + (root.isLeaf()
                        ? "Leaf"
                        : "Internal")
        );

        System.out.println(
                "=================================="
        );
    }

    /**
     * Get root node
     *
     * @return Root node
     */
    public BPlusNode getRoot() {

        return root;
    }

    /**
     * Get max keys
     *
     * @return Maximum keys
     */
    public int getMaxKeys() {

        return maxKeys;
    }

    /**
 * Get leftmost leaf node
 */
public BPlusLeafNode getFirstLeaf() {

    BPlusNode current = root;

    Set<BPlusNode> visited = new HashSet<>();

    while (!current.isLeaf()) {

        if (!visited.add(current)) {
            throw new RuntimeException("Cycle detected in internal nodes");
        }

        current =
            ((BPlusInternalNode) current).getChild(0);
    }

    return (BPlusLeafNode) current;
}

public void rangeQuerySilent(int startKey, int endKey) {

    BPlusLeafNode current = getFirstLeaf();

    while (current != null) {

        for (int i = 0; i < current.getKeyCount(); i++) {

            int key = current.getKeys()[i];

            if (key >= startKey && key <= endKey) {
                // collect or process
            }

            if (key > endKey) return;
        }

        current = current.getNextLeaf();
    }
}

public boolean validateStructure() {

    Set<BPlusNode> visited = new HashSet<>();
    if (!validateNode(root, visited)) return false;

    Set<BPlusLeafNode> leafVisited = new HashSet<>();
    BPlusLeafNode leaf = getFirstLeafNode();

    while (leaf != null) {

        if (!leafVisited.add(leaf)) return false;

        if (leaf.getNextLeaf() == leaf) return false;

        leaf = leaf.getNextLeaf();
    }

    return true;
}
private boolean validateNode(BPlusNode node, Set<BPlusNode> visited) {

    if (node == null) return false;

    if (!visited.add(node)) return false;

    if (!node.isLeaf()) {

        BPlusInternalNode internal = (BPlusInternalNode) node;

        for (int i = 0; i <= internal.getKeyCount(); i++) {
            if (!validateNode(internal.getChild(i), visited)) {
                return false;
            }
        }
    }

    return true;
}
}