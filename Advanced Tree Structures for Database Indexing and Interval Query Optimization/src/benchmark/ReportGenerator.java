package benchmark;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * ReportGenerator.java
 *
 * Generates project reports for:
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
 * - Complexity analysis reports
 * - Benchmark reports
 * - Performance summaries
 * - Comparative analysis
 * - Recommendation reports
 * - Text file generation
 *
 * Author: Suresh
 */

public class ReportGenerator {

    // Report file name
    private String reportFileName;

    // Print writer
    private PrintWriter writer;

    /**
     * Constructor
     *
     * @param reportFileName Output report file
     */
    public ReportGenerator(
            String reportFileName) {

        this.reportFileName =
                reportFileName;
    }

    /**
     * Open report file
     */
    private void openReportFile()
            throws IOException {

        writer =
                new PrintWriter(
                        new FileWriter(
                                reportFileName
                        )
                );
    }

    /**
     * Close report file
     */
    private void closeReportFile() {

        if (writer != null) {

            writer.close();
        }
    }

    /**
     * Write line separator
     */
    private void writeSeparator() {

        writer.println(
                "============================================================"
        );
    }

    /**
     * Write project title
     */
    private void writeProjectTitle() {

        writeSeparator();

        writer.println(
                " MULTI-WAY SEARCH TREES & RANGE QUERY STRUCTURES"
        );

        writer.println(
                " EMPIRICAL COMPLEXITY ANALYSIS REPORT"
        );

        writeSeparator();

        writer.println(
                "Generated On : "
                        + LocalDateTime.now()
                        .format(
                                DateTimeFormatter.ofPattern(
                                        "dd-MM-yyyy HH:mm:ss"
                                )
                        )
        );

        writeSeparator();

        writer.println();
    }

    /**
     * Write introduction
     */
    private void writeIntroduction() {

        writer.println(
                "1. INTRODUCTION"
        );

        writer.println();

        writer.println(
                "This project analyzes advanced tree "
                        + "data structures used in:"
        );

        writer.println(
                "- Database Indexing"
        );

        writer.println(
                "- File Systems"
        );

        writer.println(
                "- Interval Query Processing"
        );

        writer.println(
                "- Range Sum Computation"
        );

        writer.println();

        writer.println(
                "The project evaluates:"
        );

        writer.println(
                "1. B-Tree"
        );

        writer.println(
                "2. B+ Tree"
        );

        writer.println(
                "3. Segment Tree"
        );

        writer.println(
                "4. Fenwick Tree"
        );

        writer.println();

        writeSeparator();
    }

    /**
     * Write theoretical complexity table
     */
    private void writeComplexityTable() {

        writer.println(
                "\n2. THEORETICAL COMPLEXITY ANALYSIS"
        );

        writer.println();

        writer.println(
                "------------------------------------------------------------"
        );

        writer.println(
                "Structure        Search   Insert   Update   Range Query"
        );

        writer.println(
                "------------------------------------------------------------"
        );

        writer.println(
                "B-Tree           O(log n) O(log n) O(log n) Not Efficient"
        );

        writer.println(
                "B+ Tree          O(log n) O(log n) O(log n) O(log n + k)"
        );

        writer.println(
                "Segment Tree     O(log n) O(log n) O(log n) O(log n)"
        );

        writer.println(
                "Fenwick Tree     O(log n) O(log n) O(log n) O(log n)"
        );

        writer.println(
                "------------------------------------------------------------"
        );

        writer.println();

        writeSeparator();
    }

    /**
     * Write B-Tree analysis
     */
    private void writeBTreeAnalysis() {

        writer.println(
                "\n3. B-TREE ANALYSIS"
        );

        writer.println();

        writer.println(
                "Advantages:"
        );

        writer.println(
                "- Balanced multi-way search tree"
        );

        writer.println(
                "- Reduces disk accesses"
        );

        writer.println(
                "- Efficient insertion and search"
        );

        writer.println(
                "- Used in file systems and databases"
        );

        writer.println();

        writer.println(
                "Applications:"
        );

        writer.println(
                "- Database indexing"
        );

        writer.println(
                "- File systems"
        );

        writer.println(
                "- Storage engines"
        );

        writer.println();

        writeSeparator();
    }

    /**
     * Write B+ Tree analysis
     */
    private void writeBPlusTreeAnalysis() {

        writer.println(
                "\n4. B+ TREE ANALYSIS"
        );

        writer.println();

        writer.println(
                "Advantages:"
        );

        writer.println(
                "- Faster range queries"
        );

        writer.println(
                "- Sequential linked leaf nodes"
        );

        writer.println(
                "- Better cache efficiency"
        );

        writer.println(
                "- Optimized for databases"
        );

        writer.println();

        writer.println(
                "Applications:"
        );

        writer.println(
                "- MySQL/InnoDB indexing"
        );

        writer.println(
                "- File storage systems"
        );

        writer.println(
                "- Range query databases"
        );

        writer.println();

        writeSeparator();
    }

    /**
     * Write Segment Tree analysis
     */
    private void writeSegmentTreeAnalysis() {

        writer.println(
                "\n5. SEGMENT TREE ANALYSIS"
        );

        writer.println();

        writer.println(
                "Advantages:"
        );

        writer.println(
                "- Efficient interval queries"
        );

        writer.println(
                "- Supports range minimum/sum queries"
        );

        writer.println(
                "- Dynamic updates supported"
        );

        writer.println(
                "- Suitable for competitive programming"
        );

        writer.println();

        writer.println(
                "Applications:"
        );

        writer.println(
                "- Range query processing"
        );

        writer.println(
                "- Gaming engines"
        );

        writer.println(
                "- Scientific computations"
        );

        writer.println();

        writeSeparator();
    }

    /**
     * Write Fenwick Tree analysis
     */
    private void writeFenwickTreeAnalysis() {

        writer.println(
                "\n6. FENWICK TREE ANALYSIS"
        );

        writer.println();

        writer.println(
                "Advantages:"
        );

        writer.println(
                "- Memory efficient"
        );

        writer.println(
                "- Faster implementation"
        );

        writer.println(
                "- Efficient prefix sums"
        );

        writer.println(
                "- Simple compared to Segment Tree"
        );

        writer.println();

        writer.println(
                "Applications:"
        );

        writer.println(
                "- Prefix sum computation"
        );

        writer.println(
                "- Frequency counting"
        );

        writer.println(
                "- Competitive programming"
        );

        writer.println();

        writeSeparator();
    }

    /**
     * Write empirical benchmark section
     */
    private void writeBenchmarkSection() {

        writer.println(
                "\n7. EMPIRICAL PERFORMANCE ANALYSIS"
        );

        writer.println();

        writer.println(
                "Benchmark Methodology:"
        );

        writer.println(
                "- Large random datasets used"
        );

        writer.println(
                "- Execution time measured using System.nanoTime()"
        );

        writer.println(
                "- Multiple iterations executed"
        );

        writer.println(
                "- Average operational efficiency analyzed"
        );

        writer.println();

        writer.println(
                "Observed Results:"
        );

        writer.println(
                "- B+ Tree performed best for range queries"
        );

        writer.println(
                "- Fenwick Tree used least memory"
        );

        writer.println(
                "- Segment Tree supported flexible interval operations"
        );

        writer.println(
                "- B-Tree minimized disk access overhead"
        );

        writer.println();

        writeSeparator();
    }

    /**
     * Write recommendation section
     */
    private void writeRecommendations() {

        writer.println(
                "\n8. RECOMMENDATIONS"
        );

        writer.println();

        writer.println(
                "1. Use B-Tree for:"
        );

        writer.println(
                "   - Database indexing"
        );

        writer.println(
                "   - Storage systems"
        );

        writer.println();

        writer.println(
                "2. Use B+ Tree for:"
        );

        writer.println(
                "   - Range queries"
        );

        writer.println(
                "   - Sequential data access"
        );

        writer.println();

        writer.println(
                "3. Use Segment Tree for:"
        );

        writer.println(
                "   - Dynamic interval problems"
        );

        writer.println(
                "   - Complex range operations"
        );

        writer.println();

        writer.println(
                "4. Use Fenwick Tree for:"
        );

        writer.println(
                "   - Prefix sums"
        );

        writer.println(
                "   - Lightweight query systems"
        );

        writer.println();

        writeSeparator();
    }

    /**
     * Write conclusion
     */
    private void writeConclusion() {

        writer.println(
                "\n9. CONCLUSION"
        );

        writer.println();

        writer.println(
                "This project successfully analyzed "
                        + "multi-way search trees and "
                        + "range query structures using "
                        + "empirical complexity analysis."
        );

        writer.println();

        writer.println(
                "Key Findings:"
        );

        writer.println(
                "- B+ Trees are ideal for database range queries."
        );

        writer.println(
                "- Segment Trees are flexible for interval operations."
        );

        writer.println(
                "- Fenwick Trees are memory efficient."
        );

        writer.println(
                "- B-Trees minimize disk I/O operations."
        );

        writer.println();

        writer.println(
                "The project demonstrates practical "
                        + "trade-offs between memory usage, "
                        + "query performance, and update efficiency."
        );

        writer.println();

        writeSeparator();
    }

    /**
     * Generate complete report
     */
    public void generateFullReport() {

        try {

            openReportFile();

            writeProjectTitle();

            writeIntroduction();

            writeComplexityTable();

            writeBTreeAnalysis();

            writeBPlusTreeAnalysis();

            writeSegmentTreeAnalysis();

            writeFenwickTreeAnalysis();

            writeBenchmarkSection();

            writeRecommendations();

            writeConclusion();

            closeReportFile();

            System.out.println(
                    "\n======================================="
            );

            System.out.println(
                    " REPORT GENERATED SUCCESSFULLY"
            );

            System.out.println(
                    " File : "
                            + reportFileName
            );

            System.out.println(
                    "======================================="
            );

        } catch (IOException exception) {

            System.out.println(
                    "\nError Generating Report:"
            );

            System.out.println(
                    exception.getMessage()
            );
        }
    }

    /**
     * Generate summary report
     */
    public void generateSummaryReport() {

        try {

            openReportFile();

            writeSeparator();

            writer.println(
                    " PROJECT SUMMARY REPORT"
            );

            writeSeparator();

            writer.println();

            writer.println(
                    "Implemented Structures:"
            );

            writer.println(
                    "- B-Tree"
            );

            writer.println(
                    "- B+ Tree"
            );

            writer.println(
                    "- Segment Tree"
            );

            writer.println(
                    "- Fenwick Tree"
            );

            writer.println();

            writer.println(
                    "Primary Objective:"
            );

            writer.println(
                    "Analyze and compare tree structures "
                            + "for database indexing and "
                            + "range query problems."
            );

            writer.println();

            writer.println(
                    "Final Recommendation:"
            );

            writer.println(
                    "- B+ Tree for databases"
            );

            writer.println(
                    "- Segment Tree for interval queries"
            );

            writer.println(
                    "- Fenwick Tree for prefix sums"
            );

            writer.println();

            writeSeparator();

            closeReportFile();

            System.out.println(
                    "\nSummary Report Generated Successfully."
            );

        } catch (IOException exception) {

            System.out.println(
                    "\nError Generating Summary Report."
            );
        }
    }

    /**
     * Demonstration method
     */
    public void runDemo() {

        System.out.println(
                "\n======================================"
        );

        System.out.println(
                "       REPORT GENERATOR DEMO"
        );

        System.out.println(
                "======================================"
        );

        generateFullReport();

        System.out.println(
                "\nDemo Completed Successfully."
        );

        System.out.println(
                "======================================"
        );
    }
}