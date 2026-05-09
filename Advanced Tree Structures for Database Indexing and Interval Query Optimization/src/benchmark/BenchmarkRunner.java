package benchmark;

import bplustree.BPlusTreeOperations;
import btree.BTreeOperations;
import fenwicktree.FenwickOperations;
import fenwicktree.PrefixSumAnalyzer;
import java.util.Random;
import segmenttree.SegmentTreeOperations;
import segmenttree.SegmentTreeVisualizer;

/**
 * BenchmarkRunner.java
 *
 * Main benchmarking engine for:
 *
 * 1. Multi-Way Search Trees
 *    - B-Tree
 *    - B+ Tree
 *
 * 2. Range Query Structures
 *    - Segment Tree
 *    - Fenwick Tree
 *
 * Features:
 * - Automated benchmarking
 * - Empirical complexity analysis
 * - Execution time measurement
 * - Comparative evaluation
 * - Performance reporting
 * - Demonstration execution
 *
 * Author: Suresh
 */

public class BenchmarkRunner {

    // Default dataset size
    private static final int DATASET_SIZE = 500;

    // Random bound
    private static final int RANDOM_BOUND = 100000;

    /**
     * Run B-Tree benchmark
     */
    public void runBTreeBenchmark() {

        System.out.println(
                "\n================================================"
        );

        System.out.println(
                "              B-TREE BENCHMARK"
        );

        System.out.println(
                "================================================"
        );

        BTreeOperations operations =
                new BTreeOperations(3);

        long startTime =
                System.nanoTime();

        // Insert random values
        for (int i = 0;
             i < DATASET_SIZE;
             i++) {

            operations.insert(
                    generateRandomValue()
            );
        }

        long endTime =
                System.nanoTime();

        System.out.println(
                "\nInsertion Benchmark Completed."
        );

        System.out.println(
                "Execution Time(ns): "
                        + (endTime - startTime)
        );

        // Search Benchmark
        operations.benchmarkSearch(
                generateRandomValue(),
                100000
        );

        System.out.println(
                "================================================"
        );
    }

    /**
     * Run B+ Tree benchmark
     */
    public void runBPlusTreeBenchmark() {

        System.out.println(
                "\n================================================"
        );

        System.out.println(
                "             B+ TREE BENCHMARK"
        );

        System.out.println(
                "================================================"
        );

        BPlusTreeOperations operations =
                new BPlusTreeOperations(50);

        long startTime =
                System.nanoTime();

        // Insert random values
        for (int i = 0;
             i < DATASET_SIZE;
             i++) {

            int key =
                    generateRandomValue();

            operations.insert(
                    key,
                    "Value_" + key
            );
        }

        long endTime =
                System.nanoTime();

        System.out.println(
                "\nInsertion Benchmark Completed."
        );

        System.out.println(
                "Execution Time(ns): "
                        + (endTime - startTime)
        );

        // Search Benchmark
        operations.benchmarkSearch(
                generateRandomValue(),
                100000
        );

        // Range Query Benchmark
        operations.benchmarkRangeQuery(
                100,
                1000,
                //10000
              1
        );

        System.out.println(
                "================================================"
        );
    }

    /**
     * Run Segment Tree benchmark
     */
   public void runSegmentTreeBenchmark() {

    System.out.println("\n================================================");
    System.out.println("          SEGMENT TREE BENCHMARK");
    System.out.println("================================================");

    int[] array = generateRandomArray(DATASET_SIZE);

    SegmentTreeOperations operations =
            new SegmentTreeOperations(array);

    SegmentTreeVisualizer visualizer =
            new SegmentTreeVisualizer(
                    operations.getSegmentTree()
            );

    int n = array.length;

    int start = Math.min(100, n - 1);
    int end = Math.min(5000, n - 1);

    int left = Math.min(start, end);
    int right = Math.max(start, end);

    operations.benchmarkRangeSumQuery(
            left,
            right,
            100000
    );

    operations.benchmarkMinimumQuery(
            left,
            right,
            100000
    );

    operations.benchmarkUpdates(
            100000
    );

    visualizer.displayComplexityAnalysis();

    System.out.println("================================================");
}

    /**
     * Run Fenwick Tree benchmark
     */
    public void runFenwickBenchmark() {

        System.out.println(
                "\n================================================"
        );

        System.out.println(
                "          FENWICK TREE BENCHMARK"
        );

        System.out.println(
                "================================================"
        );

        int[] array =
                generateRandomArray(
                        DATASET_SIZE
                );

        FenwickOperations operations =
                new FenwickOperations(array);

        // Prefix sum benchmark
        operations.benchmarkPrefixSum(
                5000,
                100000
        );

        // Range query benchmark
        operations.benchmarkRangeQuery(
                100,
                5000,
                //100000
                1
        );

        // Update benchmark
        operations.benchmarkUpdates(
                100000
        );

        // Complexity display
        operations.displayComplexities();

        System.out.println(
                "================================================"
        );
    }

    /**
     * Run prefix sum comparative analysis
     */
    public void runPrefixSumAnalysis() {

        System.out.println(
                "\n================================================"
        );

        System.out.println(
                "         PREFIX SUM ANALYSIS"
        );

        System.out.println(
                "================================================"
        );

        int[] array =
                generateRandomArray(
                        DATASET_SIZE
                );

        PrefixSumAnalyzer analyzer =
                new PrefixSumAnalyzer(array);

        analyzer.runCompleteAnalysis();

        System.out.println(
                "================================================"
        );
    }

    /**
     * Run full complexity analysis
     */
    public void runComplexityAnalysis() {

        ComplexityAnalyzer analyzer =
                new ComplexityAnalyzer();

        analyzer.runCompleteAnalysis();
    }

    /**
     * Run all benchmarks
     */
    public void runAllBenchmarks() {

        System.out.println(
                "\n########################################################"
        );

        System.out.println(
                "     ADVANCED TREE STRUCTURE BENCHMARK SYSTEM"
        );

        System.out.println(
                "########################################################"
        );

        long overallStart =
                System.nanoTime();

        // Multi-Way Trees
        runBTreeBenchmark();

        runBPlusTreeBenchmark();

        // Range Query Structures
        runSegmentTreeBenchmark();

        runFenwickBenchmark();

        // Comparative Analysis
        runPrefixSumAnalysis();

        runComplexityAnalysis();

        long overallEnd =
                System.nanoTime();

        System.out.println(
                "\n########################################################"
        );

        System.out.println(
                "         ALL BENCHMARKS COMPLETED"
        );

        System.out.println(
                "########################################################"
        );

        System.out.println(
                "\nTotal Execution Time(ms): "
                        + ((overallEnd - overallStart)
                        / 1_000_000.0)
        );

        System.out.println(
                "########################################################"
        );
    }

    /**
     * Generate random integer
     *
     * @return Random value
     */
    private int generateRandomValue() {

        Random random =
                new Random();

        return random.nextInt(
                RANDOM_BOUND
        );
    }

    /**
     * Generate random array
     *
     * @param size Array size
     * @return Random array
     */
    private int[] generateRandomArray(
            int size) {

        Random random =
                new Random();

        int[] array =
                new int[size];

        for (int i = 0; i < size; i++) {

            array[i] =
                    random.nextInt(
                            RANDOM_BOUND
                    );
        }

        return array;
    }

    /**
     * Run demonstration mode
     */
    public void runDemonstrationMode() {

        System.out.println(
                "\n################################################"
        );

        System.out.println(
                "            DEMONSTRATION MODE"
        );

        System.out.println(
                "################################################"
        );

        // Small dataset demonstration
        int[] sampleArray = {
                5, 8, 6, 3, 2,
                7, 2, 6, 9, 1
        };

        // Segment Tree Demo
        SegmentTreeOperations segmentOps =
                new SegmentTreeOperations(
                        sampleArray
                );

        segmentOps.runDemo();

        // Fenwick Tree Demo
        FenwickOperations fenwickOps =
                new FenwickOperations(
                        sampleArray
                );

        fenwickOps.runDemo();

        // B+ Tree Demo
        BPlusTreeOperations bPlusOps =
                new BPlusTreeOperations(50);

        bPlusOps.runDemo();

        System.out.println(
                "################################################"
        );
    }
}