package bplustree;

import java.util.HashSet;
import java.util.Set;

/**
 * BPlusLeafNode.java
 *
 * Corrected and Safe B+ Tree Leaf Node
 *
 * Features:
 * - Stores actual key-value pairs
 * - Safe doubly linked leaves
 * - Proper split logic
 * - Duplicate prevention
 * - Infinite cycle detection
 * - Robust range traversal
 *
 * Author: Suresh
 */

public class BPlusLeafNode extends BPlusNode {

    /**
     * Pointer to next leaf node
     */
    private BPlusLeafNode nextLeaf;

    /**
     * Pointer to previous leaf node
     */
    private BPlusLeafNode previousLeaf;

    /**
     * Values associated with keys
     */
    private String[] values;

    /**
     * Constructor
     *
     * @param maxKeys maximum keys allowed
     */
    public BPlusLeafNode(int maxKeys) {

        super(maxKeys, true);

        this.values = new String[maxKeys + 1];

        this.nextLeaf = null;

        this.previousLeaf = null;
    }

    // =====================================================
    // INSERT OPERATION
    // =====================================================

    /**
     * Insert key-value pair in sorted order
     *
     * Duplicate keys are updated instead
     *
     * @param key key
     * @param value value
     */
    public void insert(int key, String value) {

        /*
         * Prevent duplicate keys
         */
        for (int i = 0; i < keyCount; i++) {

            if (keys[i] == key) {

                values[i] = value;

                return;
            }
        }

        int i = keyCount - 1;

        /*
         * Shift greater keys right
         */
        while (i >= 0 && keys[i] > key) {

            keys[i + 1] = keys[i];

            values[i + 1] = values[i];

            i--;
        }

        /*
         * Insert new key
         */
        keys[i + 1] = key;

        values[i + 1] = value;

        keyCount++;
    }

    // =====================================================
    // SEARCH OPERATION
    // =====================================================

    /**
     * Search key in leaf
     *
     * @param key key
     * @return true if found
     */
    @Override
    public boolean search(int key) {

        for (int i = 0; i < keyCount; i++) {

            if (keys[i] == key) {

                return true;
            }
        }

        return false;
    }

    /**
     * Get value associated with key
     *
     * @param key key
     * @return value or null
     */
    public String getValue(int key) {

        for (int i = 0; i < keyCount; i++) {

            if (keys[i] == key) {

                return values[i];
            }
        }

        return null;
    }

    // =====================================================
    // DELETE OPERATION
    // =====================================================

    /**
     * Delete key from leaf
     *
     * @param key key
     * @return true if deleted
     */
    public boolean delete(int key) {

        int index = findKeyIndex(key);

        if (index == -1) {

            return false;
        }

        /*
         * Shift left
         */
        for (int i = index; i < keyCount - 1; i++) {

            keys[i] = keys[i + 1];

            values[i] = values[i + 1];
        }

        /*
         * Clear last slot
         */
        keys[keyCount - 1] = 0;

        values[keyCount - 1] = null;

        keyCount--;

        return true;
    }

    // =====================================================
    // SPLIT OPERATION
    // =====================================================

    /**
     * Split leaf node safely
     *
     * @return new right-side leaf
     */
    @Override
public BPlusNode split() {

    int midIndex = keyCount / 2;

    BPlusLeafNode newLeaf =
            new BPlusLeafNode(maxKeys);

    // Copy second half keys
    for (int i = midIndex; i < keyCount; i++) {

        newLeaf.keys[newLeaf.keyCount] = this.keys[i];

        newLeaf.values[newLeaf.keyCount] = this.values[i];

        newLeaf.keyCount++;
    }

    // Remove copied keys from old leaf
    for (int i = midIndex; i < keyCount; i++) {

        this.keys[i] = 0;

        this.values[i] = null;
    }

    // Update current node key count
    this.keyCount = midIndex;

    // ==========================================
    // SAFE LEAF LINKING
    // ==========================================

    BPlusLeafNode oldNext = this.nextLeaf;

    // Current -> NewLeaf
    this.nextLeaf = newLeaf;

    // NewLeaf -> OldNext
    newLeaf.nextLeaf = oldNext;

    // Previous link
    newLeaf.previousLeaf = this;

    // Fix old next previous pointer
    if (oldNext != null) {

        oldNext.previousLeaf = newLeaf;
    }

    // ==========================================
    // SELF LOOP PROTECTION
    // ==========================================

    if (this.nextLeaf == this) {

        this.nextLeaf = null;
    }

    if (newLeaf.nextLeaf == newLeaf) {

        newLeaf.nextLeaf = null;
    }

    if (newLeaf.previousLeaf == newLeaf) {

        newLeaf.previousLeaf = null;
    }

    return newLeaf;
}

    // =====================================================
    // RANGE QUERY
    // =====================================================

    /**
     * Safe range query traversal
     *
     * @param startKey start key
     * @param endKey end key
     */
   public void rangeQuery(int startKey, int endKey) {

    System.out.println(
            "\n======= RANGE QUERY RESULT ======="
    );

    BPlusLeafNode current = this;
    int safetyCounter = 0;

while (current != null && safetyCounter < 1000) {

        for (int i = 0; i < current.keyCount; i++) {

            int key = current.keys[i];

            if (key >= startKey && key <= endKey) {

                System.out.println(
                        "Key: " + key
                                + " | Value: "
                                + current.values[i]
                );
            }

            // STOP immediately
            if (key > endKey) {

                System.out.println(
                        "=================================="
                );

                return;
            }
        }
safetyCounter++;
        current = current.nextLeaf;
    }

    System.out.println(
            "=================================="
    );
}

    // =====================================================
    // PRINT LEAF NODE
    // =====================================================

    /**
     * Print current leaf node
     */
    public void printLeafNode() {

        System.out.print("[ ");

        for (int i = 0; i < keyCount; i++) {

            System.out.print(
                    keys[i]
                            + ":"
                            + values[i]
            );

            if (i != keyCount - 1) {

                System.out.print(" | ");
            }
        }

        System.out.println(" ]");
    }

    /**
     * Print complete leaf chain safely
     *
     * @param startLeaf first leaf
     */
    public static void printLeafChain(
            BPlusLeafNode startLeaf) {

        System.out.println(
                "\n======= LEAF NODE CHAIN ======="
        );

        BPlusLeafNode current = startLeaf;

        Set<BPlusLeafNode> visited =
                new HashSet<>();

        while (current != null) {

            /*
             * Detect cycle
             */
            if (visited.contains(current)) {

                System.out.println(
                        "WARNING: Infinite leaf cycle detected."
                );

                break;
            }

            visited.add(current);

            current.printLeafNode();

            current = current.nextLeaf;
        }

        System.out.println(
                "================================"
        );
    }

    // =====================================================
    // DISPLAY INFO
    // =====================================================

    /**
     * Display node information
     */
    @Override
    public void displayNodeInfo() {

        System.out.println(
                "\n========== LEAF NODE INFO =========="
        );

        System.out.println(
                "Leaf Node            : true"
        );

        System.out.println(
                "Key Count            : "
                        + keyCount
        );

        System.out.print(
                "Keys                 : "
        );

        for (int i = 0; i < keyCount; i++) {

            System.out.print(
                    keys[i] + " "
            );
        }

        System.out.println();

        System.out.print(
                "Values               : "
        );

        for (int i = 0; i < keyCount; i++) {

            System.out.print(
                    values[i] + " "
            );
        }

        System.out.println();

        System.out.println(
                "Next Leaf Exists     : "
                        + (nextLeaf != null)
        );

        System.out.println(
                "Previous Leaf Exists : "
                        + (previousLeaf != null)
        );

        System.out.println(
                "===================================="
        );
    }

    // =====================================================
    // GETTERS & SETTERS
    // =====================================================

    public BPlusLeafNode getNextLeaf() {

        return nextLeaf;
    }

    public void setNextLeaf(
            BPlusLeafNode nextLeaf) {

        /*
         * Prevent self-loop
         */
        if (nextLeaf == this) {

            return;
        }

        this.nextLeaf = nextLeaf;
    }

    public BPlusLeafNode getPreviousLeaf() {

        return previousLeaf;
    }

    public void setPreviousLeaf(
            BPlusLeafNode previousLeaf) {

        /*
         * Prevent self-loop
         */
        if (previousLeaf == this) {

            return;
        }

        this.previousLeaf = previousLeaf;
    }

    public String[] getValues() {

        return values;
    }

    // ==========================================
    // DEBUG LEAF LINKS
    // ==========================================

    public static void debugLeafLinks(
            BPlusLeafNode start) {

        System.out.println(
                "\n======= LEAF LINK DEBUG ======="
        );

        BPlusLeafNode current = start;

        java.util.HashSet<BPlusLeafNode> visited =
                new java.util.HashSet<>();

        while (current != null) {

            // Detect cycle
            if (visited.contains(current)) {

                System.out.println(
                        "CYCLE DETECTED!"
                );

                System.out.println(
                        "Node Hash: "
                                + current.hashCode()
                );

                break;
            }

            visited.add(current);

            System.out.println(
                    "Current Node : "
                            + current.hashCode()
            );

            System.out.println(
                    "Next Node    : "
                            + (current.nextLeaf == null
                            ? "null"
                            : current.nextLeaf.hashCode())
            );

            System.out.println(
                    "Prev Node    : "
                            + (current.previousLeaf == null
                            ? "null"
                            : current.previousLeaf.hashCode())
            );

            System.out.println(
                    "--------------------------------"
            );

            current = current.nextLeaf;
        }

        System.out.println(
                "================================="
        );
    }
    
}