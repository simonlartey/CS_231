/**
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * file name: Exploraion3.java
* This program explores the average number of cells explored during a maze-solving process
 * using three different algorithms: Depth First Search (DFS), Breadth First Search (BFS), 
 * and A* Search. Results are presented in a tabular format.
 * 
 * How to run: java Exploration3
 */


public class Exploration3 {
    public static void main(String[] args) {
        // Configuration for the maze and experiments
        int mazeDimension = 20;       // Size of the maze (20x20)
        double obstacleRatio = 0.2;    // Ratio of obstacles in the maze
        boolean visualizeSearch = false;  // Whether to display the visualization
        int visualizationDelay = 0;        // Delay in visualization (0 = no delay)

        int experimentRuns = 1000;          // Number of times to run each experiment

        
        // Run experiments for each algorithm
        double avgCellsExploredDFS = calculateAverageDFSCellsExplored(mazeDimension, obstacleRatio, experimentRuns, visualizeSearch, visualizationDelay);
        double avgCellsExploredBFS = calculateAverageBFSCellsExplored(mazeDimension, obstacleRatio, experimentRuns, visualizeSearch, visualizationDelay);
        double avgCellsExploredAStar = calculateAverageAStarCellsExplored(mazeDimension, obstacleRatio, experimentRuns, visualizeSearch, visualizationDelay);

       // Print the results in a tabular format
       System.out.printf("%-25s %-25s %-25s %-25s%n", "Maze Size", "Obstacle Density", "Algorithm", "Avg. Cells Explored");
       System.out.println("--------------------------------------------------------------------------------------------------");
       System.out.printf("%-25d %-25.2f %-25s %-25.2f%n", mazeDimension, obstacleRatio, "DFS", avgCellsExploredDFS);
       System.out.printf("%-25d %-25.2f %-25s %-25.2f%n", mazeDimension, obstacleRatio, "BFS", avgCellsExploredBFS);
       System.out.printf("%-25d %-25.2f %-25s %-25.2f%n", mazeDimension, obstacleRatio, "A*", avgCellsExploredAStar);
    }


        /**
     * Calculates the average number of cells explored using Depth First Search (DFS).
     *
     * @param mazeDimension     size of the maze (NxN)
     * @param obstacleRatio     ratio of obstacles in the maze
     * @param experimentRuns    number of experiments to run
     * @param visualizeSearch   whether to display the visualization
     * @param visualizationDelay delay for visualization (in milliseconds)
     * @return the average number of cells explored during DFS
     */
    private static double calculateAverageDFSCellsExplored(int mazeDimension, double obstacleRatio, int experimentRuns, boolean visualizeSearch, int visualizationDelay) {
        int totalCellsExplored = 0;           // Accumulates total cells explored across experiments

        // Run the experiment for the specified number of runs
        for (int i = 0; i < experimentRuns; i++) {

            // Initialize a new maze with the given dimensions and obstacle ratio
            Maze maze = new Maze(mazeDimension, mazeDimension, obstacleRatio);
            Cell startCell = maze.get(0, 0);                  // Define starting cell
            Cell targetCell = maze.get(mazeDimension - 1, mazeDimension - 1);         // Define target cell

            AbstractMazeSearch dfs = new MazeDepthFirstSearch(maze);
            dfs.search(startCell, targetCell, visualizeSearch, visualizationDelay);


            // Count the number of cells that were explored
            for (Cell cell : maze) {
                if (cell.getPrev() != null) {
                    totalCellsExplored++;
                }
            } 
        }       
            
        // Calculate and return the average number of cells explored
        return (double) totalCellsExplored / experimentRuns;
    }
    


     /**
     * Calculates the average number of cells explored using Breadth First Search (BFS).
     *
     * @param mazeDimension     size of the maze (NxN)
     * @param obstacleRatio     ratio of obstacles in the maze
     * @param experimentRuns    number of experiments to run
     * @param visualizeSearch   whether to display the visualization
     * @param visualizationDelay delay for visualization (in milliseconds)
     * @return the average number of cells explored during BFS
     */
    private static double calculateAverageBFSCellsExplored(int mazeDimension, double obstacleRatio, int experimentRuns, boolean visualizeSearch, int visualizationDelay) {
        int totalCellsExplored = 0;                       // Accumulates total cells explored across experiments

        // Run the experiment for the specified number of runs
        for (int i = 0; i < experimentRuns; i++) {

            // Initialize a new maze with the given dimensions and obstacle ratio
            Maze maze = new Maze(mazeDimension, mazeDimension, obstacleRatio);
            Cell startCell = maze.get(0, 0);                // Define starting cell
            Cell targetCell = maze.get(mazeDimension - 1, mazeDimension - 1);       // Define target cell

            AbstractMazeSearch bfs = new MazeBreadthFirstSearch(maze);
            bfs.search(startCell, targetCell, visualizeSearch, visualizationDelay);
            
            for (Cell cell : maze) {
                if (cell.getPrev() != null) {
                    totalCellsExplored++;
                }
            }
            
        }
        // Calculate and return the average number of cells explored
        return (double) totalCellsExplored / experimentRuns;
        
    }


      /**
     * Calculates the average number of cells explored using A* Search.
     *
     * @param mazeDimension     size of the maze (NxN)
     * @param obstacleRatio     ratio of obstacles in the maze
     * @param experimentRuns    number of experiments to run
     * @param visualizeSearch   whether to display the visualization
     * @param visualizationDelay delay for visualization (in milliseconds)
     * @return the average number of cells explored during A* Search
     */
    private static double calculateAverageAStarCellsExplored(int mazeDimension, double obstacleRatio, int experimentRuns, boolean visualizeSearch, int visualizationDelay) {
        int totalCellsExplored = 0;

        for (int i = 0; i < experimentRuns; i++) {
            Maze maze = new Maze(mazeDimension, mazeDimension, obstacleRatio);
            Cell startCell = maze.get(0, 0);
            Cell targetCell = maze.get(mazeDimension - 1, mazeDimension - 1);

            AbstractMazeSearch astar = new MazeAStarSearch(maze);
            astar.search(startCell, targetCell, visualizeSearch, visualizationDelay);

            // Count the number of cells that were explored
            for (Cell cell : maze) {
                if (cell.getPrev() != null) {      // Check if the cell was visited
                    totalCellsExplored++;
                }
            } 
        }       
            
        // Calculate and return the average number of cells explored
        return (double) totalCellsExplored / experimentRuns;
    }
}
