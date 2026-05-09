package utils;

import java.util.ArrayList;
import java.util.List;

/**
 * ConsoleTableFormatter.java
 *
 * Utility class for formatting
 * console output into structured tables
 * for benchmarking and analysis reports.
 *
 * Features:
 * - Dynamic column sizing
 * - Row alignment
 * - Table borders
 * - Header formatting
 * - Benchmark result display
 *
 * Author: Suresh
 */

public class ConsoleTableFormatter {

    private List<String[]> rows;
    private String[] headers;

    /**
     * Constructor
     */
    public ConsoleTableFormatter() {

        this.rows =
                new ArrayList<>();
    }

    /**
     * Set table headers
     *
     * @param headers Column headers
     */
    public void setHeaders(String... headers) {

        this.headers = headers;
    }

    /**
     * Add a row to table
     *
     * @param columns Row values
     */
    public void addRow(String... columns) {

        rows.add(columns);
    }

    /**
     * Clear table data
     */
    public void clear() {

        rows.clear();
    }

    /**
     * Compute column widths
     *
     * @return column widths
     */
    private int[] computeColumnWidths() {

        int columns =
                headers != null
                        ? headers.length
                        : 0;

        for (String[] row : rows) {

            columns =
                    Math.max(
                            columns,
                            row.length
                    );
        }

        int[] widths =
                new int[columns];

        // Header widths
        if (headers != null) {

            for (int i = 0;
                 i < headers.length;
                 i++) {

                widths[i] =
                        headers[i].length();
            }
        }

        // Row widths
        for (String[] row : rows) {

            for (int i = 0;
                 i < row.length;
                 i++) {

                widths[i] =
                        Math.max(
                                widths[i],
                                row[i].length()
                        );
            }
        }

        return widths;
    }

    /**
     * Print separator line
     */
    private void printSeparator(
            int[] widths) {

        System.out.print("+");

        for (int width : widths) {

            System.out.print(
                    "-".repeat(width + 2)
                            + "+"
            );
        }

        System.out.println();
    }

    /**
     * Print row data
     */
    private void printRow(
            String[] row,
            int[] widths) {

        System.out.print("|");

        for (int i = 0;
             i < widths.length;
             i++) {

            String value =
                    i < row.length
                            ? row[i]
                            : "";

            System.out.print(
                    " "
                            + padRight(
                            value,
                            widths[i]
                    )
                            + " |"
            );
        }

        System.out.println();
    }

    /**
     * Pad string to right
     */
    private String padRight(
            String text,
            int length) {

        return String.format(
                "%-" + length + "s",
                text
        );
    }

    /**
     * Print table
     */
    public void printTable() {

        int[] widths =
                computeColumnWidths();

        System.out.println();

        // Top border
        printSeparator(widths);

        // Header
        if (headers != null) {

            printRow(headers, widths);

            printSeparator(widths);
        }

        // Rows
        for (String[] row : rows) {

            printRow(row, widths);
        }

        // Bottom border
        printSeparator(widths);

        System.out.println();
    }

    /**
     * Print formatted benchmark table
     */
    public void printBenchmarkTable() {

        setHeaders(
                "Structure",
                "Operation",
                "Time (ns)",
                "Complexity"
        );

        printTable();
    }

    /**
     * Add benchmark result row
     *
     * @param structure Data structure name
     * @param operation Operation name
     * @param time Execution time
     * @param complexity Complexity class
     */
    public void addBenchmarkResult(
            String structure,
            String operation,
            long time,
            String complexity) {

        addRow(
                structure,
                operation,
                String.valueOf(time),
                complexity
        );
    }

    /**
     * Display comparison table
     */
    public void printComparisonTable() {

        setHeaders(
                "Data Structure",
                "Search",
                "Insert",
                "Update",
                "Range Query"
        );

        printTable();
    }

    /**
     * Display complexity summary table
     */
    public void printComplexitySummary() {

        setHeaders(
                "Structure",
                "Best Case",
                "Average Case",
                "Worst Case"
        );

        printTable();
    }

    /**
     * Demo method
     */
    public void runDemo() {

        System.out.println(
                "\n======================================"
        );

        System.out.println(
                "   CONSOLE TABLE FORMATTER DEMO"
        );

        System.out.println(
                "======================================"
        );

        setHeaders(
                "Algorithm",
                "Time (ns)",
                "Complexity"
        );

        addRow(
                "B-Tree Search",
                "1200",
                "O(log n)"
        );

        addRow(
                "Segment Tree Query",
                "800",
                "O(log n)"
        );

        addRow(
                "Fenwick Tree Update",
                "500",
                "O(log n)"
        );

        printTable();

        System.out.println(
                "======================================"
        );
    }
}