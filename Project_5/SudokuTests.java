/*
 * File Name:   SudokuTests.java
 * Author:      Simon Lartey
 * Date:        10/27/24
 * Description: This file contains unit tests for the Sudoku class, ensuring its methods
 *              behave as expected. Each test verifies different aspects of the class, 
 *              such as initialization, board state, and core functionality.
 * How to Run:  Execute using the command: java -ea SudokuTests
 *              Make sure assertions are enabled by using the -ea flag.
 */

 public class SudokuTests {
    
    /**
     * Runs a series of tests on the Sudoku class to validate its behavior.
     */
    public static void sudokuTests() {
        
        // Test case 1: Constructor Sudoku(int numLocked)
        {
            // Setup: Create a Sudoku object with 15 locked cells.
            Sudoku sudoku = new Sudoku(15);

            // Verification: Print the initialized board for visual inspection.
            System.out.println(sudoku.getBoard());

            // Assertions: Ensure the board is properly initialized and has the correct number of locked cells.
            assert sudoku.getBoard() != null : "Error: Board should not be null (Sudoku constructor).";
            assert sudoku.getBoard().numLocked() == 15 : "Error: Incorrect number of locked cells (Sudoku constructor).";
        }

        // Test case 2: Method findNextValue(Cell cell)
        {
            // Setup: Create a Sudoku object and load a predefined board from a text file.
            Sudoku sudoku = new Sudoku(7);
            sudoku.setBoard(new Board("./src/project_5/lab_5/data/board2.txt"));

            // Verification: Print the loaded board to confirm correct setup.
            System.out.println(sudoku.getBoard());

            // Assertions: Verify that the next valid value for specific cells is correctly identified.
            assert sudoku.findNextValue(sudoku.getBoard().get(0, 1)) == 3 : "Error: Incorrect next value (findNextValue).";
            assert sudoku.findNextValue(sudoku.getBoard().get(1, 2)) == 5 : "Error: Incorrect next value (findNextValue).";
        }

        // Test case 3: Method findNextCell()
        {
            // Setup: Create a Sudoku object and load the same predefined board.
            Sudoku sudoku = new Sudoku(7);
            sudoku.setBoard(new Board("./src/project_5/lab_5/data/board2.txt"));

            // Verification: Print the board to verify that it is correctly initialized.
            System.out.println(sudoku.getBoard());

            // Assertions: Check that findNextCell() returns the expected cell based on the board's state.
            Cell nextCell = sudoku.findNextCell();
            assert nextCell.getRow() == 0 : "Error: Incorrect row for next cell (findNextCell).";
            assert nextCell.getColumn() == 0 : "Error: Incorrect column for next cell (findNextCell).";
            assert nextCell.getValue() == 1 : "Error: Incorrect value for next cell (findNextCell).";

            // Verify the second call to findNextCell().
            nextCell = sudoku.findNextCell();
            assert nextCell.getRow() == 0 : "Error: Incorrect row for next cell (findNextCell).";
            assert nextCell.getColumn() == 2 : "Error: Incorrect column for next cell (findNextCell).";
            assert nextCell.getValue() == 3 : "Error: Incorrect value for next cell (findNextCell).";
        }

        // Indicate that all tests have successfully completed.
        System.out.println("*** All Sudoku class tests completed successfully! ***");
    }

    /**
     * The main entry point of the program.
     *
     * @param args Command-line arguments passed to the program (not used in this implementation).
     */
    public static void main(String[] args) {
        sudokuTests(); // Run all defined tests.
    }
}
