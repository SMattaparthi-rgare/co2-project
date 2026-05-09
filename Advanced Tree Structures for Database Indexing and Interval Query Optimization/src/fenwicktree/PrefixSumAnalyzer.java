package fenwicktree;

import java.util.Random;
import segmenttree.SegmentTree;

/**
 * PrefixSumAnalyzer.java
 *
 * Performs empirical complexity analysis
 * between:
 * - Prefix Sum Array
 * - Fenwick Tree
 * - Segment Tree
 *
 * Features:
 * - Prefix sum preprocessing
 * - Range sum benchmarking
 * - Update benchmarking
 * - Comparative analysis
 * - Complexity reporting
 *
 * Author: Suresh
 */

public class PrefixSumAnalyzer {

    // Original input array
    private int[] inputArray;

    // Prefix sum array
    private int[] prefixSumArray;

    // Fenwick Tree
    private FenwickTree fenwickTree;

    // Segment Tree
    private SegmentTree segmentTree;

    // Array size
    private int size;

    /**
     * Constructor
     *
     * @param inputArray Input data array
     */
    public PrefixSumAnalyzer(
            int[] inputArray) {

        this.inputArray = inputArray;

        this.size = inputArray.length;

        buildPrefixSumArray();

        fenwickTree =
                new FenwickTree(inputArray);

        segmentTree =
                new SegmentTree(inputArray);
    }

    /**
     * Build prefix sum array
     */
    private void buildPrefixSumArray() {

        prefixSumArray =
                new int[size];

        prefixSumArray[0] =
                inputArray[0];

        for (int i = 1; i < size; i++) {

            prefixSumArray[i] =
                    prefixSumArray[i - 1]
                            + inputArray[i];
        }
    }

    /**
     * Prefix sum range query
     *
     * @param left Left boundary
     * @param right Right boundary
     * @return Range sum
     */
    public int prefixSumQuery(
            int left,
            int right) {

        validateRange(left, right);

        if (left == 0) {

            return prefixSumArray[right];
        }

        return prefixSumArray[right]
                - prefixSumArray[left - 1];
    }

    /**
     * Update prefix sum array
     *
     * @param index Index to update
     * @param newValue New value
     */
    public void updatePrefixSum(
            int index,
            int newValue) {

        validateIndex(index);

        int difference =
                newValue - inputArray[index];

        inputArray[index] = newValue;

        for (int i = index;
             i < size;
             i++) {

            prefixSumArray[i] += difference;
        }
    }

    /**
     * Benchmark prefix sum query
     *
     * @param left Left index
     * @param right Right index
     * @param iterations Iterations
     */
    public void benchmarkPrefixSumQuery(
            int left,
            int right,
            int iterations) {

        long startTime =
                System.nanoTime();

        for (int i = 0;
             i < iterations;
             i++) {

            prefixSumQuery(left, right);
        }

        long endTime =
                System.nanoTime();

        long totalTime =
                endTime - startTime;

        System.out.println(
                "\n===== PREFIX SUM ARRAY ====="
        );

        System.out.println(
                "Query Time(ns): "
                        + totalTime
        );

        System.out.println(
                "Query Time(ms): "
                        + (totalTime / 1_000_000.0)
        );

        System.out.println(
                "Complexity    : O(1)"
        );

        System.out.println(
                "=============================="
        );
    }

    /**
     * Benchmark Fenwick Tree query
     *
     * @param left Left index
     * @param right Right index
     * @param iterations Iterations
     */
    public void benchmarkFenwickQuery(
            int left,
            int right,
            int iterations) {

        long startTime =
                System.nanoTime();

        for (int i = 0;
             i < iterations;
             i++) {

            fenwickTree.rangeSumQuery(
                    left,
                    right
            );
        }

        long endTime =
                System.nanoTime();

        long totalTime =
                endTime - startTime;

        System.out.println(
                "\n======= FENWICK TREE ======="
        );

        System.out.println(
                "Query Time(ns): "
                        + totalTime
        );

        System.out.println(
                "Query Time(ms): "
                        + (totalTime / 1_000_000.0)
        );

        System.out.println(
                "Complexity    : O(log n)"
        );

        System.out.println(
                "============================"
        );
    }

    /**
     * Benchmark Segment Tree query
     *
     * @param left Left index
     * @param right Right index
     * @param iterations Iterations
     */
    public void benchmarkSegmentTreeQuery(
            int left,
            int right,
            int iterations) {

        long startTime =
                System.nanoTime();

        for (int i = 0;
             i < iterations;
             i++) {

            segmentTree.rangeSumQuery(
                    left,
                    right
            );
        }

        long endTime =
                System.nanoTime();

        long totalTime =
                endTime - startTime;

        System.out.println(
                "\n======= SEGMENT TREE ======="
        );

        System.out.println(
                "Query Time(ns): "
                        + totalTime
        );

        System.out.println(
                "Query Time(ms): "
                        + (totalTime / 1_000_000.0)
        );

        System.out.println(
                "Complexity    : O(log n)"
        );

        System.out.println(
                "============================"
        );
    }

    /**
     * Benchmark update operations
     *
     * @param iterations Iterations
     */
    public void benchmarkUpdates(
            int iterations) {

        Random random =
                new Random();

        System.out.println(
                "\n=================================="
        );

        System.out.println(
                "        UPDATE BENCHMARK"
        );

        System.out.println(
                "=================================="
        );

        // Prefix Sum Update Benchmark
        long prefixStart =
                System.nanoTime();

        for (int i = 0;
             i < iterations;
             i++) {

            int index =
                    random.nextInt(size);

            int value =
                    random.nextInt(1000);

            updatePrefixSum(index, value);
        }

        long prefixEnd =
                System.nanoTime();

        // Fenwick Tree Update Benchmark
        long fenwickStart =
                System.nanoTime();

        for (int i = 0;
             i < iterations;
             i++) {

            int index =
                    random.nextInt(size);

            int delta =
                    random.nextInt(100);

            fenwickTree.update(
                    index,
                    delta
            );
        }

        long fenwickEnd =
                System.nanoTime();

        // Segment Tree Update Benchmark
        long segmentStart =
                System.nanoTime();

        for (int i = 0;
             i < iterations;
             i++) {

            int index =
                    random.nextInt(size);

            int value =
                    random.nextInt(1000);

            segmentTree.update(
                    index,
                    value
            );
        }

        long segmentEnd =
                System.nanoTime();

        // Print Results
        System.out.println(
                "\nPrefix Sum Update Time(ns): "
                        + (prefixEnd - prefixStart)
        );

        System.out.println(
                "Complexity              : O(n)"
        );

        System.out.println(
                "\nFenwick Update Time(ns) : "
                        + (fenwickEnd - fenwickStart)
        );

        System.out.println(
                "Complexity              : O(log n)"
        );

        System.out.println(
                "\nSegment Update Time(ns) : "
                        + (segmentEnd - segmentStart)
        );

        System.out.println(
                "Complexity              : O(log n)"
        );

        System.out.println(
                "=================================="
        );
    }

    /**
     * Print comparison table
     */
    public void displayComparisonTable() {

        System.out.println(
                "\n=================================================="
        );

        System.out.println(
                "           COMPLEXITY COMPARISON"
        );

        System.out.println(
                "=================================================="
        );

        System.out.println(
                "Structure        Query      Update     Space"
        );

        System.out.println(
                "--------------------------------------------------"
        );

        System.out.println(
                "Prefix Sum       O(1)       O(n)       O(n)"
        );

        System.out.println(
                "Fenwick Tree     O(log n)   O(log n)   O(n)"
        );

        System.out.println(
                "Segment Tree     O(log n)   O(log n)   O(4n)"
        );

        System.out.println(
                "=================================================="
        );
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
     * Validate range
     *
     * @param left Left boundary
     * @param right Right boundary
     */
    private void validateRange(
            int left,
            int right) {

        if (left < 0
                || right >= size
                || left > right) {

            throw new IllegalArgumentException(
                    "Invalid query range."
            );
        }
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

        Random random =
                new Random();

        int[] array =
                new int[size];

        for (int i = 0; i < size; i++) {

            array[i] =
                    random.nextInt(bound);
        }

        return array;
    }

    /**
     * Run complete analysis
     */
    public void runCompleteAnalysis() {

        System.out.println(
                "\n================================================"
        );

        System.out.println(
                "      PREFIX SUM ANALYSIS DEMONSTRATION"
        );

        System.out.println(
                "================================================"
        );

        displayComparisonTable();

        benchmarkPrefixSumQuery(
                2,
                7,
                100000
        );

        benchmarkFenwickQuery(
                2,
                7,
                100000
        );

        benchmarkSegmentTreeQuery(
                2,
                7,
                100000
        );

        benchmarkUpdates(10000);

        System.out.println(
                "================================================"
        );
    }
}