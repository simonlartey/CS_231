/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This class extends the AbstractMazeSearch class and implements the A* Search algorithm
 * 
 * How to run: N/A
 */

 import java.util.Comparator;

 public class MazeAStarSearch extends AbstractMazeSearch {
 
     // Priority queue to manage future cells to explore
     private PriorityQueue<Cell> priorityQueue;
 
     /**
      * Constructs a MazeAStarSearch object with the given Maze.
      * 
      * @param maze the Maze to search.
      */
     public MazeAStarSearch(Maze maze) {
         super(maze);
 
         // Comparator to prioritize cells based on estimated distance and steps taken
         Comparator<Cell> comparator = new Comparator<Cell>() {
 
             @Override
             public int compare(Cell cell1, Cell cell2) {
 
                 // Priority for cell1
                 int numStepsCell1 = traceback(cell1).size(); // Steps to reach cell1
                 int estimatedDistance1 = Math.abs(getTarget().getRow() - cell1.getRow())
                         + Math.abs(getTarget().getCol() - cell1.getCol()); // Heuristic
                 int sumSteps1 = numStepsCell1 + estimatedDistance1;
 
                 // Priority for cell2
                 int numStepsCell2 = traceback(cell2).size(); // Steps to reach cell2
                 int estimatedDistance2 = Math.abs(getTarget().getRow() - cell2.getRow())
                         + Math.abs(getTarget().getCol() - cell2.getCol()); // Heuristic
                 int sumSteps2 = numStepsCell2 + estimatedDistance2;
 
                 // Comparison logic
                 return Integer.compare(sumSteps1, sumSteps2);
             }
         };
 
         // Initialize the priority queue using a Heap
         this.priorityQueue = new Heap<>(comparator, false);
     }
 
     /**
      * Returns the next Cell to explore from the priority queue.
      * 
      * @return the next Cell to explore.
      */
     @Override
     public Cell findNextCell() {
         return this.priorityQueue.poll(); // Retrieve and remove the highest-priority cell
     }
 
     /**
      * Adds the given Cell to the priority queue.
      * 
      * @param next the Cell to add.
      */
     @Override
     public void addCell(Cell next) {
         this.priorityQueue.offer(next); // Add the cell to the priority queue
     }
 
     /**
      * Returns the number of future Cells to explore in the priority queue.
      * 
      * @return the size of the priority queue.
      */
     @Override
     public int numRemainingCells() {
         return this.priorityQueue.size();
     }
 
     /**
      * Updates the priority of the given Cell in the priority queue.
      * 
      * @param next the Cell to update.
      */
     @Override
     public void updateCell(Cell next) {
         this.priorityQueue.updatePriority(next); // Update the cell's priority
     }
 }
 