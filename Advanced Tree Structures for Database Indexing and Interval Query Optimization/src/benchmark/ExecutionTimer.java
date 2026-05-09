package benchmark;

/**
 * ExecutionTimer.java
 *
 * Utility class for measuring
 * execution time of algorithms,
 * operations and benchmarks.
 *
 * Features:
 * - Nanosecond precision
 * - Millisecond conversion
 * - Multiple timer sessions
 * - Benchmark reporting
 * - Complexity timing support
 *
 * Author: Suresh
 */

public class ExecutionTimer {

    // Start time
    private long startTime;

    // End time
    private long endTime;

    // Execution duration
    private long duration;

    /**
     * Constructor
     */
    public ExecutionTimer() {

        this.startTime = 0;

        this.endTime = 0;

        this.duration = 0;
    }

    /**
     * Start timer
     */
    public void start() {

        startTime =
                System.nanoTime();
    }

    /**
     * Stop timer
     */
    public void stop() {

        endTime =
                System.nanoTime();

        duration =
                endTime - startTime;
    }

    /**
     * Reset timer
     */
    public void reset() {

        startTime = 0;

        endTime = 0;

        duration = 0;
    }

    /**
     * Get execution time in nanoseconds
     *
     * @return Nanoseconds
     */
    public long getNanoTime() {

        return duration;
    }

    /**
     * Get execution time in microseconds
     *
     * @return Microseconds
     */
    public double getMicroTime() {

        return duration / 1_000.0;
    }

    /**
     * Get execution time in milliseconds
     *
     * @return Milliseconds
     */
    public double getMilliTime() {

        return duration / 1_000_000.0;
    }

    /**
     * Get execution time in seconds
     *
     * @return Seconds
     */
    public double getSeconds() {

        return duration / 1_000_000_000.0;
    }

    /**
     * Print timing information
     */
    public void printExecutionTime() {

        System.out.println(
                "\n======= EXECUTION TIME ======="
        );

        System.out.println(
                "Nanoseconds  : "
                        + getNanoTime()
        );

        System.out.println(
                "Microseconds : "
                        + getMicroTime()
        );

        System.out.println(
                "Milliseconds : "
                        + getMilliTime()
        );

        System.out.println(
                "Seconds      : "
                        + getSeconds()
        );

        System.out.println(
                "=============================="
        );
    }

    /**
     * Print benchmark result
     *
     * @param operationName Operation name
     */
    public void printBenchmark(
            String operationName) {

        System.out.println(
                "\n================================="
        );

        System.out.println(
                "Benchmark Operation : "
                        + operationName
        );

        System.out.println(
                "Execution Time(ns) : "
                        + getNanoTime()
        );

        System.out.println(
                "Execution Time(ms) : "
                        + getMilliTime()
        );

        System.out.println(
                "================================="
        );
    }

    /**
     * Print detailed benchmark report
     *
     * @param structureName Data structure name
     * @param operationName Operation name
     */
    public void printDetailedBenchmark(
            String structureName,
            String operationName) {

        System.out.println(
                "\n================================================"
        );

        System.out.println(
                "DATA STRUCTURE : "
                        + structureName
        );

        System.out.println(
                "OPERATION      : "
                        + operationName
        );

        System.out.println(
                "------------------------------------------------"
        );

        System.out.println(
                "Nanoseconds    : "
                        + getNanoTime()
        );

        System.out.println(
                "Microseconds   : "
                        + getMicroTime()
        );

        System.out.println(
                "Milliseconds   : "
                        + getMilliTime()
        );

        System.out.println(
                "Seconds        : "
                        + getSeconds()
        );

        System.out.println(
                "================================================"
        );
    }

    /**
     * Compare two execution times
     *
     * @param firstName First algorithm
     * @param firstTime First execution time
     * @param secondName Second algorithm
     * @param secondTime Second execution time
     */
    public static void compareExecutions(
            String firstName,
            long firstTime,
            String secondName,
            long secondTime) {

        System.out.println(
                "\n================================================"
        );

        System.out.println(
                "           EXECUTION COMPARISON"
        );

        System.out.println(
                "================================================"
        );

        System.out.println(
                firstName
                        + " : "
                        + firstTime
                        + " ns"
        );

        System.out.println(
                secondName
                        + " : "
                        + secondTime
                        + " ns"
        );

        System.out.println(
                "------------------------------------------------"
        );

        if (firstTime < secondTime) {

            double ratio =
                    (double) secondTime
                            / firstTime;

            System.out.println(
                    firstName
                            + " is "
                            + ratio
                            + "x faster."
            );

        } else if (secondTime < firstTime) {

            double ratio =
                    (double) firstTime
                            / secondTime;

            System.out.println(
                    secondName
                            + " is "
                            + ratio
                            + "x faster."
            );

        } else {

            System.out.println(
                    "Both have equal performance."
            );
        }

        System.out.println(
                "================================================"
        );
    }

    /**
     * Benchmark runnable task
     *
     * @param task Runnable task
     * @param operationName Operation name
     */
    public void benchmarkTask(
            Runnable task,
            String operationName) {

        start();

        task.run();

        stop();

        printBenchmark(operationName);
    }

    /**
     * Display timer information
     */
    public void displayTimerInfo() {

        System.out.println(
                "\n======= TIMER INFORMATION ======="
        );

        System.out.println(
                "Timer Precision : Nanoseconds"
        );

        System.out.println(
                "Measurement API : System.nanoTime()"
        );

        System.out.println(
                "Suitable For    : Algorithm Benchmarking"
        );

        System.out.println(
                "================================="
        );
    }

    /**
     * Demonstration method
     */
    public void runDemo() {

        System.out.println(
                "\n==================================="
        );

        System.out.println(
                "        EXECUTION TIMER DEMO"
        );

        System.out.println(
                "==================================="
        );

        displayTimerInfo();

        // Sample benchmark
        benchmarkTask(
                () -> {

                    long sum = 0;

                    for (int i = 0;
                         i < 1_000_000;
                         i++) {

                        sum += i;
                    }

                    System.out.println(
                            "Computed Sum : "
                                    + sum
                    );

                },
                "Summation Loop"
        );

        printExecutionTime();

        System.out.println(
                "==================================="
        );
    }
}