package fenwicktree;

import java.util.Random;


/**
 * FenwickOperations.java
 *
 * Utility operations for Fenwick Tree.
 *
 * Features:
 * - Prefix Sum Queries
 * - Range Sum Queries
 * - Point Updates
 * - Performance Benchmarking
 * - Visualization Support
 * - Complexity Demonstration
 *
 * Author: Suresh
 */

public class FenwickOperations {

    // Fenwick Tree object
    private FenwickTree fenwickTree;
        Random random = new Random();
    /**
     * Constructor
     *
     * @param inputArray Input array
     */
    public FenwickOperations(
            int[] inputArray) {

        fenwickTree =
                new FenwickTree(inputArray);
    }

    /**
     * Perform prefix sum query
     *
     * @param index Ending index
     */
    public void performPrefixSumQuery(
            int index) {

        System.out.println(
                "\n======= PREFIX SUM QUERY ======="
        );

        int result =
                fenwickTree.prefixSum(index);

        System.out.println(
                "Prefix Sum [0..."
                        + index
                        + "] = "
                        + result
        );

        System.out.println(
                "================================"
        );
    }

    /**
     * Perform range sum query
     *
     * @param left Left boundary
     * @param right Right boundary
     */
    public void performRangeSumQuery(
            int left,
            int right) {

        System.out.println(
                "\n======= RANGE SUM QUERY ======="
        );

        int result =
                fenwickTree.rangeSumQuery(
                        left,
                        right
                );

        System.out.println(
                "Range Sum ["
                        + left
                        + "..."
                        + right
                        + "] = "
                        + result
        );

        System.out.println(
                "================================"
        );
    }

    /**
     * Update value at index
     *
     * @param index Index
     * @param delta Increment value
     */
    public void updateValue(
            int index,
            int delta) {

        System.out.println(
                "\n======= POINT UPDATE ======="
        );

        System.out.println(
                "Updating Index : "
                        + index
        );

        System.out.println(
                "Increment Value: "
                        + delta
        );

        fenwickTree.update(
                index,
                delta
        );

        System.out.println(
                "Update Completed Successfully."
        );

        System.out.println(
                "=============================="
        );
    }

    /**
     * Set exact value at index
     *
     * @param index Array index
     * @param newValue New value
     */
    public void setValue(
            int index,
            int newValue) {

        System.out.println(
                "\n======= SET OPERATION ======="
        );

        System.out.println(
                "Setting Index : "
                        + index
        );

        System.out.println(
                "New Value     : "
                        + newValue
        );

        fenwickTree.set(
                index,
                newValue
        );

        System.out.println(
                "Set Operation Completed."
        );

        System.out.println(
                "============================="
        );
    }

    /**
     * Display complete tree information
     */
    public void displayTreeInfo() {

        fenwickTree.displayTreeInfo();
    }

    /**
     * Display complexity analysis
     */
    public void displayComplexities() {

        fenwickTree.displayComplexities();
    }

    /**
     * Benchmark prefix sum queries
     *
     * @param index Query index
     * @param iterations Iterations
     */
   public void benchmarkPrefixSum(int index, int iterations) {

    int n = fenwickTree.getSize();

    // ALWAYS safe 0-based index
    int safeIndex = random.nextInt(n);

    long startTime = System.nanoTime();

    for (int i = 0; i < iterations; i++) {
        fenwickTree.prefixSum(safeIndex);
    }

    long endTime = System.nanoTime();

    long totalTime = endTime - startTime;

    System.out.println("\n===== PREFIX SUM BENCHMARK =====");
    System.out.println("Index           : " + safeIndex);
    System.out.println("Iterations      : " + iterations);
    System.out.println("Execution(ms)   : " + (totalTime / 1_000_000.0));
    System.out.println("================================");
}
    /**
     * Benchmark range sum queries
     *
     * @param left Left index
     * @param right Right index
     * @param iterations Iterations
     */
   public void benchmarkRangeQuery(int left, int right, int iterations) {

    Random random = new Random();
    int n = fenwickTree.getSize();

    long startTime = System.nanoTime();

    for (int i = 0; i < iterations; i++) {

        int l = random.nextInt(n);
        int r = random.nextInt(n);

        int safeLeft = Math.min(l, r);
        int safeRight = Math.max(l, r);

        fenwickTree.rangeSumQuery(safeLeft, safeRight);
    }

    long endTime = System.nanoTime();

    long totalTime = endTime - startTime;

    System.out.println("\n===== RANGE QUERY BENCHMARK =====");
    System.out.println("Iterations      : " + iterations);
    System.out.println("Execution(ms)   : " + (totalTime / 1_000_000.0));
    System.out.println("=================================");
}
    /**
     * Benchmark update operations
     *
     * @param iterations Number of updates
     */
    public void benchmarkUpdates(
            int iterations) {

        Random random =
                new Random();

        int size =
                fenwickTree.getSize();

        long startTime =
                System.nanoTime();

        for (int i = 0;
             i < iterations;
             i++) {

            int randomIndex =
                    random.nextInt(size);

            int randomDelta =
                    random.nextInt(100);

            fenwickTree.update(
                    randomIndex,
                    randomDelta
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
                "Iterations      : "
                        + iterations
        );

        System.out.println(
                "Execution(ns)   : "
                        + totalTime
        );

        System.out.println(
                "Execution(ms)   : "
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
     * Run complete demonstration
     */
    public void runDemo() {

        System.out.println(
                "\n====================================="
        );

        System.out.println(
                "       FENWICK TREE DEMONSTRATION"
        );

        System.out.println(
                "====================================="
        );

        // Display initial tree
        displayTreeInfo();

        // Prefix sum query
        performPrefixSumQuery(5);

        // Range query
        performRangeSumQuery(2, 6);

        // Point update
        updateValue(3, 15);

        // Set operation
        setValue(4, 100);

        // Display updated tree
        displayTreeInfo();

        // Benchmarks
        benchmarkPrefixSum(
                5,
                10000
        );

        benchmarkRangeQuery(
                2,
                7,
                10000
        );

        benchmarkUpdates(5000);

        // Complexity analysis
        displayComplexities();

        System.out.println(
                "====================================="
        );
    }

    /**
     * Get FenwickTree object
     *
     * @return FenwickTree
     */
    public FenwickTree getFenwickTree() {

        return fenwickTree;
    }
}