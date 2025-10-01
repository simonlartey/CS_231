/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This class represents a 2D maze environment for pathfinding algorithms. 
 *              It includes functionality for generating mazes with adjustable obstacle densities, 
 *              selecting random start and target cells, and retrieving neighboring cells. 
 *              The Maze class is essential for evaluating various search algorithms.
 * 
 * How to run: N/A
 */

import java.awt.Graphics;
import java.util.Iterator;
import java.util.Random;

public class Maze implements Iterable<Cell> {

    /**
     * An iterator which iterates through all the Cells in the Maze row by row and
     * column by column.
     */
    public Iterator<Cell> iterator() {
        return new Iterator<Cell>() {
            int r, c;

            public boolean hasNext() {
                return r < getRows();
            }

            public Cell next() {
                Cell next = get(r, c);
                c++;
                if (c == getCols()) {
                    r++;
                    c = 0;
                }
                return next;
            }
        };
    }

    /**
     * The number of rows and columns in this Maze.
     */
    private int rows, cols;

    /**
     * The density of this Maze. Each Cell independently has probability
     * {@code density} of being an OBSTACLE.
     */
    private double density;

    /**
     * The 2-D array of Cells making up this Maze.
     */
    private Cell[][] landscape;

    /**
     * The starting Cell of the Maze.
     */
    private Cell start;

    /**
     * The target Cell of the Maze.
     */
    private Cell target;

    /**
     * Constructs a Maze with the given number of rows and columns. Each Cell
     * independently has probability {@code density} of being an OBSTACLE. Also
     * selects random non-OBSTACLE Cells as the start and target.
     * 
     * @param rows    the number of rows.
     * @param columns the number of columns.
     * @param density the probability of any individual Cell being an OBSTACLE.
     */
    public Maze(int rows, int columns, double density) {
        this.rows = rows;
        this.cols = columns;
        this.density = density;
        landscape = new Cell[rows][columns];
        reinitialize();

        // Select random start and target cells
        Random rand = new Random();
        do {
            start = landscape[rand.nextInt(rows)][rand.nextInt(cols)];
        } while (start.getType() == CellType.OBSTACLE);

        do {
            target = landscape[rand.nextInt(rows)][rand.nextInt(cols)];
        } while (target.getType() == CellType.OBSTACLE || target == start);
    }

    /**
     * Constructs a Maze using a given grid of Cells, start Cell, and target Cell.
     * 
     * @param grid   the 2-D array of Cells to use as the Maze.
     * @param start  the starting Cell of the Maze.
     * @param target the target Cell of the Maze.
     */
    public Maze(Cell[][] grid, Cell start, Cell target) {
        this.landscape = grid;
        this.rows = grid.length;
        this.cols = grid[0].length;
        this.start = start;
        this.target = target;
    }

    /**
     * Initializes every Cell in the Maze.
     */
    public void reinitialize() {
        Random rand = new Random();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                landscape[r][c] = new Cell(r, c, rand.nextDouble() < density ? CellType.OBSTACLE : CellType.FREE);
            }
        }
    }

    /**
     * Calls {@code reset} on every Cell in this Maze.
     */
    public void reset() {
        for (Cell cell : this)
            cell.reset();
    }

    /**
     * Returns the number of rows in the Maze.
     * 
     * @return the number of rows in the Maze.
     */
    public int getRows() {
        return rows;
    }

    /**
     * Returns the number of columns in the Maze.
     * 
     * @return the number of columns in the Maze.
     */
    public int getCols() {
        return cols;
    }

    /**
     * Returns the Cell at the specified row and column in the Maze.
     * 
     * @param row the row
     * @param col the column
     * @return the Cell at the specified row and column in the Maze.
     */
    public Cell get(int row, int col) {
        return landscape[row][col];
    }

    /**
     * Returns the starting Cell of the Maze.
     * 
     * @return the starting Cell.
     */
    public Cell getStart() {
        return start;
    }

    /**
     * Returns the target Cell of the Maze.
     * 
     * @return the target Cell.
     */
    public Cell getTarget() {
        return target;
    }

    /**
     * Returns a LinkedList of the non-OBSTACLE Cells neighboring the specified
     * Cell.
     * 
     * @param c the Cell to explore around.
     * @return a LinkedList of the non-OBSTACLE Cells neighboring the specified
     *         Cell.
     */
    public LinkedList<Cell> getNeighbors(Cell c) {
        LinkedList<Cell> cells = new LinkedList<Cell>();
        int[][] steps = new int[][] { { -1, 0 }, { 1, 0 }, { 0, 1 }, { 0, -1 } };
        for (int[] step : steps) {
            int nextRow = c.getRow() + step[0];
            int nextCol = c.getCol() + step[1];
            if (nextRow >= 0 && nextRow < getRows() && nextCol >= 0 && nextCol < getCols()
                    && get(nextRow, nextCol).getType() != CellType.OBSTACLE)
                cells.addLast(get(nextRow, nextCol));
        }
        return cells;
    }

    public String toString() {
        StringBuilder output = new StringBuilder();
        output.append("-".repeat(cols + 3) + "\n");
        for (Cell[] cells : landscape) {
            output.append("| ");
            for (Cell cell : cells) {
                if (cell == start) {
                    output.append('S'); // Represent the start Cell
                } else if (cell == target) {
                    output.append('T'); // Represent the target Cell
                } else {
                    output.append(cell.getType() == CellType.OBSTACLE ? 'X' : ' ');
                }
            }
            output.append("|\n");
        }
        return output.append("-".repeat(cols + 3)).toString();
    }

    /**
     * Calls {@code drawType} on every Cell in this Maze.
     * 
     * @param g     the Graphics object.
     * @param scale the scale at which to draw each Cell.
     */
    public void draw(Graphics g, int scale) {
        for (Cell cell : this)
            cell.drawType(g, scale);
    }

    public static void main(String[] args) {
        Maze maze = new Maze(7, 7, 0.2);
        System.out.println(maze);
        System.out.println("Start: " + maze.getStart());
        System.out.println("Target: " + maze.getTarget());
    }
}
