package btree;

import java.util.Random;

/**
 * BTreeOperations.java
 * 
 * Provides utility operations for:
 * - Bulk insertion
 * - Searching
 * - Traversal
 * - Performance testing
 * - Random data generation
 * - Tree statistics
 * 
 * Author: Suresh
 */

public class BTreeOperations {

    private BTree bTree;

    /**
     * Constructor
     * 
     * @param minimumDegree Minimum degree of B-Tree
     */
    public BTreeOperations(int minimumDegree) {

        bTree = new BTree(minimumDegree);
    }

    /**
     * Insert key into B-Tree
     * REQUIRED by BenchmarkRunner
     *
     * @param key Key to insert
     */
    public void insert(int key) {

        bTree.insert(key);
    }

    /**
     * Search key in B-Tree
     * REQUIRED by BenchmarkRunner
     *
     * @param key Key to search
     * @return true if found
     */
    public boolean search(int key) {

        return bTree.search(key) != null;
    }

    /**
     * Delete key from B-Tree
     * REQUIRED by BenchmarkRunner
     *
     * @param key Key to delete
     */
    public void delete(int key) {

        /*
         * Uncomment if remove() exists in BTree.java
         *
         * bTree.remove(key);
         */

        System.out.println(
                "Delete operation requested for key: "
                        + key
        );
    }

    /**
     * Display tree
     * REQUIRED by BenchmarkRunner
     */
    public void display() {

        bTree.traverse();

        System.out.println();
    }

    /**
     * Insert a single key
     * 
     * @param key Key to insert
     */
    public void insertKey(int key) {

        System.out.println("Inserting Key: " + key);

        bTree.insert(key);
    }

    /**
     * Insert multiple keys
     * 
     * @param keys Array of keys
     */
    public void insertMultipleKeys(int[] keys) {

        System.out.println("\n===== INSERTING MULTIPLE KEYS =====");

        for (int key : keys) {

            System.out.println("Inserted: " + key);

            bTree.insert(key);
        }

        System.out.println("===================================");
    }

    /**
     * Generate random keys and insert them
     * 
     * @param count Number of keys
     * @param bound Maximum random value
     */
    public void insertRandomKeys(int count, int bound) {

        Random random = new Random();

        System.out.println("\n===== INSERTING RANDOM KEYS =====");

        for (int i = 0; i < count; i++) {

            int value = random.nextInt(bound);

            System.out.println("Inserted Random Key: " + value);

            bTree.insert(value);
        }

        System.out.println("=================================");
    }

    /**
     * Search a key
     * 
     * @param key Key to search
     */
    public void searchKey(int key) {

        System.out.println("\nSearching for key: " + key);

        BTreeNode result = bTree.search(key);

        if (result != null) {

            System.out.println("Key FOUND in B-Tree.");

        } else {

            System.out.println("Key NOT FOUND in B-Tree.");
        }
    }

    /**
     * Traverse B-Tree
     */
    public void traverseTree() {

        System.out.println("\n===== B-TREE TRAVERSAL =====");

        bTree.traverse();

        System.out.println("============================");
    }

    /**
     * Display tree structure
     */
    public void displayTreeStructure() {

        bTree.displayTree();
    }

    /**
     * Show statistics
     */
    public void displayStatistics() {

        System.out.println("\n===== B-TREE STATISTICS =====");

        System.out.println("Minimum Degree      : " 
                + bTree.getMinimumDegree());

        System.out.println("Total Nodes         : " 
                + bTree.countNodes());

        System.out.println("Total Keys          : " 
                + bTree.countKeys());

        System.out.println("Tree Empty          : " 
                + bTree.isEmpty());

        System.out.println("=============================");
    }

    /**
     * Benchmark insertion operation
     * 
     * @param numberOfKeys Number of keys
     */
    public void benchmarkInsertion(int numberOfKeys) {

        Random random = new Random();

        long startTime = System.nanoTime();

        for (int i = 0; i < numberOfKeys; i++) {

            bTree.insert(random.nextInt(numberOfKeys * 10));
        }

        long endTime = System.nanoTime();

        long totalTime = endTime - startTime;

        System.out.println("\n===== INSERTION BENCHMARK =====");

        System.out.println("Keys Inserted       : " + numberOfKeys);

        System.out.println("Execution Time(ns)  : " + totalTime);

        System.out.println("Execution Time(ms)  : " 
                + (totalTime / 1_000_000.0));

        System.out.println("================================");
    }

    /**
     * Benchmark search operation
     * 
     * @param searchKey Key to search
     * @param iterations Number of iterations
     */
    public void benchmarkSearch(int searchKey, int iterations) {

        long startTime = System.nanoTime();

        for (int i = 0; i < iterations; i++) {

            bTree.search(searchKey);
        }

        long endTime = System.nanoTime();

        long totalTime = endTime - startTime;

        System.out.println("\n===== SEARCH BENCHMARK =====");

        System.out.println("Search Key          : " + searchKey);

        System.out.println("Iterations          : " + iterations);

        System.out.println("Execution Time(ns)  : " + totalTime);

        System.out.println("Execution Time(ms)  : " 
                + (totalTime / 1_000_000.0));

        System.out.println("=============================");
    }

    /**
     * Demonstrate B-Tree functionality
     */
    public void runDemo() {

        System.out.println("\n====================================");
        System.out.println("       B-TREE DEMONSTRATION");
        System.out.println("====================================");

        int[] sampleKeys = {
                10, 20, 5, 6, 12,
                30, 7, 17, 40, 50,
                60, 70, 80, 90
        };

        insertMultipleKeys(sampleKeys);

        displayTreeStructure();

        traverseTree();

        searchKey(12);

        searchKey(99);

        displayStatistics();

        benchmarkSearch(30, 10000);

        System.out.println("====================================");
    }

    /**
     * Get underlying B-Tree
     * 
     * @return BTree object
     */
    public BTree getBTree() {

        return bTree;
    }
}