package main;

import benchmark.BenchmarkRunner;
import benchmark.ReportGenerator;
import java.io.File;
import java.io.PrintStream;
import utils.ConsoleTableFormatter;
import utils.ExecutionTimer;
import utils.InputValidator;
import utils.MemoryUsageTracker;
import utils.RandomDataGenerator;

/**
 * Main.java
 *
 * Entry point for:
 * Multi-Way Search Trees & Range Query Analysis System
 */

public class Main {

    public static void main(String[] args) {

        try {
            // ==========================================
            // REDIRECT ALL OUTPUT TO FILE
            // ==========================================
            PrintStream fileOut = new PrintStream(new File("output.txt"));
            System.setOut(fileOut);

        } catch (Exception e) {
            System.out.println("Failed to redirect output to file.");
        }

        System.out.println("\n########################################################");
        System.out.println("  MULTI-WAY TREES & RANGE QUERY ANALYSIS SYSTEM");
        System.out.println("########################################################");

        // Utilities demo
        runUtilityChecks();

        // Benchmarks
        runBenchmarks();

        // Reports
        generateReports();

        System.out.println("\n########################################################");
        System.out.println("             SYSTEM EXECUTION COMPLETED");
        System.out.println("########################################################");
    }

    /**
     * Utility checks
     */
    private static void runUtilityChecks() {

        System.out.println("\n[1] INITIALIZING UTILITIES...");

        new InputValidator().runDemo();
        new RandomDataGenerator().runDemo();
        new ExecutionTimer().runDemo();
        new MemoryUsageTracker().runDemo();
        new ConsoleTableFormatter().runDemo();
    }

    /**
     * Benchmark execution
     */
    private static void runBenchmarks() {

        System.out.println("\n[2] RUNNING BENCHMARK SYSTEM...");

        BenchmarkRunner runner = new BenchmarkRunner();

        runner.runAllBenchmarks();
        runner.runDemonstrationMode();
    }

    /**
     * Report generation
     */
    private static void generateReports() {

        System.out.println("\n[3] GENERATING REPORTS...");

        ReportGenerator generator =
                new ReportGenerator("analysis_report.txt");

        generator.generateFullReport();
        generator.generateSummaryReport();
        generator.runDemo();
    }
}