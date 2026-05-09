package segmenttree;

/**
 * SegmentTree.java
 *
 * Segment Tree implementation for:
 * - Range Sum Query
 * - Point Update
 * - Range Minimum Query
 * - Efficient Interval Processing
 *
 * Time Complexity:
 * - Build         : O(n)
 * - Range Query   : O(log n)
 * - Update        : O(log n)
 *
 * Author: Suresh
 */

public class SegmentTree {

    // Original input array
    private int[] inputArray;

    // Segment tree array
    private int[] segmentTree;

    // Size of input array
    private int size;

    /**
     * Constructor
     *
     * @param inputArray Input data array
     */
    public SegmentTree(int[] inputArray) {

        this.inputArray = inputArray;

        this.size = inputArray.length;

        // Maximum segment tree size
        int height = (int) Math.ceil(
                Math.log(size) / Math.log(2)
        );

        int maxSize =
                2 * (int) Math.pow(2, height) - 1;

        segmentTree = new int[maxSize];

        buildTree(0, 0, size - 1);
    }

    /**
     * Build segment tree recursively
     *
     * @param treeIndex Index in segment tree
     * @param start Start index of range
     * @param end End index of range
     * @return Sum of range
     */
    private int buildTree(
            int treeIndex,
            int start,
            int end) {

        // Leaf node
        if (start == end) {

            segmentTree[treeIndex] =
                    inputArray[start];

            return segmentTree[treeIndex];
        }

        int mid =
                start + (end - start) / 2;

        // Left child
        int leftSum =
                buildTree(
                        2 * treeIndex + 1,
                        start,
                        mid
                );

        // Right child
        int rightSum =
                buildTree(
                        2 * treeIndex + 2,
                        mid + 1,
                        end
                );

        // Parent stores sum
        segmentTree[treeIndex] =
                leftSum + rightSum;

        return segmentTree[treeIndex];
    }

    /**
     * Range sum query
     *
     * @param queryStart Start index
     * @param queryEnd End index
     * @return Sum of range
     */
    public int rangeSumQuery(
            int queryStart,
            int queryEnd) {

        validateRange(queryStart, queryEnd);

        return rangeSumQueryRecursive(
                0,
                0,
                size - 1,
                queryStart,
                queryEnd
        );
    }

    /**
     * Recursive range sum query
     *
     * @param treeIndex Current tree index
     * @param segmentStart Segment start
     * @param segmentEnd Segment end
     * @param queryStart Query start
     * @param queryEnd Query end
     * @return Sum
     */
    private int rangeSumQueryRecursive(
            int treeIndex,
            int segmentStart,
            int segmentEnd,
            int queryStart,
            int queryEnd) {

        // Complete overlap
        if (queryStart <= segmentStart
                && queryEnd >= segmentEnd) {

            return segmentTree[treeIndex];
        }

        // No overlap
        if (segmentEnd < queryStart
                || segmentStart > queryEnd) {

            return 0;
        }

        // Partial overlap
        int mid =
                segmentStart
                        + (segmentEnd - segmentStart) / 2;

        int leftSum =
                rangeSumQueryRecursive(
                        2 * treeIndex + 1,
                        segmentStart,
                        mid,
                        queryStart,
                        queryEnd
                );

        int rightSum =
                rangeSumQueryRecursive(
                        2 * treeIndex + 2,
                        mid + 1,
                        segmentEnd,
                        queryStart,
                        queryEnd
                );

        return leftSum + rightSum;
    }

    /**
     * Update element at index
     *
     * @param index Array index
     * @param newValue New value
     */
    public void update(
            int index,
            int newValue) {

        if (index < 0 || index >= size) {

            throw new IllegalArgumentException(
                    "Invalid index."
            );
        }

        int difference =
                newValue - inputArray[index];

        inputArray[index] = newValue;

        updateRecursive(
                0,
                0,
                size - 1,
                index,
                difference
        );
    }

    /**
     * Recursive update
     *
     * @param treeIndex Tree index
     * @param segmentStart Segment start
     * @param segmentEnd Segment end
     * @param updateIndex Index to update
     * @param difference Difference value
     */
    private void updateRecursive(
            int treeIndex,
            int segmentStart,
            int segmentEnd,
            int updateIndex,
            int difference) {

        // Outside range
        if (updateIndex < segmentStart
                || updateIndex > segmentEnd) {

            return;
        }

        // Update current node
        segmentTree[treeIndex] += difference;

        // If not leaf node
        if (segmentStart != segmentEnd) {

            int mid =
                    segmentStart
                            + (segmentEnd - segmentStart) / 2;

            updateRecursive(
                    2 * treeIndex + 1,
                    segmentStart,
                    mid,
                    updateIndex,
                    difference
            );

            updateRecursive(
                    2 * treeIndex + 2,
                    mid + 1,
                    segmentEnd,
                    updateIndex,
                    difference
            );
        }
    }

    /**
     * Range minimum query
     *
     * @param queryStart Start index
     * @param queryEnd End index
     * @return Minimum value
     */
    public int rangeMinimumQuery(
            int queryStart,
            int queryEnd) {

        validateRange(queryStart, queryEnd);

        return rangeMinimumRecursive(
                0,
                0,
                size - 1,
                queryStart,
                queryEnd
        );
    }

    /**
     * Recursive minimum query
     *
     * @param treeIndex Tree index
     * @param segmentStart Segment start
     * @param segmentEnd Segment end
     * @param queryStart Query start
     * @param queryEnd Query end
     * @return Minimum value
     */
    private int rangeMinimumRecursive(
            int treeIndex,
            int segmentStart,
            int segmentEnd,
            int queryStart,
            int queryEnd) {

        // Complete overlap
        if (queryStart <= segmentStart
                && queryEnd >= segmentEnd) {

            return segmentTree[treeIndex];
        }

        // No overlap
        if (segmentEnd < queryStart
                || segmentStart > queryEnd) {

            return Integer.MAX_VALUE;
        }

        int mid =
                segmentStart
                        + (segmentEnd - segmentStart) / 2;

        int leftMin =
                rangeMinimumRecursive(
                        2 * treeIndex + 1,
                        segmentStart,
                        mid,
                        queryStart,
                        queryEnd
                );

        int rightMin =
                rangeMinimumRecursive(
                        2 * treeIndex + 2,
                        mid + 1,
                        segmentEnd,
                        queryStart,
                        queryEnd
                );

        return Math.min(leftMin, rightMin);
    }

    /**
     * Validate query range
     *
     * @param start Start index
     * @param end End index
     */
    private void validateRange(
            int start,
            int end) {

        if (start < 0
                || end >= size
                || start > end) {

            throw new IllegalArgumentException(
                    "Invalid query range."
            );
        }
    }

    /**
     * Print segment tree array
     */
    public void printSegmentTree() {

        System.out.println(
                "\n======= SEGMENT TREE ARRAY ======="
        );

        for (int value : segmentTree) {

            System.out.print(value + " ");
        }

        System.out.println();

        System.out.println(
                "=================================="
        );
    }

    /**
     * Print original input array
     */
    public void printInputArray() {

        System.out.println(
                "\n======= INPUT ARRAY ======="
        );

        for (int value : inputArray) {

            System.out.print(value + " ");
        }

        System.out.println();

        System.out.println(
                "==========================="
        );
    }

    /**
     * Display complete information
     */
    public void displayTreeInfo() {

        System.out.println(
                "\n======= SEGMENT TREE INFO ======="
        );

        System.out.println(
                "Input Array Size : "
                        + size
        );

        System.out.println(
                "Segment Tree Size: "
                        + segmentTree.length
        );

        printInputArray();

        printSegmentTree();

        System.out.println(
                "================================="
        );
    }

    /**
     * Get segment tree array
     *
     * @return Segment tree array
     */
    public int[] getSegmentTree() {

        return segmentTree;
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
     * Get input size
     *
     * @return Array size
     */
    public int getSize() {

        return size;
    }
}