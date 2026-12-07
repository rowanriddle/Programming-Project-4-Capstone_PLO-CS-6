package monopolySim;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;

/**
 * Team: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course: CS 2430 - 501
 * Project: Programming Project 4 - Fall 2026
 *
 * Starts and manages the Monopoly simulation experiments.
 *
 * Runs 10 independent simulations for each jail strategy,
 * saves results at four checkpoints, and compares the
 * final landing distributions.
 */
public class Main {

    private static final int NUMBER_OF_RUNS = 10;

    private static final int[] CHECKPOINTS = {
        1000,
        10000,
        100000,
        1000000
    };

    private static final int BOARD_SIZE = 40;

    private static double[] strategyAAverages;
    private static double[] strategyBAverages;

    /**
     * Main entry point for the Monopoly simulation.
     */
    public static void main(String[] args) throws IOException {

        System.out.println("======================================");
        System.out.println("       MONOPOLY SIMULATION");
        System.out.println("======================================");

        // Run all simulations using Strategy A.
        strategyAAverages = runStrategy(
            JailStrategy.IMMEDIATE_EXIT,
            "strategyA"
        );

        // Run all simulations using Strategy B.
        strategyBAverages = runStrategy(
            JailStrategy.TRY_FOR_DOUBLES,
            "strategyB"
        );

        // Compare the final results of both strategies.
        printComparison();

        System.out.println("\nAll simulations completed.");
        System.out.println("Results saved in the results folder.");
    }

    // --------------------------------------------------
    // STRATEGY EXECUTION
    // --------------------------------------------------

    /**
     * Runs all independent simulations for one jail strategy.
     *
     * Each run saves results at all four checkpoints.
     *
     * Returns the average landing percentage for each
     * board space at the final checkpoint.
     */
    private static double[] runStrategy(
        JailStrategy strategy,
        String folderName
    ) throws IOException {

        System.out.println("\n======================================");
        System.out.println("Running: " + strategy);
        System.out.println("======================================");

        Path outputFolder = Paths.get("results", folderName);

        Files.createDirectories(outputFolder);

        // Stores the final percentages from all 10 runs.
        double[][] allRunPercentages =
            new double[NUMBER_OF_RUNS][BOARD_SIZE];

        // Run each independent simulation.
        for (int run = 0; run < NUMBER_OF_RUNS; run++) {

            System.out.println(
                "\nSimulation " + (run + 1)
                + " of " + NUMBER_OF_RUNS
            );

            // Give each run a different random seed.
            long seed = System.nanoTime() + run * 1234567L;

            // Create a completely new simulation.
            Engine engine = new Engine(strategy, seed);

            // Get the board belonging to this simulation.
            Board board = engine.getBoard();

            // Create a CSV file for this simulation.
            String fileName = String.format(
                "%s_Run%02d.csv",
                folderName,
                run + 1
            );

            Path filePath = outputFolder.resolve(fileName);

            // Save results at each checkpoint.
            int previousCheckpoint = 0;

            try (BufferedWriter writer =
                    Files.newBufferedWriter(filePath)) {

                // CSV column headings.
                writer.write(
                    "Checkpoint,Position,Space,Type,Landing Count,Percentage"
                );

                writer.newLine();

                for (int checkpoint : CHECKPOINTS) {

                    // Only simulate the additional turns needed.
                    int additionalTurns =
                        checkpoint - previousCheckpoint;

                    // Continue running the same simulation.
                    Results results =
                        engine.runSimulation(additionalTurns);

                    // Write all 40 spaces to the CSV file.
                    writeCheckpoint(
                        writer,
                        board,
                        results,
                        checkpoint
                    );

                    previousCheckpoint = checkpoint;

                    System.out.println(
                        "Completed " + checkpoint + " turns."
                    );
                }

                // Save final percentages for comparison.
                Results finalResults = engine.getResults();

                for (int space = 0; space < BOARD_SIZE; space++) {
                    allRunPercentages[run][space] =
                        finalResults.getPercentage(space);
                }
            }

            System.out.println("Saved: " + fileName);
        }

        // Calculate the average percentage for each space.
        double[] averages = calculateAverages(allRunPercentages);

        printTopSpaces(averages, folderName);

        return averages;
    }

    // --------------------------------------------------
    // CSV OUTPUT
    // --------------------------------------------------

    /**
     * Writes landing counts and percentages for all 40
     * spaces at one simulation checkpoint.
     */
    private static void writeCheckpoint(
        BufferedWriter writer,
        Board board,
        Results results,
        int checkpoint
    ) throws IOException {

        for (int position = 0; position < BOARD_SIZE; position++) {

            Space space = board.getSpaces().get(position);

            int count = results.getLandingCount(position);

            double percentage = results.getPercentage(position);

            writer.write(
                checkpoint + ","
                + position + ","
                + space.getName() + ","
                + space.getType() + ","
                + count + ","
                + String.format(Locale.US, "%.6f", percentage)
            );

            writer.newLine();
        }
    }

    // --------------------------------------------------
    // STATISTICAL CALCULATIONS
    // --------------------------------------------------

    /**
     * Calculates the average landing percentage
     * for each board space across all 10 simulations.
     */
    private static double[] calculateAverages(
        double[][] allRunPercentages
    ) {

        double[] averages = new double[BOARD_SIZE];

        for (int space = 0; space < BOARD_SIZE; space++) {

            double total = 0.0;

            for (int run = 0; run < NUMBER_OF_RUNS; run++) {
                total += allRunPercentages[run][space];
            }

            averages[space] = total / NUMBER_OF_RUNS;
        }

        return averages;
    }

    // --------------------------------------------------
    // STRATEGY SUMMARY
    // --------------------------------------------------

    /**
     * Displays the five most frequently landed-on spaces
     * based on average percentages across all 10 runs.
     */
    private static void printTopSpaces(
        double[] averages,
        String strategyName
    ) {

        System.out.println("\nTop 5 spaces for " + strategyName + ":");

        Integer[] positions = new Integer[BOARD_SIZE];

        for (int i = 0; i < BOARD_SIZE; i++) {
            positions[i] = i;
        }

        // Sort spaces from highest percentage to lowest.
        Arrays.sort(
            positions,
            Comparator.comparingDouble(
                (Integer position) -> averages[position]
            ).reversed()
        );

        Board board = createBoardForSummary();

        System.out.printf(
            "%-6s %-28s %12s%n",
            "Rank",
            "Space",
            "Average %"
        );

        for (int i = 0; i < 5; i++) {

            int position = positions[i];

            String spaceName =
                board.getSpaces().get(position).getName();

            System.out.printf(
                "%-6d %-28s %11.4f%%%n",
                i + 1,
                spaceName,
                averages[position]
            );
        }
    }

    /**
     * Creates board information for printing summaries.
     */
    private static Board createBoardForSummary() {
        return new Board();
    }

    // --------------------------------------------------
    // STRATEGY COMPARISON
    // --------------------------------------------------

    /**
     * Compares average landing percentages between
     * Strategy A and Strategy B.
     *
     * Displays the five spaces with the largest
     * absolute percentage differences.
     */
    private static void printComparison() {

        System.out.println("\n======================================");
        System.out.println("       STRATEGY COMPARISON");
        System.out.println("======================================");

        Board board = createBoardForSummary();

        Integer[] positions = new Integer[BOARD_SIZE];

        double[] differences = new double[BOARD_SIZE];

        for (int i = 0; i < BOARD_SIZE; i++) {

            positions[i] = i;

            differences[i] = Math.abs(
                strategyAAverages[i] - strategyBAverages[i]
            );
        }

        // Sort by largest difference first.
        Arrays.sort(
            positions,
            Comparator.comparingDouble(
                (Integer position) -> differences[position]
            ).reversed()
        );

        System.out.printf(
            "%-28s %12s %12s %12s%n",
            "Space",
            "Strategy A",
            "Strategy B",
            "Difference"
        );

        for (int i = 0; i < 5; i++) {

            int position = positions[i];

            String spaceName = board.getSpaces()
                .get(position)
                .getName();

            System.out.printf(
                "%-28s %11.4f%% %11.4f%% %11.4f%%%n",
                spaceName,
                strategyAAverages[position],
                strategyBAverages[position],
                differences[position]
            );
        }

        System.out.println(
            "\nDifferences are measured in percentage points."
        );
    }
}
