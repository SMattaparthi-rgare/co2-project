package segmenttree;

import java.util.Random;

/**
 * SegmentTreeOperations.java
 *
 * Utility operations for Segment Tree.
 *
 * Features:
 * - Build Segment Tree
 * - Range Sum Queries
 * - Range Minimum Queries
 * - Point Updates
 * - Benchmarking
 * - Performance Analysis
 * - Demonstration Utilities
 *
 * Author: Suresh
 */

public class SegmentTreeOperations {

    // Segment Tree object
    private SegmentTree segmentTree;

    /**
     * Constructor
     *
     * @param inputArray Input array
     */
    public SegmentTreeOperations(int[] inputArray) {

        segmentTree = new SegmentTree(inputArray);
    }

    /**
     * Perform range sum query
     *
     * @param start Start index
     * @param end End index
     */
    public void performRangeSumQuery(
            int start,
            int end) {

        System.out.println(
                "\n======= RANGE SUM QUERY ======="
        );

        int result =
                segmentTree.rangeSumQuery(
                        start,
                        end
                );

        System.out.println(
                "Query Range : ["
                        + start
                        + ", "
                        + end
                        + "]"
        );

        System.out.println(
                "Range Sum   : "
                        + result
        );

        System.out.println(
                "================================"
        );
    }

    /**
     * Perform range minimum query
     *
     * @param start Start index
     * @param end End index
     */
    public void performRangeMinimumQuery(
            int start,
            int end) {

        System.out.println(
                "\n===== RANGE MINIMUM QUERY ====="
        );

        int result =
                segmentTree.rangeMinimumQuery(
                        start,
                        end
                );

        System.out.println(
                "Query Range : ["
                        + start
                        + ", "
                        + end
                        + "]"
        );

        System.out.println(
                "Minimum Value: "
                        + result
        );

        System.out.println(
                "================================"
        );
    }

    /**
     * Update array element
     *
     * @param index Index to update
     * @param newValue New value
     */
    public void updateValue(
            int index,
            int newValue) {

        System.out.println(
                "\n======= POINT UPDATE ======="
        );

        System.out.println(
                "Updating Index : "
                        + index
        );

        System.out.println(
                "New Value      : "
                        + newValue
        );

        segmentTree.update(index, newValue);

        System.out.println(
                "Update Completed Successfully."
        );

        System.out.println(
                "=============================="
        );
    }

    /**
     * Display tree information
     */
    public void displayTreeInfo() {

        segmentTree.displayTreeInfo();
    }

    /**
     * Display original array
     */
    public void displayInputArray() {

        segmentTree.printInputArray();
    }

    /**
     * Display segment tree
     */
    public void displaySegmentTree() {

        segmentTree.printSegmentTree();
    }

    /**
     * Benchmark range sum query
     *
     * @param start Start index
     * @param end End index
     * @param iterations Iterations
     */
    public void benchmarkRangeSumQuery(
            int start,
            int end,
            int iterations) {

        long startTime =
                System.nanoTime();

        for (int i = 0;
             i < iterations;
             i++) {

            segmentTree.rangeSumQuery(
                    start,
                    end
            );
        }

        long endTime =
                System.nanoTime();

        long totalTime =
                endTime - startTime;

        System.out.println(
                "\n===== RANGE SUM BENCHMARK ====="
        );

        System.out.println(
                "Query Range    : ["
                        + start
                        + ", "
                        + end
                        + "]"
        );

        System.out.println(
                "Iterations     : "
                        + iterations
        );

        System.out.println(
                "Execution(ns)  : "
                        + totalTime
        );

        System.out.println(
                "Execution(ms)  : "
                        + (totalTime / 1_000_000.0)
        );

        System.out.println(
                "================================"
        );
    }

    /**
     * Benchmark minimum query
     *
     * @param start Start index
     * @param end End index
     * @param iterations Iterations
     */
    public void benchmarkMinimumQuery(
            int start,
            int end,
            int iterations) {

        long startTime =
                System.nanoTime();

        for (int i = 0;
             i < iterations;
             i++) {

            segmentTree.rangeMinimumQuery(
                    start,
                    end
            );
        }

        long endTime =
                System.nanoTime();

        long totalTime =
                endTime - startTime;

        System.out.println(
                "\n=== RANGE MINIMUM BENCHMARK ==="
        );

        System.out.println(
                "Query Range    : ["
                        + start
                        + ", "
                        + end
                        + "]"
        );

        System.out.println(
                "Iterations     : "
                        + iterations
        );

        System.out.println(
                "Execution(ns)  : "
                        + totalTime
        );

        System.out.println(
                "Execution(ms)  : "
                        + (totalTime / 1_000_000.0)
        );

        System.out.println(
                "================================"
        );
    }

    /**
     * Benchmark update operation
     *
     * @param iterations Iterations
     */
    public void benchmarkUpdates(
            int iterations) {

        Random random = new Random();

        int size =
                segmentTree.getSize();

        long startTime =
                System.nanoTime();

        for (int i = 0;
             i < iterations;
             i++) {

            int randomIndex =
                    random.nextInt(size);

            int randomValue =
                    random.nextInt(1000);

            segmentTree.update(
                    randomIndex,
                    randomValue
            );
        }

        long endTime =
                System.nanoTime();

        long totalTime =
                endTime - startTime;

        System.out.println(
                "\n======= UPDATE BENCHMARK ======="
        );

        System.out.println(
                "Iterations     : "
                        + iterations
        );

        System.out.println(
                "Execution(ns)  : "
                        + totalTime
        );

        System.out.println(
                "Execution(ms)  : "
                        + (totalTime / 1_000_000.0)
        );

        System.out.println(
                "================================="
        );
    }

    /**
     * Generate random array
     *
     * @param size Array size
     * @param bound Maximum value
     * @return Random array
     */
    public static int[] generateRandomArray(
            int size,
            int bound) {

        Random random = new Random();

        int[] array = new int[size];

        for (int i = 0; i < size; i++) {

            array[i] =
                    random.nextInt(bound);
        }

        return array;
    }

    /**
     * Demonstration method
     */
    public void runDemo() {

        System.out.println(
                "\n===================================="
        );

        System.out.println(
                "      SEGMENT TREE DEMONSTRATION"
        );

        System.out.println(
                "===================================="
        );

        // Display arrays
        displayTreeInfo();

        // Range sum query
        performRangeSumQuery(1, 4);

        // Minimum query
        performRangeMinimumQuery(2, 6);

        // Update operation
        updateValue(3, 100);

        // Display updated tree
        displayTreeInfo();

        // Benchmark operations
        benchmarkRangeSumQuery(
                0,
                5,
                10000
        );

        benchmarkMinimumQuery(
                0,
                5,
                10000
        );

        benchmarkUpdates(5000);

        System.out.println(
                "===================================="
        );
    }

    /**
     * Get SegmentTree object
     *
     * @return SegmentTree
     */
    public SegmentTree getSegmentTree() {

        return segmentTree;
    }
}