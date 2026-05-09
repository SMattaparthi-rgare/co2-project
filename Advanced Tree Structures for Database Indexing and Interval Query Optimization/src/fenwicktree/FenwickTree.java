package fenwicktree;

/**
 * FenwickTree.java
 *
 * Fenwick Tree (Binary Indexed Tree)
 * implementation for efficient:
 * - Prefix Sum Queries
 * - Range Sum Queries
 * - Point Updates
 *
 * Time Complexity:
 * - Build            : O(n log n)
 * - Prefix Sum Query : O(log n)
 * - Range Query      : O(log n)
 * - Update           : O(log n)
 *
 * Space Complexity:
 * - O(n)
 *
 * Author: Suresh
 */

public class FenwickTree {

    // Original input array
    private int[] inputArray;

    // Fenwick Tree array (1-indexed)
    private int[] fenwickTree;

    // Size of input array
    private int size;

    /**
     * Constructor
     *
     * @param inputArray Input array
     */
    public FenwickTree(int[] inputArray) {

        this.size = inputArray.length;

        this.inputArray =
                new int[size];

        // Fenwick Tree is 1-indexed
        this.fenwickTree =
                new int[size + 1];

        // Copy input array
        for (int i = 0; i < size; i++) {

            this.inputArray[i] =
                    inputArray[i];
        }

        buildTree();
    }

    /**
     * Build Fenwick Tree
     */
    private void buildTree() {

        for (int i = 0; i < size; i++) {

            update(i, inputArray[i]);
        }
    }

    /**
     * Update element at index
     *
     * @param index Array index
     * @param delta Increment value
     */
    public void update(
            int index,
            int delta) {

        validateIndex(index);

        // Update original array
        inputArray[index] += delta;

        // Fenwick Tree uses 1-based indexing
        index = index + 1;

        while (index <= size) {

            fenwickTree[index] += delta;

            // Move to next responsible node
            index += index & (-index);
        }
    }

    /**
     * Set new value at index
     *
     * @param index Array index
     * @param newValue New value
     */
    public void set(
            int index,
            int newValue) {

        validateIndex(index);

        int delta =
                newValue - inputArray[index];

        update(index, delta);
    }

    /**
     * Compute prefix sum
     *
     * @param index Ending index
     * @return Prefix sum
     */
  public int prefixSum(int index) {

    if (index < 0 || index >= size) {
        throw new IllegalArgumentException("Invalid index.");
    }

    index = index + 1;

    int sum = 0;

    while (index > 0) {
        sum += fenwickTree[index];
        index -= index & (-index);
    }

    return sum;
}

    /**
     * Range sum query
     *
     * @param left Left boundary
     * @param right Right boundary
     * @return Range sum
     */
    public int rangeSumQuery(
            int left,
            int right) {

        validateRange(left, right);

        if (left == 0) {

            return prefixSum(right);
        }

        return prefixSum(right)
                - prefixSum(left - 1);
    }

    /**
     * Get element value
     *
     * @param index Array index
     * @return Element value
     */
    public int get(int index) {

        validateIndex(index);

        return inputArray[index];
    }

    /**
     * Validate index
     *
     * @param index Array index
     */
    private void validateIndex(int index) {

        if (index < 0 || index >= size) {

            throw new IllegalArgumentException(
                    "Invalid index."
            );
        }
    }

    /**
     * Validate query range
     *
     * @param left Left index
     * @param right Right index
     */
    private void validateRange(
            int left,
            int right) {

        if (left < 0
                || right >= size
                || left > right) {

            throw new IllegalArgumentException(
                    "Invalid range."
            );
        }
    }

    /**
     * Print original input array
     */
    public void printInputArray() {

        System.out.println(
                "\n======= INPUT ARRAY ======="
        );

        for (int i = 0; i < size; i++) {

            System.out.print(
                    inputArray[i] + " "
            );
        }

        System.out.println();

        System.out.println(
                "==========================="
        );
    }

    /**
     * Print Fenwick Tree array
     */
    public void printFenwickTree() {

        System.out.println(
                "\n======= FENWICK TREE ======="
        );

        for (int i = 1;
             i <= size;
             i++) {

            System.out.println(
                    "Index "
                            + i
                            + " -> "
                            + fenwickTree[i]
            );
        }

        System.out.println(
                "============================"
        );
    }

    /**
     * Display complete information
     */
    public void displayTreeInfo() {

        System.out.println(
                "\n======= FENWICK TREE INFO ======="
        );

        System.out.println(
                "Array Size : "
                        + size
        );

        printInputArray();

        printFenwickTree();

        System.out.println(
                "================================="
        );
    }

    /**
     * Display complexity analysis
     */
    public void displayComplexities() {

        System.out.println(
                "\n======= COMPLEXITY ANALYSIS ======="
        );

        System.out.println(
                "Build Tree         : O(n log n)"
        );

        System.out.println(
                "Prefix Sum Query   : O(log n)"
        );

        System.out.println(
                "Range Sum Query    : O(log n)"
        );

        System.out.println(
                "Point Update       : O(log n)"
        );

        System.out.println(
                "Space Complexity   : O(n)"
        );

        System.out.println(
                "==================================="
        );
    }

    /**
     * Demonstration method
     */
    public void runDemo() {

        System.out.println(
                "\n==================================="
        );

        System.out.println(
                "       FENWICK TREE DEMO"
        );

        System.out.println(
                "==================================="
        );

        displayTreeInfo();

        System.out.println(
                "\nPrefix Sum(5) : "
                        + prefixSum(5)
        );

        System.out.println(
                "Range Sum(2, 6): "
                        + rangeSumQuery(2, 6)
        );

        System.out.println(
                "\nUpdating index 3 with +10"
        );

        update(3, 10);

        displayTreeInfo();

        displayComplexities();

        System.out.println(
                "==================================="
        );
    }

    /**
     * Get Fenwick Tree array
     *
     * @return Fenwick Tree
     */
    public int[] getFenwickTree() {

        return fenwickTree;
    }

    /**
     * Get input array
     *
     * @return Input array
     */
    public int[] getInputArray() {

        return inputArray;
    }

    /**
     * Get array size
     *
     * @return Size
     */
    public int getSize() {

        return size;
    }
}