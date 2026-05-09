package bplustree;

import java.util.Random;

/**
 * BPlusTreeOperations.java
 *
 * Utility operations for B+ Tree.
 *
 * Features:
 * - Bulk insertion
 * - Searching
 * - Deletion
 * - Range queries
 * - Sequential traversal
 * - Benchmarking
 * - Performance analysis
 *
 * Author: Suresh
 */

public class BPlusTreeOperations {

    // B+ Tree object
    private BPlusTree bPlusTree;

    /**
     * Constructor
     *
     * @param maxKeys Maximum keys per node
     */
    public BPlusTreeOperations(int maxKeys) {

        bPlusTree = new BPlusTree(maxKeys);
    }

    /**
     * Insert single key-value pair
     *
     * @param key Key
     * @param value Value
     */
    public void insert(
            int key,
            String value) {

        System.out.println(
                "Inserting -> Key: "
                        + key
                        + " | Value: "
                        + value
        );

        bPlusTree.insert(key, value);
    }

    /**
     * Insert multiple sample values
     */
    public void insertSampleData() {

        System.out.println(
                "\n======= INSERTING SAMPLE DATA ======="
        );

        int[] keys = {
                10, 20, 5, 6, 12,
                30, 7, 17, 40, 50,
                60, 70, 80, 90
        };

        for (int key : keys) {

            insert(key, "Value_" + key);
        }

        System.out.println(
                "====================================="
        );
    }

    /**
     * Insert random data
     *
     * @param count Number of entries
     * @param bound Maximum random value
     */
    public void insertRandomData(
            int count,
            int bound) {

        Random random = new Random();

        System.out.println(
                "\n======= INSERTING RANDOM DATA ======="
        );

        for (int i = 0; i < count; i++) {

            int key = random.nextInt(bound);

            insert(key, "RandomValue_" + key);
        }

        System.out.println(
                "====================================="
        );
    }

    /**
     * Search for key
     *
     * @param key Search key
     */
    public void searchKey(int key) {

        System.out.println(
                "\nSearching for key: "
                        + key
        );

        boolean found =
                bPlusTree.search(key);

        if (found) {

            System.out.println(
                    "Key FOUND in B+ Tree."
            );

        } else {

            System.out.println(
                    "Key NOT FOUND in B+ Tree."
            );
        }
    }

    /**
     * Delete key
     *
     * @param key Key to delete
     */
    public void deleteKey(int key) {

        System.out.println(
                "\nDeleting key: "
                        + key
        );

        bPlusTree.delete(key);
    }

    /**
     * Perform range query
     *
     * @param startKey Start key
     * @param endKey End key
     */
    public void performRangeQuery(
            int startKey,
            int endKey) {

        System.out.println(
                "\nPerforming Range Query: "
                        + startKey
                        + " -> "
                        + endKey
        );

        bPlusTree.rangeQuery(startKey, endKey);
    }

    /**
     * Display tree structure
     */
    public void displayTree() {

        bPlusTree.printTree();
    }

    /**
     * Sequential traversal
     */
    public void sequentialTraversal() {

        bPlusTree.traverseSequentially();
    }

    /**
     * Display statistics
     */
    public void displayStatistics() {

        bPlusTree.displayStatistics();
    }

    /**
     * Benchmark insertion
     *
     * @param numberOfEntries Number of entries
     */
    public void benchmarkInsertion(
            int numberOfEntries) {

        Random random = new Random();

        long startTime =
                System.nanoTime();

        for (int i = 0;
             i < numberOfEntries;
             i++) {

            int key =
                    random.nextInt(
                            numberOfEntries * 10
                    );

            bPlusTree.insert(
                    key,
                    "Benchmark_" + key
            );
        }

        long endTime =
                System.nanoTime();

        long totalTime =
                endTime - startTime;

        System.out.println(
                "\n======= INSERTION BENCHMARK ======="
        );

        System.out.println(
                "Entries Inserted : "
                        + numberOfEntries
        );

        System.out.println(
                "Execution Time(ns): "
                        + totalTime
        );

        System.out.println(
                "Execution Time(ms): "
                        + (totalTime / 1_000_000.0)
        );

        System.out.println(
                "==================================="
        );
    }

    /**
     * Benchmark search operation
     *
     * @param searchKey Search key
     * @param iterations Number of iterations
     */
    public void benchmarkSearch(
            int searchKey,
            int iterations) {

        long startTime =
                System.nanoTime();

        for (int i = 0;
             i < iterations;
             i++) {

            bPlusTree.search(searchKey);
        }

        long endTime =
                System.nanoTime();

        long totalTime =
                endTime - startTime;

        System.out.println(
                "\n======== SEARCH BENCHMARK ========"
        );

        System.out.println(
                "Search Key       : "
                        + searchKey
        );

        System.out.println(
                "Iterations       : "
                        + iterations
        );

        System.out.println(
                "Execution Time(ns): "
                        + totalTime
        );

        System.out.println(
                "Execution Time(ms): "
                        + (totalTime / 1_000_000.0)
        );

        System.out.println(
                "==================================="
        );
    }

    /**
     * Benchmark range query
     *
     * @param startKey Start key
     * @param endKey End key
     * @param iterations Iterations
     */
   public void benchmarkRangeQuery(
        int start,
        int end,
        int iterations) {

    long startTime =
            System.nanoTime();

    for (int i = 0; i < iterations; i++) {

        //bPlusTree.rangeQuery(start, end);
        bPlusTree.rangeQuerySilent(start, end);
    }

    long endTime =
            System.nanoTime();

    System.out.println(
            "\nRange Query Benchmark Completed"
    );

    System.out.println(
            "Iterations: " + iterations
    );

    System.out.println(
            "Execution Time(ns): "
                    + (endTime - startTime)
    );
}

    /**
     * Run complete demonstration
     */
    public void runDemo() {

        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "        B+ TREE DEMONSTRATION"
        );

        System.out.println(
                "========================================"
        );

        // Insert sample data
        insertSampleData();

        BPlusLeafNode.debugLeafLinks(
        bPlusTree.getFirstLeaf());

        // Display tree
        displayTree();

        // Sequential traversal
        sequentialTraversal();

        // Search tests
        searchKey(30);

        searchKey(100);

        // Range query
        performRangeQuery(10, 50);

        // Delete test
        deleteKey(20);

        // Statistics
        displayStatistics();

        // Benchmarks
        benchmarkSearch(40, 10000);

        benchmarkRangeQuery(
                10,
                70,
                //5000
                1
        );

        System.out.println(
                "========================================"
        );
    }

    /**
     * Get B+ Tree object
     *
     * @return BPlusTree object
     */
    public BPlusTree getBPlusTree() {

        return bPlusTree;
    }
}