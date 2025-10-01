/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This class extends the AbstractMazeSearch class and implements the BFS algorithm
 * 
 * How to run: N/A
 */

 import java.util.LinkedList;
 import java.util.Queue;
 
 public class MazeBreadthFirstSearch extends AbstractMazeSearch {
 
     // Queue to manage future Cells to explore
     private Queue<Cell> queue;
 
     /**
      * Constructs a MazeBreadthFirstSearch object with the given Maze.
      * 
      * @param maze the Maze to search.
      */
     public MazeBreadthFirstSearch(Maze maze) {
         super(maze);
         this.queue = new LinkedList<>(); // Initialize the queue using LinkedList
     }
 
     /**
      * Adds the given Cell to the queue of future Cells to explore.
      * 
      * @param next the Cell to add.
      */
     @Override
     public void addCell(Cell next) {
         queue.offer(next); // Use the Queue's offer method
     }
 
     /**
      * Returns the next Cell to explore from the queue.
      * 
      * @return the next Cell to explore.
      */
     @Override
     public Cell findNextCell() {
         return queue.poll(); // Use the Queue's poll method
     }
 
     /**
      * Returns the number of future Cells to explore.
      * 
      * @return the size of the queue.
      */
     @Override
     public int numRemainingCells() {
         return queue.size(); // Use the Queue's size method
     }
 
     /**
      * For BFS, the updatePriority method does nothing.
      * 
      * @param next the Cell to update (not used).
      */
     @Override
     public void updateCell(Cell next) {
         // BFS doesn't require priority updates
     }
 }
 