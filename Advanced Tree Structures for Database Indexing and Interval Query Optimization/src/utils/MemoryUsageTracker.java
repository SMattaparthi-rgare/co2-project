package utils;

/**
 * MemoryUsageTracker.java
 *
 * Utility class to track JVM memory usage
 * during data structure operations such as:
 *
 * - B-Tree / B+ Tree indexing
 * - Segment Tree construction
 * - Fenwick Tree updates
 * - Benchmarking memory efficiency
 *
 * Features:
 * - Current memory usage
 * - Peak memory tracking
 * - Memory delta measurement
 * - Human-readable formatting
 *
 * Author: Suresh
 */

public class MemoryUsageTracker {

    // Memory snapshots
    private long beforeMemory;
    private long afterMemory;
    private long peakMemory;

    /**
     * Start memory tracking
     */
    public void start() {

        runGC();

        beforeMemory =
                getUsedMemory();

        peakMemory =
                beforeMemory;
    }

    /**
     * Stop memory tracking
     */
    public void stop() {

        runGC();

        afterMemory =
                getUsedMemory();

        peakMemory =
                Math.max(
                        peakMemory,
                        afterMemory
                );
    }

    /**
     * Get current used memory (bytes)
     *
     * @return Used memory in bytes
     */
    public long getUsedMemory() {

        Runtime runtime =
                Runtime.getRuntime();

        return runtime.totalMemory()
                - runtime.freeMemory();
    }

    /**
     * Get memory difference
     *
     * @return Memory delta in bytes
     */
    public long getMemoryDifference() {

        return afterMemory - beforeMemory;
    }

    /**
     * Get peak memory usage
     *
     * @return Peak memory in bytes
     */
    public long getPeakMemory() {

        return peakMemory;
    }

    /**
     * Convert bytes to MB
     *
     * @param bytes Memory in bytes
     * @return Memory in MB
     */
    public double toMB(long bytes) {

        return bytes / (1024.0 * 1024.0);
    }

    /**
     * Convert bytes to KB
     *
     * @param bytes Memory in bytes
     * @return Memory in KB
     */
    public double toKB(long bytes) {

        return bytes / 1024.0;
    }

    /**
     * Force Garbage Collection
     */
    private void runGC() {

        System.gc();

        try {

            Thread.sleep(50);

        } catch (InterruptedException e) {

            Thread.currentThread()
                    .interrupt();
        }
    }

    /**
     * Print memory usage report
     */
    public void printReport() {

        System.out.println(
                "\n======================================"
        );

        System.out.println(
                "       MEMORY USAGE REPORT"
        );

        System.out.println(
                "======================================"
        );

        System.out.println(
                "Before Memory : "
                        + toMB(beforeMemory)
                        + " MB"
        );

        System.out.println(
                "After Memory  : "
                        + toMB(afterMemory)
                        + " MB"
        );

        System.out.println(
                "Peak Memory   : "
                        + toMB(peakMemory)
                        + " MB"
        );

        System.out.println(
                "Memory Delta  : "
                        + toMB(getMemoryDifference())
                        + " MB"
        );

        System.out.println(
                "======================================"
        );
    }

    /**
     * Print detailed report in KB
     */
    public void printDetailedReport() {

        System.out.println(
                "\n======================================"
        );

        System.out.println(
                "   DETAILED MEMORY USAGE REPORT"
        );

        System.out.println(
                "======================================"
        );

        System.out.println(
                "Before Memory : "
                        + toKB(beforeMemory)
                        + " KB"
        );

        System.out.println(
                "After Memory  : "
                        + toKB(afterMemory)
                        + " KB"
        );

        System.out.println(
                "Peak Memory   : "
                        + toKB(peakMemory)
                        + " KB"
        );

        System.out.println(
                "Memory Delta  : "
                        + toKB(getMemoryDifference())
                        + " KB"
        );

        System.out.println(
                "======================================"
        );
    }

    /**
     * Compare two memory usages
     *
     * @param label1 First structure name
     * @param mem1 Memory 1
     * @param label2 Second structure name
     * @param mem2 Memory 2
     */
    public static void compareMemory(
            String label1,
            long mem1,
            String label2,
            long mem2) {

        System.out.println(
                "\n======================================"
        );

        System.out.println(
                "      MEMORY COMPARISON"
        );

        System.out.println(
                "======================================"
        );

        System.out.println(
                label1 + " : "
                        + (mem1 / (1024.0 * 1024.0))
                        + " MB"
        );

        System.out.println(
                label2 + " : "
                        + (mem2 / (1024.0 * 1024.0))
                        + " MB"
        );

        System.out.println(
                "--------------------------------------"
        );

        if (mem1 < mem2) {

            System.out.println(
                    label1
                            + " uses less memory."
            );

        } else if (mem2 < mem1) {

            System.out.println(
                    label2
                            + " uses less memory."
            );

        } else {

            System.out.println(
                    "Both use equal memory."
            );
        }

        System.out.println(
                "======================================"
        );
    }

    /**
     * Benchmark memory usage of a task
     *
     * @param task Task to execute
     * @param name Task name
     */
    public void benchmarkMemory(
            Runnable task,
            String name) {

        start();

        task.run();

        stop();

        System.out.println(
                "\n======================================"
        );

        System.out.println(
                " MEMORY BENCHMARK: " + name
        );

        System.out.println(
                "======================================"
        );

        printReport();
    }

    /**
     * Get memory status snapshot
     *
     * @return formatted memory status
     */
    public String getMemoryStatus() {

        return "Used Memory: "
                + toMB(getUsedMemory())
                + " MB";
    }

    /**
     * Demo method
     */
    public void runDemo() {

        System.out.println(
                "\n======================================"
        );

        System.out.println(
                "     MEMORY TRACKER DEMO"
        );

        System.out.println(
                "======================================"
        );

        benchmarkMemory(
                () -> {

                    int[] array =
                            new int[1_000_000];

                    for (int i = 0;
                         i < array.length;
                         i++) {

                        array[i] = i;
                    }

                    System.out.println(
                            "Array created: "
                                    + array.length
                    );

                },
                "Large Array Allocation"
        );

        System.out.println(
                "======================================"
        );
    }
}