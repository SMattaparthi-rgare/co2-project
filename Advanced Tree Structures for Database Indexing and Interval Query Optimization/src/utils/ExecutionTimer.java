package utils;

/**
 * ExecutionTimer.java
 *
 * Utility class for measuring execution time
 * of algorithms and benchmark operations.
 *
 * Features:
 * - Start/Stop timer
 * - Nanosecond precision
 * - Millisecond conversion
 * - Benchmark display utilities
 *
 * Author: Suresh
 */

public class ExecutionTimer {

    // Start timestamp
    private long startTime;

    // End timestamp
    private long endTime;

    // Total elapsed time
    private long elapsedTime;

    /**
     * Constructor
     */
    public ExecutionTimer() {

        startTime = 0;

        endTime = 0;

        elapsedTime = 0;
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

        elapsedTime =
                endTime - startTime;
    }

    /**
     * Reset timer
     */
    public void reset() {

        startTime = 0;

        endTime = 0;

        elapsedTime = 0;
    }

    /**
     * Get elapsed time in nanoseconds
     *
     * @return elapsed time
     */
    public long getElapsedNanoTime() {

        return elapsedTime;
    }

    /**
     * Get elapsed time in microseconds
     *
     * @return microseconds
     */
    public double getElapsedMicroTime() {

        return elapsedTime / 1_000.0;
    }

    /**
     * Get elapsed time in milliseconds
     *
     * @return milliseconds
     */
    public double getElapsedMilliTime() {

        return elapsedTime / 1_000_000.0;
    }

    /**
     * Get elapsed time in seconds
     *
     * @return seconds
     */
    public double getElapsedSeconds() {

        return elapsedTime / 1_000_000_000.0;
    }

    /**
     * Print execution result
     */
    public void printExecutionTime() {

        System.out.println(
                "\n===================================="
        );

        System.out.println(
                "        EXECUTION TIMER"
        );

        System.out.println(
                "===================================="
        );

        System.out.println(
                "Nanoseconds  : "
                        + getElapsedNanoTime()
        );

        System.out.println(
                "Microseconds : "
                        + getElapsedMicroTime()
        );

        System.out.println(
                "Milliseconds : "
                        + getElapsedMilliTime()
        );

        System.out.println(
                "Seconds      : "
                        + getElapsedSeconds()
        );

        System.out.println(
                "===================================="
        );
    }

    /**
     * Benchmark a runnable task
     *
     * @param task Runnable task
     * @param operationName Operation label
     */
    public void benchmark(
            Runnable task,
            String operationName) {

        System.out.println(
                "\nRunning Benchmark: "
                        + operationName
        );

        start();

        task.run();

        stop();

        printExecutionTime();
    }

    /**
     * Static helper method
     *
     * @param start start time
     * @param end end time
     * @return elapsed nanoseconds
     */
    public static long calculateElapsed(
            long start,
            long end) {

        return end - start;
    }

    /**
     * Compare execution times
     *
     * @param structure1 first structure
     * @param time1 first time
     * @param structure2 second structure
     * @param time2 second time
     */
    public static void compareExecution(
            String structure1,
            long time1,
            String structure2,
            long time2) {

        System.out.println(
                "\n===================================="
        );

        System.out.println(
                "      EXECUTION COMPARISON"
        );

        System.out.println(
                "===================================="
        );

        System.out.println(
                structure1
                        + " : "
                        + time1
                        + " ns"
        );

        System.out.println(
                structure2
                        + " : "
                        + time2
                        + " ns"
        );

        System.out.println(
                "------------------------------------"
        );

        if (time1 < time2) {

            System.out.println(
                    structure1
                            + " is faster."
            );

        } else if (time2 < time1) {

            System.out.println(
                    structure2
                            + " is faster."
            );

        } else {

            System.out.println(
                    "Both have equal performance."
            );
        }

        System.out.println(
                "===================================="
        );
    }

    /**
     * Demo method
     */
    public void runDemo() {

        System.out.println(
                "\n===================================="
        );

        System.out.println(
                "      EXECUTION TIMER DEMO"
        );

        System.out.println(
                "===================================="
        );

        benchmark(
                () -> {

                    long sum = 0;

                    for (int i = 0;
                         i < 1_000_000;
                         i++) {

                        sum += i;
                    }

                    System.out.println(
                            "Calculated Sum: "
                                    + sum
                    );

                },
                "Summation Benchmark"
        );

        System.out.println(
                "===================================="
        );
    }
}