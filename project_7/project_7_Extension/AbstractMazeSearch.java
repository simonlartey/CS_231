/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This program defines the basic operations of searching a Maze. It includes some abstract methods
 *              that its children will have to implement and other general methods used (search and traceback).
 * 
 * How to run: N/A
 */

 import java.awt.Color;
 import java.awt.Graphics;
 
 public abstract class AbstractMazeSearch {
 
     private Maze maze;
     private Cell start;
     private Cell target;
     private Cell cur;
 
     /**
      * Constructs the AbstractMazeSearch with the specified Maze. Initializes the
      * fields: maze, cur, start, and target.
      * 
      * @param maze the Maze object to perform the search on.
      */
     public AbstractMazeSearch(Maze maze) {
         this.maze = maze;
         this.cur = null;
         this.start = null;
         this.target = null;
     }
 
     // ==================== Abstract Methods ====================
 
     /**
      * This method returns the next Cell to explore.
      * 
      * @return the next Cell to explore.
      */
     public abstract Cell findNextCell();
 
     /**
      * This method adds the given Cell to the structure storing future Cells to
      * explore.
      * 
      * @param next the Cell to add.
      */
     public abstract void addCell(Cell next);
 
     /**
      * This method updates the given Cell in the structure storing future Cells to
      * explore.
      * 
      * @param next the Cell to update.
      */
     public abstract void updateCell(Cell next);
 
     /**
      * This method returns the number of future Cells to explore.
      * 
      * @return the number of future Cells to explore.
      */
     public abstract int numRemainingCells();
 
     // ==================== Getter and Setter Methods ====================
 
     /**
      * Returns the underlying Maze.
      * 
      * @return the Maze object.
      */
     public Maze getMaze() {
         return maze;
     }
 
     /**
      * Sets the target Cell for the search.
      * 
      * @param target the target Cell.
      */
     public void setTarget(Cell target) {
         this.target = target;
     }
 
     /**
      * Returns the target Cell of the search.
      * 
      * @return the target Cell.
      */
     public Cell getTarget() {
         return this.target;
     }
 
     /**
      * Sets the given Cell as the current location of the search.
      * 
      * @param cell the Cell to set as the current location.
      */
     public void setCur(Cell cell) {
         this.cur = cell;
     }
 
     /**
      * Returns the current Cell location of the search.
      * 
      * @return the current Cell.
      */
     public Cell getCur() {
         return this.cur;
     }
 
     /**
      * Sets the start Cell of the search. Also sets the start's prev field to itself
      * to assist with traceback logic.
      * 
      * @param start the start Cell.
      */
     public void setStart(Cell start) {
         this.start = start;
         start.setPrev(start);
     }
 
     /**
      * Returns the start Cell of the search.
      * 
      * @return the start Cell.
      */
     public Cell getStart() {
         return start;
     }
 
     /**
      * Resets the current, start, and target Cells to null.
      */
     public void reset() {
         cur = null;
         start = null;
         target = null;
     }
 
     // ==================== Search and Traceback Methods ====================
 
     /**
      * Finds a path from the start Cell to the specified Cell by following the prev
      * links. Returns the path if found, otherwise returns null.
      * 
      * @param cell the Cell to trace back to the start.
      * @return a LinkedList containing the path, or null if no path is found.
      */
     public LinkedList<Cell> traceback(Cell cell) {
         Cell curCell = cell;
         LinkedList<Cell> path = new LinkedList<>();
 
         while (curCell != null) {
             path.addFirst(curCell);
             if (curCell.equals(start)) {
                 return path;
             }
             curCell = curCell.getPrev();
         }
         return null;
     }
 
     /**
      * Searches for a path from the start Cell to the target Cell using the search
      * algorithm defined by the subclass.
      * 
      * @param start  the starting Cell.
      * @param target the target Cell.
      * @return a LinkedList containing the path, or null if no path is found.
      */
     public LinkedList<Cell> search(Cell start, Cell target) {
         setStart(start);
         setTarget(target);
         setCur(start);
 
         addCell(start);
 
         while (numRemainingCells() > 0) {
             setCur(findNextCell()); // Get the next cell to explore
 
             for (Cell neighbor : getMaze().getNeighbors(cur)) {
                 if (neighbor.getPrev() == null) { // Neighbor hasn't been visited
                     neighbor.setPrev(cur);
                     addCell(neighbor);
 
                     if (neighbor.equals(target)) { // Target found
                         return traceback(target);
                     }
                 } else if (traceback(neighbor).size() > traceback(cur).size() + 1) {
                     neighbor.setPrev(cur); // Update to a faster path
                     updateCell(neighbor);
                 }
             }
         }
 
         return null; // No path found
     }
 
     /**
      * Searches for a path with an optional graphical display and delay for
      * visualization purposes.
      * 
      * @param start   the starting Cell.
      * @param target  the target Cell.
      * @param display whether to visualize the search process.
      * @param delay   the delay between visual updates (in milliseconds).
      * @return a LinkedList containing the path, or null if no path is found.
      */
     public LinkedList<Cell> search(Cell start, Cell target, boolean display, int delay) {
         setStart(start);
         setTarget(target);
         setCur(start);
 
         addCell(start);
         MazeSearchDisplay mazeDisplay = null;
 
         if (display) {
             mazeDisplay = new MazeSearchDisplay(this, 30);
         }
 
         while (numRemainingCells() > 0) {
             if (display) {
                 try {
                     Thread.sleep(delay);
                     mazeDisplay.repaint();
                 } catch (InterruptedException e) {
                     e.printStackTrace();
                 }
             }
 
             setCur(findNextCell());
 
             for (Cell neighbor : getMaze().getNeighbors(cur)) {
                 if (neighbor.getPrev() == null) {
                     neighbor.setPrev(cur);
                     addCell(neighbor);
 
                     if (neighbor.equals(target)) {
                         target.setPrev(cur);
                         return traceback(neighbor);
                     }
                 }
             }
         }
 
         return null;
     }
 
     // ==================== Drawing Methods ====================
 
     /**
      * Draws the Maze along with the search progress.
      * 
      * @param g     the Graphics object to draw on.
      * @param scale the scale at which to draw the Maze.
      */
     public void draw(Graphics g, int scale) {
         // Draw the base Maze
         getMaze().draw(g, scale);
         // Draw all paths explored so far
         getStart().drawAllPrevs(getMaze(), g, scale, Color.RED);
         // Draw the start Cell
         getStart().draw(g, scale, Color.BLUE);
         // Draw the target Cell
         getTarget().draw(g, scale, Color.RED);
         // Draw the current Cell
         getCur().draw(g, scale, Color.MAGENTA);
 
         // Draw the final path to the target, if found
         if (getTarget().getPrev() != null) {
             Cell traceBackCur = getTarget().getPrev();
             while (!traceBackCur.equals(getStart())) {
                 traceBackCur.draw(g, scale, Color.GREEN);
                 traceBackCur = traceBackCur.getPrev();
             }
             getTarget().drawPrevPath(g, scale, Color.BLUE);
         }
     }
 }
 