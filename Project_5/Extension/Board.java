/*
File Name:   Board.java
Author:      Simon Lartey
Date:        10/27/24
 * Description: This class represents a 9x9 Sudoku board. It provides functionality for initializing, 
 *              manipulating, and validating Sudoku cells. It can read board values from a text file, 
 *              randomly generate a solvable board, and visually display the board using Java's Graphics API.
 * How to Run:  Compile using `javac Board.java` and run with `java Board <filename>`.
 */


import java.awt.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;

public class Board {
   /**
     * 2D array representing the cells of the Sudoku board.
     */
    private Cell[][] board;

    /**
     * The constant size of the board (9x9 grid).
     */
    public static final int size = 9;

    /**
     * Boolean indicating whether the puzzle has been successfully solved.
     */
    private Boolean finished;

    /**
     * Default constructor that initializes an empty 9x9 board with all cells set to 0 (empty).
     */
    public Board() {
        board = new Cell[size][size];   // Create the 9x9 grid.
        finished = false;               // Initialize the board as unsolved.

        // Populate the board with new Cell objects.
        for (int row = 0; row < 9; row++)
            for (int column = 0; column < 9; column++)
                board[row][column] = new Cell(row, column, 0);
    }

     /**
     * Constructor that creates a Sudoku board from a text file.
     * @param filename The name of the text file containing initial cell values.
     */

    public Board(String filename) {
        this();
        read(filename);
    }

    /**
     * Constructor that initializes a board with a specified number of locked cells. 
     * Random values are assigned to these cells, ensuring all are valid according to Sudoku rules.
     * @param numLocked The number of cells to lock with random valid values.
     */
    public Board(int numLocked) {
        this();     // Initialize an empty board.
        Random randomGenerator = new Random();

        // Keep adding locked cells until the specified number is reached.
        while (numLocked() < numLocked) {
            int row = randomGenerator.nextInt(0, 9);
            int column = randomGenerator.nextInt(0, 9);
            int value = randomGenerator.nextInt(1, 10);
            
            // Only assign the value if it is valid at the given position.
            if (validValue(row, column, value))
                board[row][column] = new Cell(row, column, value, true);
        }
    }

    
    /**
     * @return The number of columns on the board (always 9).
     */
    public int getCols() {
        return size;
    }

   /**
     * @return The number of rows on the board (always 9).
     */
    public int getRows() {
        return size;
    }

    /**
     * Retrieves the cell at the specified row and column.
     * @param row The row index of the cell.
     * @param col The column index of the cell.
     * @return The Cell object at the given row and column.
     */
    public Cell get(int row, int col) {
        return board[row][col];
    }

    /**
     * Checks whether the cell at the specified position is locked (i.e., part of the initial puzzle).
     *
     * @param row The row index.
     * @param column The column index.
     * @return True if the cell is locked, false otherwise.
     */
    public boolean isLocked(int row, int column) {
        return board[row][column].isLocked();
    }

    /**
     * Counts the number of locked cells on the board.
     *
     * @return The number of locked cells.
     */
    public int numLocked() {
        int counter = 0;
        for (int row = 0; row < getRows(); row++) {
            for (int column = 0; column < getCols(); column++) {
                if (isLocked(row, column))
                    counter++;
            }
        }
        return counter;
    }

    /**
     * Gets the value of the cell at the specified row and column.
     *
     * @param row The row index.
     * @param column The column index.
     * @return The value stored in the cell.
     */
    public int value(int row, int column) {
        return board[row][column].getValue();
    }

   /**
     * Sets the value of a specific cell on the board.
     *
     * @param row The row index.
     * @param col The column index.
     * @param value The new value to assign to the cell.
     */
    public void set(int row, int col, int value) {
        board[row][col].setValue(value);
    }

    /**
     * Updates the value and lock status of a specific cell.
     *
     * @param row The row index.
     * @param col The column index.
     * @param value The new value for the cell.
     * @param locked Whether the cell should be locked.
     */
    public void set(int row, int col, int value, boolean locked) {
        set(row, col, value);   // Update the value.
        board[row][col].setLocked(locked);  // Update the lock status.
    }

   /**
     * Marks the board as finished.
     * @param finished True if the board is solved, false otherwise.
     */
    public void setFinished(boolean finished){
        this.finished = finished;
    }

    /**
     * Reads and populates the board from a text file.
     * @param filename The path to the text file.
     * @return True if the file was read successfully, false otherwise.
     */
    public boolean read(String filename) {
        try {
           
            FileReader fr = new FileReader(filename);
            
            BufferedReader br = new BufferedReader(fr);

            
            String line = br.readLine();
            

            int row = 0;
            while (line != null) {
                
                System.out.println(line);
                
                String[] arr = line.split("[ ]+");  
             
                System.out.println("the first item in arr: " + arr[0] + ", the second item in arr: " + arr[1]);
                // print the size of the String array 
                System.out.println(arr.length);
                // use the line to set various Cells of this Board accordingly

                for (int column = 0; column < getCols(); column++) {
                    board[row][column].setValue(Integer.parseInt(arr[column]));
                }

                // assign to line the result of calling the readLine method of your BufferedReader object.
                line = br.readLine();

                // move to next row on board
                row++;
            }

            
            br.close(); // close the reader
            return true;
        } catch (FileNotFoundException ex) {
            System.out.println("Board.read():: unable to open file " + filename);
        } catch (IOException ex) {
            System.out.println("Board.read():: error reading file " + filename);
        }

        return false;
    }

    /**
     * @return A String representing the board.
     */
    public String toString() {
        String result = "";
        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                if ((column) % 3 == 0)
                    result += "   ";
                result += " " + board[row][column];
            }
            if ((row + 1) % 3 == 0)
                result += "\n";
            result += "\n";
        }
        return result;
    }

    /**
     * Checks if a given value is valid at a specific position on the board.
     *
     * @param row The row index.
     * @param column The column index.
     * @param value The value to validate.
     * @return True if the value is valid, false otherwise.
     */
    public boolean validValue(int row, int column, int value) {
        if (value < 1 || value > 9)
            return false;

        // check rows
        for (int c = 0; c < getCols(); c++) {
            if (value(row, c) == value && c != column)
                return false;
        }

        // check columns
        for (int r = 0; r < getRows(); r++) {
            if (value(r, column) == value && r != row)
                return false;
        }

        // checking local 3x3 grid
        for (int r = (row / 3) * 3; r < ((row / 3) * 3) + 3; r++) {
            for (int c = (column / 3) * 3; c < ((column / 3) * 3) + 3; c++) {
                if (value(r, c) == value && (r != row || c != column))
                    return false;
            }
        }

        return true;
    }

  /**
     * Checks if the entire board is solved correctly.
     *
     * @return True if the solution is valid, false otherwise.
     */
    public boolean validSolution() {
        for (int row = 0; row < getRows(); row++) {
            for (int column = 0; column < getCols(); column++) {
                if (value(row, column) == 0)
                    return false;
                if (!validValue(row, column, value(row, column)))
                    return false;
            }
        }

        return true;
    }

   /**
     * Visualizes the board using Java's Graphics API.
     *
     * @param g The Graphics object for drawing.
     * @param scale The scale factor for the visualization.
     */
    public void draw(Graphics g, int scale){
        for(int i = 0; i<getRows(); i++){
            for(int j = 0; j<getCols(); j++){
                get(i, j).draw(g, j*scale+5, i*scale+10, scale);
            }
        } if(finished){
            if(validSolution()){
                g.setColor(new Color(0, 127, 0));
                g.drawChars("Hurray!".toCharArray(), 0, "Hurray!".length(), scale*3+5, scale*10+10);
            } else {
                g.setColor(new Color(127, 0, 0));
                g.drawChars("No solution!".toCharArray(), 0, "No Solution!".length(), scale*3+5, scale*10+10);
            }
        }
    }

    /**
     * Creates a new Sudoku board based on values read from a text file and prints the resulting board values.
     * @param args An array of strings denoting command-line arguments passed to the program.
     */
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.out.println("Usage: java Board filename\n\tCreates a new Sudoku board based on values read from a text file whose path is specified by filename.");
            throw new Exception("Error: Filename must be specified!");
        }
        String filename = args[0];

        Board board = new Board(filename);
        System.out.println(board);
    }
}
