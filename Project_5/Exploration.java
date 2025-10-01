/*
File Name:   Exploration.java
Author:      Simon Lartey
Date:        10/29/24
Description: Exploration of how the number of initial values impacts solvability and solving time for Sudoku.
How to Run:  java Exploration
*/

import java.util.LinkedList;

public class Exploration {

    /**
     * Custom subclass of Sudoku to introduce an iteration limit for solving.
     */
    private static class LimitedSudoku extends Sudoku {
        /**
         * Constructor for LimitedSudoku that passes initial values to the parent constructor.
         * 
         * @param numFilled The number of initial values to place on the board.
         */
        public LimitedSudoku(int numFilled) {
            super(numFilled);
        }

        /**
         * Adds a timeout mechanism to the Sudoku solver using a maximum iteration limit.
         *
         * @param delay         The delay between steps (in milliseconds).
         * @param maxIterations The maximum number of iterations allowed.
         * @return `true` if the board is solved within the iteration limit, `false` otherwise.
         */
        public boolean solveWithLimit(int delay, int maxIterations) throws Exception {
            LinkedList<Cell> solution = new LinkedList<>();
            int numUnspecifiedCells = 81 - getBoard().numLocked();
            int iterations = 0;

            long startTime = System.nanoTime();  // Start timing

            while (solution.size() < numUnspecifiedCells) {
                if (delay > 0) Thread.sleep(delay);
                if (ld != null) ld.repaint();

                // Timeout check
                if (iterations++ >= maxIterations) {
                    return false;
                }

                Cell next = findNextCell();
                while (next == null && !solution.isEmpty()) {
                    Cell current = solution.pop();
                    current.setValue(findNextValue(current));
                    if (current.getValue() != 0) next = current;
                }

                if (next == null) return false;
                solution.push(next);
            }

            getBoard().setFinished(true);
            return true;
        }
    }

    /**
     * Runs experiments to explore the impact of initial values on solving time and success.
     *
     * @param minInitialValues Minimum number of initial values to test.
     * @param maxInitialValues Maximum number of initial values to test.
     * @param runsPerCase Number of runs to perform for each configuration.
     * @param maxIterations Maximum number of iterations allowed for a solution attempt.
     * @throws Exception If an error occurs during the experiment.
     */
    public static void runExperiment(int minInitialValues, int maxInitialValues, 
                                     int runsPerCase, int maxIterations) throws Exception {
        // Print the table header with aligned columns
        System.out.printf("%-15s | %-6s | %-9s | %-14s%n", 
                          "Initial Values", "Solved", "Timed Out", "Avg Time (ms)");
        System.out.println("-----------------------------------------------------------");

        for (int initialValues = minInitialValues; initialValues <= maxInitialValues; initialValues += 5) {
            int solved = 0;
            int timedOut = 0;
            long totalTime = 0;

            // Run multiple simulations for each configuration
            for (int i = 0; i < runsPerCase; i++) {
                LimitedSudoku sudoku = new LimitedSudoku(initialValues);
                long startTime = System.nanoTime();
                boolean result = sudoku.solveWithLimit(0, maxIterations);  // No delay for speed.
                long endTime = System.nanoTime();

                long duration = (endTime - startTime) / 1_000_000;  // Convert to milliseconds
                totalTime += duration;

                if (result) solved++;
                else timedOut++;
            }

            // Calculate average solving time
            double avgTime = (double) totalTime / runsPerCase;

            // Print the results for this configuration with aligned columns
            System.out.printf("%-15d | %-6d | %-9d | %-14.2f%n", 
                              initialValues, solved, timedOut, avgTime);
        }
    }

    /**
     * Main method to execute the exploration.
     * 
     * @param args Command-line arguments.
     * @throws Exception If an error occurs during the experiment.
     */
    public static void main(String[] args) throws Exception {
        int minInitialValues = 0;
        int maxInitialValues = 40;
        int runsPerCase = 5;
        int maxIterations = 5000;

        runExperiment(minInitialValues, maxInitialValues, runsPerCase, maxIterations);
    }
}
