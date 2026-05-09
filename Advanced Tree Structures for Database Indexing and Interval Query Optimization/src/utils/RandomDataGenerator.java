package utils;

import java.util.Random;

/**
 * RandomDataGenerator.java
 *
 * Utility class for generating
 * random datasets used in:
 *
 * - B-Tree / B+ Tree benchmarking
 * - Segment Tree testing
 * - Fenwick Tree analysis
 * - Prefix sum experiments
 *
 * Features:
 * - Random array generation
 * - Random key generation
 * - Controlled distribution
 * - Reproducible seeds (optional)
 *
 * Author: Suresh
 */

public class RandomDataGenerator {

    private Random random;

    /**
     * Default constructor
     */
    public RandomDataGenerator() {

        this.random = new Random();
    }

    /**
     * Constructor with seed
     *
     * @param seed Random seed
     */
    public RandomDataGenerator(long seed) {

        this.random = new Random(seed);
    }

    /**
     * Generate random integer array
     *
     * @param size Size of array
     * @param bound Upper bound (exclusive)
     * @return Random integer array
     */
    public int[] generateArray(
            int size,
            int bound) {

        if (size <= 0) {

            throw new IllegalArgumentException(
                    "Size must be positive."
            );
        }

        int[] array =
                new int[size];

        for (int i = 0; i < size; i++) {

            array[i] =
                    random.nextInt(bound);
        }

        return array;
    }

    /**
     * Generate random array with negative values
     *
     * @param size Size of array
     * @param bound Range (+/- bound)
     * @return Random array with negatives
     */
    public int[] generateSignedArray(
            int size,
            int bound) {

        if (size <= 0) {

            throw new IllegalArgumentException(
                    "Size must be positive."
            );
        }

        int[] array =
                new int[size];

        for (int i = 0; i < size; i++) {

            array[i] =
                    random.nextInt(2 * bound)
                            - bound;
        }

        return array;
    }

    /**
     * Generate random key
     *
     * @param bound Upper bound
     * @return Random key
     */
    public int generateKey(int bound) {

        return random.nextInt(bound);
    }

    /**
     * Generate range query bounds
     *
     * @param size Array size
     * @return int array {left, right}
     */
    public int[] generateRange(int size) {

        int left =
                random.nextInt(size);

        int right =
                left
                        + random.nextInt(
                        size - left
                );

        return new int[] { left, right };
    }

    /**
     * Generate update value
     *
     * @param bound Value bound
     * @return Random update value
     */
    public int generateUpdateValue(int bound) {

        return random.nextInt(bound);
    }

    /**
     * Shuffle array
     *
     * @param array Input array
     */
    public void shuffle(int[] array) {

        for (int i = array.length - 1;
             i > 0;
             i--) {

            int j =
                    random.nextInt(i + 1);

            int temp =
                    array[i];

            array[i] =
                    array[j];

            array[j] =
                    temp;
        }
    }

    /**
     * Generate sorted array
     *
     * @param size Size of array
     * @return Sorted array
     */
    public int[] generateSortedArray(int size) {

        int[] array =
                generateArray(size, size * 10);

        java.util.Arrays.sort(array);

        return array;
    }

    /**
     * Generate reverse sorted array
     *
     * @param size Size of array
     * @return Reverse sorted array
     */
    public int[] generateReverseSortedArray(
            int size) {

        int[] array =
                generateSortedArray(size);

        for (int i = 0;
             i < size / 2;
             i++) {

            int temp =
                    array[i];

            array[i] =
                    array[size - i - 1];

            array[size - i - 1] =
                    temp;
        }

        return array;
    }

    /**
     * Generate duplicate-heavy array
     *
     * @param size Size of array
     * @param uniqueCount Number of unique values
     * @return Array with duplicates
     */
    public int[] generateDuplicateArray(
            int size,
            int uniqueCount) {

        if (uniqueCount <= 0) {

            throw new IllegalArgumentException(
                    "Unique count must be positive."
            );
        }

        int[] array =
                new int[size];

        for (int i = 0; i < size; i++) {

            array[i] =
                    random.nextInt(uniqueCount);
        }

        return array;
    }

    /**
     * Generate dataset for tree benchmarking
     *
     * @param size Size of dataset
     * @return Optimized dataset
     */
    public int[] generateTreeDataset(int size) {

        int[] array =
                generateArray(size, size * 5);

        shuffle(array);

        return array;
    }

    /**
     * Generate dataset for range queries
     *
     * @param size Size of dataset
     * @return Range query optimized dataset
     */
    public int[] generateRangeQueryDataset(int size) {

        return generateSignedArray(
                size,
                1000
        );
    }

    /**
     * Reset generator seed
     *
     * @param seed New seed
     */
    public void resetSeed(long seed) {

        this.random =
                new Random(seed);
    }

    /**
     * Get random instance
     *
     * @return Random object
     */
    public Random getRandom() {

        return random;
    }

    /**
     * Demo method
     */
    public void runDemo() {

        System.out.println(
                "\n======================================"
        );

        System.out.println(
                "     RANDOM DATA GENERATOR DEMO"
        );

        System.out.println(
                "======================================"
        );

        int[] array =
                generateArray(10, 100);

        System.out.println(
                "\nRandom Array:"
        );

        for (int value : array) {

            System.out.print(
                    value + " "
            );
        }

        System.out.println();

        int[] range =
                generateRange(10);

        System.out.println(
                "\nRandom Range: ["
                        + range[0]
                        + ", "
                        + range[1]
                        + "]"
        );

        System.out.println(
                "\nKey: "
                        + generateKey(100)
        );

        System.out.println(
                "\n======================================"
        );
    }
}