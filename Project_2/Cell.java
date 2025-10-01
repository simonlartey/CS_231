/*
 File Name: Cell.java
 Author: Simon Lartey
 Date: 09/30/2024
 Description: An implementation of a cell designed for use in a Conway's Game of Life simulation
 How to run: Java NA
 */

import java.util.ArrayList;

public class Cell {

    /**
     * The status of the Cell.
     */
    private boolean alive;

    /**
     * Constructs a dead cell.
     */
    public Cell() {
        alive = false;
    }

    /**
     * Constructs a cell with the specified status.
     * 
     * @param status a boolean to specify if the Cell is initially alive
     */
    public Cell(boolean status) {
        alive = status;
    }

    /**
     * Returns whether the cell is currently alive.
     * 
     * @return whether the cell is currently alive
     */
    public boolean getAlive() {
        return alive;
        
    }

    /**
     * Sets the current status of the cell to the specified status.
     * 
     * @param status a boolean to specify if the Cell is alive or dead
     */
    public void setAlive(boolean status) {
        alive = status;
    }

    /**
     * Updates the state of the Cell.
     * 
     * If this Cell is alive and if there are 2 or 3 alive neighbors,
     * this Cell stays alive. Otherwise, it dies.
     * 
     * If this Cell is dead and there are 3 alive neighbors,
     * this Cell comes back to life. Otherwise, it stays dead.
     * 
     * @param neighbors An ArrayList of Cells
     */
    
     public void updateState(ArrayList<Cell> neighbors) {
        int numberOfLiveNeigbors = 0;
        for (Cell neighbor : neighbors) {
            if (neighbor.getAlive()) {
                numberOfLiveNeigbors++;
            }
        }

        if (alive) {
            if (numberOfLiveNeigbors < 2 || numberOfLiveNeigbors > 3) {
                alive = false;
            }
        } else if (numberOfLiveNeigbors == 3) {
            alive = true;
        }
    }


    /**
     * Returns a String representation of this Cell.
     * 
     * @return 1 if this Cell is alive, otherwise 0.
     */
    public String toString() {
        if (alive) {
            return "1";
        } else {
            return "0";
        }
    }
}