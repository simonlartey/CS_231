/*
File Name:   Extension.java
Author:      Simon Lartey
Date:        10/30/24

Description: Comparison between original and adaptive Sudoku solvers with optimized 
             strategy switching. The adaptive solver dynamically switches between 
             MRV (Minimum Remaining Values) and LCV (Least Constraining Value) 
             strategies based on progress made in solving the puzzle. It also introduces 
             a timeout mechanism to handle unsolvable or time-intensive puzzles.

How to Run:  java Extension
*/

import java.util.LinkedList;

public class Extension {

    /**
     * Custom subclass of Sudoku with adaptive strategy switching and timeout handling.
     * This class extends the base Sudoku class to switch between different strategies 
     * depending on the puzzle's progress, enhancing the efficiency of solving harder puzzles.
     */
    private static class AdaptiveSudoku extends Sudoku {
        private boolean useMRV = true;         // Tracks whether the solver is using the MRV strategy.
        private int strategySwitches = 0;        // Counts the number of times the strategy has switched.


        // Constructor: Initializes an AdaptiveSudoku puzzle with the given number of filled cells.
        public AdaptiveSudoku(int numFilled) {
            super(numFilled);                  // Call the superclass constructor to set up the board.
        }

       
        /**
         * Switches the strategy between MRV and LCV if no progress was made in the last iteration.
         * @param progressMade Indicates if any cell was successfully filled in the last iteration.
         */
        private void switchStrategy(boolean progressMade) {
            if (!progressMade) {          // Only switch strategy if no progress was made.
                useMRV = !useMRV;          // Toggle between MRV and LCV strategies.
                strategySwitches++;        // Increment the strategy switch counter.
            }
        }

        
        
        /**
         * Finds the next cell to fill using the MRV (Minimum Remaining Values) strategy.
         * This strategy selects the cell with the fewest valid options to reduce branching.
         * @return The cell with the minimum remaining valid values.
         */
        private Cell findNextCellMRV() {
            Cell bestCell = null;
            int minOptions = Integer.MAX_VALUE;        // Start with the highest possible value.

            for (int row = 0; row < getBoard().getRows(); row++) {
                for (int col = 0; col < getBoard().getCols(); col++) {
                    Cell current = getBoard().get(row, col);
                    if (current.getValue() == 0) {                         // Only consider empty cells.
                        int options = countValidValues(current);            // Count valid values.
                        if (options < minOptions) {                         // Update if a cell with fewer options is found.
                            minOptions = options;
                            bestCell = current;
                        }
                    }
                }
            }
            return bestCell;      // Return the best cell found.
        }

        /**
         * Finds the next available empty cell using the LCV (Least Constraining Value) fallback strategy.
         * This strategy simply returns the first empty cell found.
         * @return The next available empty cell.
         */
        private Cell findNextCellLCV() {
            for (int row = 0; row < getBoard().getRows(); row++) {
                for (int col = 0; col < getBoard().getCols(); col++) {
                    if (getBoard().get(row, col).getValue() == 0) {     // Return the first empty cell found.
                        return getBoard().get(row, col);
                    }
                }
            }
            return null;   // Return null if no empty cell is found.
        }

       
        

        /**
         * Counts the number of valid values for a given cell based on Sudoku rules.
         * @param cell The cell for which to count valid values.
         * @return The number of valid values for the given cell.
         */
        private int countValidValues(Cell cell) {
            int validCount = 0;
            for (int value = 1; value <= 9; value++) {
                if (getBoard().validValue(cell.getRow(), cell.getColumn(), value)) {
                    validCount++;       // Increment if the value is valid for the cell.
                }
            }
            return validCount;         // Return the count of valid values.
        }

       
        

        /**
         * Adaptive method to find the next cell, switching strategy if necessary.
         * @param progressMade Indicates whether any progress was made in the last iteration.
         * @return The next cell to be filled.
         */
        private Cell findNextCellAdaptive(boolean progressMade) {
            switchStrategy(progressMade);        // Switch strategy if needed.
            return useMRV ? findNextCellMRV() : findNextCellLCV();   // Use the appropriate strategy.
        }

        
        
         /**
         * Solves the Sudoku puzzle with adaptive strategy switching and a timeout mechanism.
         * @param delay The delay between iterations (in milliseconds).
         * @param maxIterations The maximum number of iterations allowed.
         * @return True if the puzzle is solved, false if it times out or no solution is found.
         * @throws Exception If interrupted during the solve process.
         */
        public boolean solveWithAdaptiveStrategy(int delay, int maxIterations) throws Exception {
            LinkedList<Cell> solution = new LinkedList<>();
            int numUnspecifiedCells = 81 - getBoard().numLocked();  // Calculate number of cells to fill.
            int iterations = 0;         // Track the number of iterations.


            while (solution.size() < numUnspecifiedCells) {
                if (delay > 0) Thread.sleep(delay);  // Introduce delay if specified.
                if (ld != null) ld.repaint();       // Repaint the display if available.

                if (iterations++ >= maxIterations) {
                    return false;  // Timeout reached, return false.
                }

                boolean progressMade = false;    // Track progress in this iteration.
                Cell next = findNextCellAdaptive(progressMade);    // Get the next cell to fill.

                while (next == null && !solution.isEmpty()) {      // Backtrack if no valid next cell found.
                    Cell current = solution.pop();                // Pop the last filled cell.
                    current.setValue(findNextValue(current));       // Try the next value.
                    if (current.getValue() != 0) {                 // If successful, proceed.
                        next = current;
                        progressMade = true;
                    }
                }

                if (next == null) return false;  // No solution possible, return false.
                solution.push(next);             // Push the next cell onto the solution stack.
            }

            getBoard().setFinished(true);  // Mark the board as finished.
            return true;                            // Return true if solved.
        }




         /**
         * Getter for the number of strategy switches during the solving process.
         * @return The number of strategy switches.
         */
        public int getStrategySwitches() {
            return strategySwitches;
        }
    }

     /**
     * Runs experiments to compare the performance of the original and adaptive Sudoku solvers.
     * @param minInitialValues Minimum number of initial values to try.
     * @param maxInitialValues Maximum number of initial values to try.
     * @param runsPerCase Number of runs for each case.
     * @param maxIterations Maximum iterations allowed for each solver.
     * @throws Exception If interrupted during execution.
     */
    public static void runExperiment(int minInitialValues, int maxInitialValues, 
                                     int runsPerCase, int maxIterations) throws Exception {
        System.out.printf("%-15s | %-20s | %-20s%n", 
                          "Initial Values", "Original Solver (Solved/Timeout)", 
                          "Adaptive Solver (Solved/Timeout/Switches)");
        System.out.println("---------------------------------------------------------------------");

        for (int initialValues = minInitialValues; initialValues <= maxInitialValues; initialValues += 5) {
            int originalSolved = 0, originalTimedOut = 0;
            int adaptiveSolved = 0, adaptiveTimedOut = 0;
            int totalSwitches = 0;

            for (int i = 0; i < runsPerCase; i++) {
                // Original Solver
                Sudoku originalSudoku = new Sudoku(initialValues);
                boolean originalResult = originalSudoku.solve(0);

                if (originalResult) originalSolved++;
                else originalTimedOut++;

                // Adaptive Solver
                AdaptiveSudoku adaptiveSudoku = new AdaptiveSudoku(initialValues);
                boolean adaptiveResult = adaptiveSudoku.solveWithAdaptiveStrategy(0, maxIterations);

                if (adaptiveResult) {
                    adaptiveSolved++;
                    totalSwitches += adaptiveSudoku.getStrategySwitches();
                } else {
                    adaptiveTimedOut++;
                }
            }

            System.out.printf("%-15d | %-20s | %-20s%n", 
                              initialValues, 
                              originalSolved + "/" + originalTimedOut, 
                              adaptiveSolved + "/" + adaptiveTimedOut + "/" + totalSwitches);
        }
    }




      /**
     * Main method to initiate the experiment.
     * @param args Command-line arguments (not used).
     * @throws Exception If interrupted during execution.
     */
    public static void main(String[] args) throws Exception {
        int minInitialValues = 0;
        int maxInitialValues = 40;
        int runsPerCase = 5;
        int maxIterations = 5000;

        runExperiment(minInitialValues, maxInitialValues, runsPerCase, maxIterations);
    }
}
