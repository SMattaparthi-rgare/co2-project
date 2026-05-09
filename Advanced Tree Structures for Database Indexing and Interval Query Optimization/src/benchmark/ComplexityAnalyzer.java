package benchmark;

import bplustree.BPlusTree;
import btree.BTree;
import fenwicktree.FenwickTree;
import segmenttree.SegmentTree;

import java.util.Random;

/**
 * ComplexityAnalyzer.java
 *
 * Performs empirical complexity analysis
 * for:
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
 * - Insertion Benchmark
 * - Search Benchmark
 * - Range Query Benchmark
 * - Update Benchmark
 * - Complexity Comparison
 * - Performance Reporting
 *
 * Author: Suresh
 */

public class ComplexityAnalyzer {

    // Benchmark size
    private static final int DEFAULT_SIZE = 10000;

    // Iterations
    private static final int DEFAULT_ITERATIONS = 100000;

    /**
     * Analyze B-Tree performance
     */
    public void analyzeBTree() {

        System.out.println(
                "\n================================================"
        );

        System.out.println(
                "           B-TREE ANALYSIS"
        );

        System.out.println(
                "================================================"
        );

        BTree bTree =
                new BTree(3);

        Random random =
                new Random();

        // INSERTION BENCHMARK
        long insertStart =
                System.nanoTime();

        for (int i = 0;
             i < DEFAULT_SIZE;
             i++) {

            int key =
                    random.nextInt(
                            DEFAULT_SIZE * 10
                    );

            bTree.insert(key);
        }

        long insertEnd =
                System.nanoTime();

        System.out.println(
                "\nInsertion Time(ns): "
                        + (insertEnd - insertStart)
        );

        System.out.println(
                "Insertion Complexity: O(log n)"
        );

        // SEARCH BENCHMARK
        long searchStart =
                System.nanoTime();

        for (int i = 0;
             i < DEFAULT_ITERATIONS;
             i++) {

            int key =
                    random.nextInt(
                            DEFAULT_SIZE * 10
                    );

            bTree.search(key);
        }

        long searchEnd =
                System.nanoTime();

        System.out.println(
                "\nSearch Time(ns): "
                        + (searchEnd - searchStart)
        );

        System.out.println(
                "Search Complexity: O(log n)"
        );

        System.out.println(
                "================================================"
        );
    }

    /**
     * Analyze B+ Tree performance
     */
    public void analyzeBPlusTree() {

        System.out.println(
                "\n================================================"
        );

        System.out.println(
                "          B+ TREE ANALYSIS"
        );

        System.out.println(
                "================================================"
        );

        BPlusTree bPlusTree =
                new BPlusTree(3);

        Random random =
                new Random();

        // INSERTION BENCHMARK
        long insertStart =
                System.nanoTime();

        for (int i = 0;
             i < DEFAULT_SIZE;
             i++) {

            int key =
                    random.nextInt(
                            DEFAULT_SIZE * 10
                    );

            bPlusTree.insert(
                    key,
                    "Value_" + key
            );
        }

        long insertEnd =
                System.nanoTime();

        System.out.println(
                "\nInsertion Time(ns): "
                        + (insertEnd - insertStart)
        );

        System.out.println(
                "Insertion Complexity: O(log n)"
        );

        // SEARCH BENCHMARK
        long searchStart =
                System.nanoTime();

        for (int i = 0;
             i < DEFAULT_ITERATIONS;
             i++) {

            int key =
                    random.nextInt(
                            DEFAULT_SIZE * 10
                    );

            bPlusTree.search(key);
        }

        long searchEnd =
                System.nanoTime();

        System.out.println(
                "\nSearch Time(ns): "
                        + (searchEnd - searchStart)
        );

        System.out.println(
                "Search Complexity: O(log n)"
        );

        // RANGE QUERY BENCHMARK
        long rangeStart =
                System.nanoTime();

        for (int i = 0;
             i < 10000;
             i++) {

            bPlusTree.rangeQuery(
                    100,
                    500
            );
        }

        long rangeEnd =
                System.nanoTime();

        System.out.println(
                "\nRange Query Time(ns): "
                        + (rangeEnd - rangeStart)
        );

        System.out.println(
                "Range Query Complexity: "
                        + "O(log n + k)"
        );

        System.out.println(
                "================================================"
        );
    }

    /**
     * Analyze Segment Tree performance
     */
    public void analyzeSegmentTree() {

        System.out.println(
                "\n================================================"
        );

        System.out.println(
                "        SEGMENT TREE ANALYSIS"
        );

        System.out.println(
                "================================================"
        );

        int[] array =
                generateRandomArray(
                        DEFAULT_SIZE,
                        1000
                );

        SegmentTree segmentTree =
                new SegmentTree(array);

        Random random =
                new Random();

        // RANGE QUERY BENCHMARK
        long queryStart =
                System.nanoTime();

        for (int i = 0;
             i < DEFAULT_ITERATIONS;
             i++) {

            int left =
                    random.nextInt(
                            DEFAULT_SIZE / 2
                    );

            int right =
                    left
                            + random.nextInt(
                            DEFAULT_SIZE / 2
                    );

            if (right >= DEFAULT_SIZE) {

                right =
                        DEFAULT_SIZE - 1;
            }

            segmentTree.rangeSumQuery(
                    left,
                    right
            );
        }

        long queryEnd =
                System.nanoTime();

        System.out.println(
                "\nRange Query Time(ns): "
                        + (queryEnd - queryStart)
        );

        System.out.println(
                "Query Complexity: O(log n)"
        );

        // UPDATE BENCHMARK
        long updateStart =
                System.nanoTime();

        for (int i = 0;
             i < DEFAULT_ITERATIONS;
             i++) {

            int index =
                    random.nextInt(
                            DEFAULT_SIZE
                    );

            int value =
                    random.nextInt(1000);

            segmentTree.update(
                    index,
                    value
            );
        }

        long updateEnd =
                System.nanoTime();

        System.out.println(
                "\nUpdate Time(ns): "
                        + (updateEnd - updateStart)
        );

        System.out.println(
                "Update Complexity: O(log n)"
        );

        System.out.println(
                "================================================"
        );
    }

    /**
     * Analyze Fenwick Tree performance
     */
    public void analyzeFenwickTree() {

        System.out.println(
                "\n================================================"
        );

        System.out.println(
                "        FENWICK TREE ANALYSIS"
        );

        System.out.println(
                "================================================"
        );

        int[] array =
                generateRandomArray(
                        DEFAULT_SIZE,
                        1000
                );

        FenwickTree fenwickTree =
                new FenwickTree(array);

        Random random =
                new Random();

        // RANGE QUERY BENCHMARK
        long queryStart =
                System.nanoTime();

        for (int i = 0;
             i < DEFAULT_ITERATIONS;
             i++) {

            int left =
                    random.nextInt(
                            DEFAULT_SIZE / 2
                    );

            int right =
                    left
                            + random.nextInt(
                            DEFAULT_SIZE / 2
                    );

            if (right >= DEFAULT_SIZE) {

                right =
                        DEFAULT_SIZE - 1;
            }

            fenwickTree.rangeSumQuery(
                    left,
                    right
            );
        }

        long queryEnd =
                System.nanoTime();

        System.out.println(
                "\nRange Query Time(ns): "
                        + (queryEnd - queryStart)
        );

        System.out.println(
                "Query Complexity: O(log n)"
        );

        // UPDATE BENCHMARK
        long updateStart =
                System.nanoTime();

        for (int i = 0;
             i < DEFAULT_ITERATIONS;
             i++) {

            int index =
                    random.nextInt(
                            DEFAULT_SIZE
                    );

            int delta =
                    random.nextInt(100);

            fenwickTree.update(
                    index,
                    delta
            );
        }

        long updateEnd =
                System.nanoTime();

        System.out.println(
                "\nUpdate Time(ns): "
                        + (updateEnd - updateStart)
        );

        System.out.println(
                "Update Complexity: O(log n)"
        );

        System.out.println(
                "================================================"
        );
    }

    /**
     * Display theoretical complexity comparison
     */
    public void displayComplexityTable() {

        System.out.println(
                "\n=================================================================="
        );

        System.out.println(
                "                  COMPLEXITY COMPARISON TABLE"
        );

        System.out.println(
                "=================================================================="
        );

        System.out.println(
                "Data Structure     Search     Insert     Update     Range Query"
        );

        System.out.println(
                "------------------------------------------------------------------"
        );

        System.out.println(
                "B-Tree            O(log n)  O(log n)  O(log n)  Not Efficient"
        );

        System.out.println(
                "B+ Tree           O(log n)  O(log n)  O(log n)  O(log n + k)"
        );

        System.out.println(
                "Segment Tree      O(log n)  O(log n)  O(log n)  O(log n)"
        );

        System.out.println(
                "Fenwick Tree      O(log n)  O(log n)  O(log n)  O(log n)"
        );

        System.out.println(
                "=================================================================="
        );
    }

    /**
     * Display practical usage recommendations
     */
    public void displayRecommendations() {

        System.out.println(
                "\n=============================================================="
        );

        System.out.println(
                "                PRACTICAL RECOMMENDATIONS"
        );

        System.out.println(
                "=============================================================="
        );

        System.out.println(
                "\n1. B-Tree:"
        );

        System.out.println(
                "   - Best for general database indexing"
        );

        System.out.println(
                "   - Efficient disk access minimization"
        );

        System.out.println(
                "   - Used in file systems"
        );

        System.out.println(
                "\n2. B+ Tree:"
        );

        System.out.println(
                "   - Best for range queries"
        );

        System.out.println(
                "   - Ideal for database storage engines"
        );

        System.out.println(
                "   - Used in MySQL/InnoDB"
        );

        System.out.println(
                "\n3. Segment Tree:"
        );

        System.out.println(
                "   - Best for interval/range problems"
        );

        System.out.println(
                "   - Supports complex range operations"
        );

        System.out.println(
                "   - Used in competitive programming"
        );

        System.out.println(
                "\n4. Fenwick Tree:"
        );

        System.out.println(
                "   - Memory efficient"
        );

        System.out.println(
                "   - Best for prefix sums"
        );

        System.out.println(
                "   - Simpler than Segment Tree"
        );

        System.out.println(
                "=============================================================="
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
     * Run complete analysis
     */
    public void runCompleteAnalysis() {

        System.out.println(
                "\n############################################################"
        );

        System.out.println(
                "     MULTI-WAY TREES & RANGE QUERY ANALYSIS SYSTEM"
        );

        System.out.println(
                "############################################################"
        );

        displayComplexityTable();

        analyzeBTree();

        analyzeBPlusTree();

        analyzeSegmentTree();

        analyzeFenwickTree();

        displayRecommendations();

        System.out.println(
                "\n############################################################"
        );

        System.out.println(
                "             ANALYSIS COMPLETED SUCCESSFULLY"
        );

        System.out.println(
                "############################################################"
        );
    }
}