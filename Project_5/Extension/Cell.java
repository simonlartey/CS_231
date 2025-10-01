/*
 * File Name:   Cell.java
 * Author:      Simon Lartey
 * Date:        10/27/24
 * Description: This class represents a single cell on a Sudoku board. Each cell stores its 
 *              position (row and column), a value (an integer between 0 and 9), and a flag indicating 
 *              if the cell's value is locked. It also provides methods for accessing and modifying 
 *              these properties, as well as drawing the cell using Java's Graphics API.
 * How to Run:  N/A - This class is used as part of the Sudoku board logic.
 */

 import java.awt.*;
 
 public class Cell {
 
     /**
      * Row index of this cell within the Sudoku grid (0-based).
      */
     private int row;
 
     /**
      * Column index of this cell within the Sudoku grid (0-based).
      */
     private int column;
 
     /**
      * The integer value stored in this cell (0 if empty).
      */
     private int value;
 
     /**
      * A flag indicating whether the cell's value is locked (part of the initial puzzle).
      */
     private boolean locked;
 
     /**
      * Constructs a new cell with a specified row, column, and value. 
      * By default, the cell is unlocked.
      *
      * @param row    The row index of the cell.
      * @param col    The column index of the cell.
      * @param value  The initial value of the cell (0 if empty).
      */
     public Cell(int row, int col, int value) {
         this.row = row;
         this.column = col;
         this.value = value;
         this.locked = false; // Cell is unlocked by default.
     }
 
     /**
      * Constructs a new cell with a specified row, column, value, and lock status.
      *
      * @param row    The row index of the cell.
      * @param col    The column index of the cell.
      * @param value  The initial value of the cell (0 if empty).
      * @param locked True if the cell is locked; false otherwise.
      */
     public Cell(int row, int col, int value, boolean locked) {
         this.row = row;
         this.column = col;
         this.value = value;
         this.locked = locked;
     }
 
     /**
      * Gets the row index of this cell.
      *
      * @return The row index.
      */
     public int getRow() {
         return row;
     }
 
     /**
      * Gets the column index of this cell.
      *
      * @return The column index.
      */
     public int getColumn() {
         return column;
     }
 
     /**
      * Gets the value stored in this cell.
      *
      * @return The value of the cell (0 if the cell is empty).
      */
     public int getValue() {
         return value;
     }
 
     /**
      * Sets a new value for this cell.
      *
      * @param newValue The new value to be assigned to the cell.
      */
     public void setValue(int newValue) {
         this.value = newValue;
     }
 
     /**
      * Checks if this cell is locked (part of the initial puzzle).
      *
      * @return True if the cell is locked; false otherwise.
      */
     public boolean isLocked() {
         return locked;
     }
 
     /**
      * Sets the lock status of this cell.
      *
      * @param lock True to lock the cell; false to unlock it.
      */
     public void setLocked(boolean lock) {
         this.locked = lock;
     }
 
     /**
      * Provides a string representation of the cell, showing its value.
      *
      * @return A string containing the cell's value.
      */
     public String toString() {
         return "" + value; // Convert the integer value to a string.
     }
 
     /**
      * Draws the cell on the screen using Java's Graphics API.
      * The cell's value is drawn in either blue (if locked) or red (if unlocked).
      *
      * @param g     The Graphics object used for drawing.
      * @param x     The x-coordinate of the cell's position on the screen.
      * @param y     The y-coordinate of the cell's position on the screen.
      * @param scale The scale factor for the size of the cell.
      */
     public void draw(Graphics g, int x, int y, int scale) {
         // Convert the cell's integer value to a character.
         char toDraw = (char) ((int) '0' + getValue());
         
         // Set the color: blue if locked, red if unlocked.
         g.setColor(isLocked() ? Color.BLUE : Color.RED);
         
         // Draw the character representing the cell's value.
         g.drawChars(new char[]{toDraw}, 0, 1, x, y);
     }
 }
 