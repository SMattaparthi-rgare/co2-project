package bplustree;

/**
 * BPlusInternalNode.java
 *
 * Correct implementation of B+ Tree internal node.
 *
 * FIXES:
 * - Proper internal-node splitting
 * - No leaf-node logic inside internal nodes
 * - Correct child shifting
 * - Correct promoted key handling
 * - Prevents cyclic references
 * - Stable parent-child relationships
 *
 * Author: Suresh
 */

public class BPlusInternalNode extends BPlusNode {

    // Child pointers
    private BPlusNode[] children;

    /**
     * Constructor
     *
     * @param maxKeys Maximum keys allowed
     */
    public BPlusInternalNode(int maxKeys) {

        super(maxKeys, false);

        // Internal node has one extra child
        children = new BPlusNode[maxKeys + 2];
    }

    /**
     * Insert separator key and child pointer
     *
     * @param key Separator key
     * @param rightChild Right-side child
     */
   public void insert(int key, BPlusNode rightChild) {

    int insertIndex = 0;

    /*
     * Find insertion position
     */
    while (insertIndex < keyCount
            && keys[insertIndex] < key) {

        insertIndex++;
    }

    /*
     * Shift keys right
     */
    for (int i = keyCount;
         i > insertIndex;
         i--) {

        keys[i] = keys[i - 1];
    }

    /*
     * Shift children right
     */
    for (int i = keyCount + 1;
         i > insertIndex + 1;
         i--) {

        children[i] = children[i - 1];
    }

    /*
     * Insert new key
     */
    keys[insertIndex] = key;

    /*
     * Insert right child
     */
    children[insertIndex + 1] = rightChild;

    if (rightChild != null) {

        rightChild.setParent(this);
    }

    keyCount++;
}

    /**
     * Route search operation
     *
     * @param key Search key
     * @return true if found
     */
    @Override
    public boolean search(int key) {

        int childIndex = findChildIndex(key);

        if (children[childIndex] == null) {

            return false;
        }

        return children[childIndex].search(key);
    }

    /**
     * Find child index for traversal
     *
     * @param key Search key
     * @return Child index
     */
    public int findChildIndex(int key) {

        int index = 0;

        while (index < keyCount
                && key >= keys[index]) {

            index++;
        }

        return index;
    }

    /**
     * Get child node
     *
     * @param index Child index
     * @return Child node
     */
    public BPlusNode getChild(int index) {

        if (index < 0
                || index >= children.length) {

            return null;
        }

        return children[index];
    }

    /**
     * Set child node
     *
     * @param index Child index
     * @param child Child node
     */
    public void setChild(int index,
                         BPlusNode child) {

        if (index < 0
                || index >= children.length) {

            return;
        }

        children[index] = child;

        if (child != null) {

            child.setParent(this);
        }
    }

    /**
     * Get middle key before split
     *
     * @return Middle key
     */
    public int getMiddleKey() {

        return keys[keyCount / 2];
    }

    /**
     * Split internal node
     *
     * IMPORTANT:
     * Internal nodes DO NOT use:
     * - values[]
     * - nextLeaf
     * - previousLeaf
     *
     * Those belong ONLY to leaf nodes.
     *
     * @return New internal node
     */
  @Override
public BPlusNode split() {

    int originalKeyCount = keyCount;

    int midIndex = originalKeyCount / 2;

    BPlusInternalNode newInternal =
            new BPlusInternalNode(maxKeys);

    /*
     * Move keys AFTER middle key
     */
    int newKeyIndex = 0;

    for (int i = midIndex + 1;
         i < originalKeyCount;
         i++) {

        newInternal.keys[newKeyIndex] =
                this.keys[i];

        newInternal.keyCount++;

        this.keys[i] = 0;

        newKeyIndex++;
    }

    /*
     * Move children AFTER middle key
     */
    int newChildIndex = 0;

    for (int i = midIndex + 1;
         i <= originalKeyCount;
         i++) {

        newInternal.children[newChildIndex] =
                this.children[i];

        if (this.children[i] != null) {

            this.children[i]
                    .setParent(newInternal);
        }

        this.children[i] = null;

        newChildIndex++;
    }

    /*
     * Remove promoted key
     */
    this.keys[midIndex] = 0;

    /*
     * Reduce old node size
     */
    this.keyCount = midIndex;

    return newInternal;
}
    /**
     * Delete key from internal node
     *
     * @param key Key to remove
     * @return true if removed
     */
    public boolean deleteKey(int key) {

        int index = findKeyIndex(key);

        if (index == -1) {

            return false;
        }

        // Shift keys left
        for (int i = index;
             i < keyCount - 1;
             i++) {

            keys[i] = keys[i + 1];
        }

        // Shift children left
        for (int i = index + 1;
             i < keyCount;
             i++) {

            children[i] = children[i + 1];
        }

        keys[keyCount - 1] = 0;

        children[keyCount] = null;

        keyCount--;

        return true;
    }

    /**
     * Print internal node keys
     */
    public void printInternalNode() {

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
     * Print child information
     */
    public void printChildrenInfo() {

        System.out.println(
                "\n====== CHILD POINTERS ======"
        );

        for (int i = 0;
             i <= keyCount;
             i++) {

            System.out.print(
                    "Child " + i + " : "
            );

            if (children[i] == null) {

                System.out.println("NULL");

            } else if (children[i].isLeaf()) {

                System.out.println("Leaf Node");

            } else {

                System.out.println("Internal Node");
            }
        }

        System.out.println(
                "============================"
        );
    }

    /**
     * Display detailed node info
     */
    @Override
    public void displayNodeInfo() {

        System.out.println(
                "\n======= INTERNAL NODE INFO ======="
        );

        System.out.println(
                "Leaf Node          : false"
        );

        System.out.println(
                "Key Count          : "
                        + keyCount
        );

        System.out.println(
                "Maximum Keys       : "
                        + maxKeys
        );

        System.out.print(
                "Keys               : "
        );

        for (int i = 0; i < keyCount; i++) {

            System.out.print(keys[i] + " ");
        }

        System.out.println();

        System.out.println(
                "Children Count     : "
                        + (keyCount + 1)
        );

        System.out.println(
                "==================================="
        );
    }

    /**
     * Get child array
     *
     * @return Children
     */
    public BPlusNode[] getChildren() {

        return children;
    }
}
