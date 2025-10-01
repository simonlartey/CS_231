/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This class extends the AbstractMazeSearch class and implements the DFS algorithm
 * 
 * How to run: N/A
 */

 public class MazeDepthFirstSearch extends AbstractMazeSearch {

    // Stack to manage future Cells to explore
    private Stack<Cell> stack;

    /**
     * Constructs a MazeDepthFirstSearch object with the given Maze.
     * 
     * @param maze the Maze to search.
     */
    public MazeDepthFirstSearch(Maze maze) {
        super(maze);
        this.stack = new LinkedList<>(); // Initialize the stack using LinkedList
    }

    /**
     * Returns the next Cell to explore from the stack.
     * 
     * @return the next Cell to explore.
     */
    @Override
    public Cell findNextCell() {
        return stack.pop(); // Use the Stack's pop method
    }

    /**
     * Adds the given Cell to the stack of future Cells to explore.
     * 
     * @param next the Cell to add.
     */
    @Override
    public void addCell(Cell next) {
        stack.push(next); // Use the Stack's push method
    }

    /**
     * Returns the number of future Cells to explore.
     * 
     * @return the size of the stack.
     */
    @Override
    public int numRemainingCells() {
        return stack.size(); // Use the Stack's size method
    }

    /**
     * For DFS, the updatePriority method does nothing.
     * 
     * @param next the Cell to update (not used).
     */
    @Override
    public void updateCell(Cell next) {
        // DFS doesn't require priority updates
    }
}
