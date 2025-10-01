/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This class represents a single Cell in a Maze, encapsulating its 
 *              properties such as type (FREE or OBSTACLE), position, and state 
 *              (visited or not). It includes methods for path visualization, 
 *              state management, and rendering.
 * 
 * How to run: N/A
 */

import java.awt.Color;
import java.awt.Graphics;

public class Cell {
    /**
     * The row and column indices of this Cell.
     */
    private int row, col;

    /**
     * Tracks whether this Cell has been visited.
     */
    private boolean visited;

    /**
     * The previous Cell that led to the discovery of this Cell during exploration.
     */
    private Cell prev;

    /**
     * The type of this Cell (either FREE or OBSTACLE).
     */
    private CellType type;

    /**
     * Constructs a Cell with the specified row, column, and type.
     * Initializes `prev` to null and `visited` to false.
     * 
     * @param r    the row of the Cell.
     * @param c    the column of the Cell.
     * @param type the type of the Cell (FREE or OBSTACLE).
     */
    public Cell(int r, int c, CellType type) {
        row = r;
        col = c;
        this.type = type;
        this.prev = null;
        this.visited = false; // Initialize visited to false.
    }

    /**
     * Sets the previous Cell that led to the discovery of this Cell.
     * Also marks this Cell as visited.
     * 
     * @param prev the previous Cell.
     */
    public void setPrev(Cell prev) {
        this.prev = prev;
        this.visited = true; // Mark as visited when prev is set.
    }

    /**
     * Returns the previous Cell that led to the discovery of this Cell.
     * 
     * @return the previous Cell.
     */
    public Cell getPrev() {
        return prev;
    }

    /**
     * Resets this Cell to its initial state by setting the previous Cell to null
     * and marking it as not visited.
     */
    public void reset() {
        this.prev = null;
        this.visited = false; // Reset visited to false.
    }

    /**
     * Returns the type of this Cell (FREE or OBSTACLE).
     * 
     * @return the type of this Cell.
     */
    public CellType getType() {
        return type;
    }

    /**
     * Returns whether this Cell has been visited.
     * 
     * @return true if visited, false otherwise.
     */
    public boolean visited() {
        return visited;
    }

    /**
     * Returns the row index of this Cell.
     * 
     * @return the row index.
     */
    public int getRow() {
        return row;
    }

    /**
     * Returns the column index of this Cell.
     * 
     * @return the column index.
     */
    public int getCol() {
        return col;
    }

    /**
     * Checks if this Cell is equal to another object. Two Cells are considered equal
     * if they have the same row, column, and type.
     * 
     * @param o the object to compare with.
     * @return true if the Cells are equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Cell))
            return false;
        Cell c = (Cell) o;
        return row == c.row && col == c.col && type == c.type;
    }

    /**
     * Returns a string representation of this Cell.
     * 
     * @return a string in the format "(row, col, type)".
     */
    @Override
    public String toString() {
        return "(" + row + ", " + col + ", " + type + ")";
    }

    /**
     * Draws this Cell on the given Graphics object based on its type and state.
     * 
     * - FREE Cells are drawn yellow if visited, otherwise gray.
     * - OBSTACLE Cells are drawn black.
     * 
     * @param g     the Graphics object to draw on.
     * @param scale the size of the Cell in pixels.
     */
    public void drawType(Graphics g, int scale) {
        g.setColor(Color.BLACK);
        g.drawRect(getCol() * scale, getRow() * scale, scale, scale);
        switch (getType()) {
            case FREE:
                draw(g, scale, visited ? Color.YELLOW : Color.GRAY); // Use visited field for color
                break;
            case OBSTACLE:
                draw(g, scale, Color.BLACK);
                break;
        }
    }

    /**
     * Recursively draws lines from this Cell to its neighbors that were revealed
     * during exploration.
     * 
     * @param maze  the Maze containing this Cell.
     * @param g     the Graphics object to draw on.
     * @param scale the size of the Cell in pixels.
     * @param c     the color of the lines.
     */
    public void drawAllPrevs(Maze maze, Graphics g, int scale, Color c) {
        g.setColor(c);
        for (Cell neighbor : maze.getNeighbors(this)) {
            if (neighbor.getPrev() == this) {
                g.drawLine(getCol() * scale + scale / 2, getRow() * scale + scale / 2,
                        neighbor.getCol() * scale + scale / 2, neighbor.getRow() * scale + scale / 2);
                neighbor.drawAllPrevs(maze, g, scale, c);
            }
        }
    }

    /**
     * Recursively draws a path from this Cell to the root of the path by following
     * the previous Cells.
     * 
     * @param g     the Graphics object to draw on.
     * @param scale the size of the Cell in pixels.
     * @param c     the color of the path.
     */
    public void drawPrevPath(Graphics g, int scale, Color c) {
        g.setColor(c);
        if (getPrev() != null && getPrev() != this) {
            g.drawLine(getCol() * scale + scale / 2, getRow() * scale + scale / 2,
                    getPrev().getCol() * scale + scale / 2, getPrev().getRow() * scale + scale / 2);
            getPrev().drawPrevPath(g, scale, c);
        }
    }

    /**
     * Draws this Cell on the given Graphics object with the specified color.
     * 
     * @param g     the Graphics object to draw on.
     * @param scale the size of the Cell in pixels.
     * @param c     the color to draw the Cell.
     */
    public void draw(Graphics g, int scale, Color c) {
        g.setColor(c);
        g.fillRect(getCol() * scale + 2, getRow() * scale + 2, scale - 4, scale - 3);
    }
}
