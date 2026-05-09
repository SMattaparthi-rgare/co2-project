package utils;

/**
 * InputValidator.java
 *
 * Utility class for validating inputs
 * across all data structures:
 *
 * - B-Tree / B+ Tree
 * - Segment Tree
 * - Fenwick Tree
 * - Range Query systems
 *
 * Features:
 * - Index validation
 * - Range validation
 * - Tree order validation
 * - Null checks
 * - Dataset validation
 *
 * Author: Suresh
 */

public class InputValidator {

    /**
     * Validate array is not null or empty
     *
     * @param array Input array
     */
    public static void validateArray(int[] array) {

        if (array == null) {

            throw new IllegalArgumentException(
                    "Array cannot be null."
            );
        }

        if (array.length == 0) {

            throw new IllegalArgumentException(
                    "Array cannot be empty."
            );
        }
    }

    /**
     * Validate index within bounds
     *
     * @param index Index value
     * @param size Array size
     */
    public static void validateIndex(
            int index,
            int size) {

        if (index < 0 || index >= size) {

            throw new IllegalArgumentException(
                    "Index out of bounds: " + index
            );
        }
    }

    /**
     * Validate range query bounds
     *
     * @param left Left index
     * @param right Right index
     * @param size Array size
     */
    public static void validateRange(
            int left,
            int right,
            int size) {

        if (left < 0 || right < 0) {

            throw new IllegalArgumentException(
                    "Range indices cannot be negative."
            );
        }

        if (left >= size || right >= size) {

            throw new IllegalArgumentException(
                    "Range exceeds array size."
            );
        }

        if (left > right) {

            throw new IllegalArgumentException(
                    "Invalid range: left > right"
            );
        }
    }

    /**
     * Validate B-Tree order
     *
     * @param order Tree order
     */
    public static void validateBTreeOrder(
            int order) {

        if (order < 2) {

            throw new IllegalArgumentException(
                    "B-Tree order must be >= 2"
            );
        }
    }

    /**
     * Validate positive integer
     *
     * @param value Input value
     * @param name Variable name
     */
    public static void validatePositive(
            int value,
            String name) {

        if (value <= 0) {

            throw new IllegalArgumentException(
                    name + " must be positive."
            );
        }
    }

    /**
     * Validate non-negative integer
     *
     * @param value Input value
     * @param name Variable name
     */
    public static void validateNonNegative(
            int value,
            String name) {

        if (value < 0) {

            throw new IllegalArgumentException(
                    name + " cannot be negative."
            );
        }
    }

    /**
     * Validate key for tree operations
     *
     * @param key Key value
     */
    public static void validateKey(int key) {

        if (key < 0) {

            throw new IllegalArgumentException(
                    "Key cannot be negative."
            );
        }
    }

    /**
     * Validate capacity constraint
     *
     * @param capacity Capacity value
     */
    public static void validateCapacity(
            int capacity) {

        if (capacity <= 0) {

            throw new IllegalArgumentException(
                    "Capacity must be greater than 0."
            );
        }
    }

    /**
     * Validate update operation inputs
     *
     * @param index Index
     * @param value Value
     * @param size Array size
     */
    public static void validateUpdate(
            int index,
            int value,
            int size) {

        validateIndex(index, size);

        validateNonNegative(value, "Value");
    }

    /**
     * Validate tree node degree
     *
     * @param degree Node degree
     */
    public static void validateNodeDegree(
            int degree) {

        if (degree < 2) {

            throw new IllegalArgumentException(
                    "Node degree must be >= 2"
            );
        }
    }

    /**
     * Validate dataset size
     *
     * @param size Dataset size
     */
    public static void validateSize(int size) {

        if (size <= 0) {

            throw new IllegalArgumentException(
                    "Size must be greater than 0."
            );
        }
    }

    /**
     * Validate query bounds for segment tree
     *
     * @param left Left index
     * @param right Right index
     * @param size Array size
     */
    public static void validateSegmentQuery(
            int left,
            int right,
            int size) {

        validateRange(left, right, size);
    }

    /**
     * Validate Fenwick tree index
     *
     * @param index Index
     * @param size Size
     */
    public static void validateFenwickIndex(
            int index,
            int size) {

        validateIndex(index, size);
    }

    /**
     * Check if array is sorted
     *
     * @param array Input array
     * @return true if sorted
     */
    public static boolean isSorted(
            int[] array) {

        for (int i = 1;
             i < array.length;
             i++) {

            if (array[i] < array[i - 1]) {

                return false;
            }
        }

        return true;
    }

    /**
     * Validate sorted array
     *
     * @param array Input array
     */
    public static void validateSorted(
            int[] array) {

        if (!isSorted(array)) {

            throw new IllegalArgumentException(
                    "Array must be sorted."
            );
        }
    }

    /**
     * Demo method
     */
    public void runDemo() {

        System.out.println(
                "\n======================================"
        );

        System.out.println(
                "      INPUT VALIDATOR DEMO"
        );

        System.out.println(
                "======================================"
        );

        int[] array = {1, 2, 3, 4, 5};

        validateArray(array);

        validateIndex(2, array.length);

        validateRange(1, 3, array.length);

        validatePositive(10, "Order");

        System.out.println(
                "All validations passed successfully."
        );

        System.out.println(
                "======================================"
        );
    }
}