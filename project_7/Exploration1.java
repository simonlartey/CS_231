/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * file name: Exploraion1.java
* This program analyzes the relationship between obstacle density in a maze
 * and the probability of successfully reaching the target using Depth First Search (DFS),
 * Breadth First Search (BFS), and A* Search algorithms. Results are showVisualizationed in raw 
 * and tabular formats for comparison.
 * 
 * How to run: java Exploration1
 */

import java.util.ArrayList;
import java.util.List;

public class Exploration1 {

    public static void main(String[] args) {
        // Configuration for maze and experiments
        int gridSize = 20;    // The size of the maze (20x20)
        boolean showVisualization = false;  // Whether to visually display the search
        int delay = 0;            // Delay in milliseconds for visualization (0 for no delay)


        // Define obstacle densities to test
        double[] densityLevels = {0.1, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.8, 0.9};

        
        // Lists to store probabilities for each algorithm
        List<Double> dfsSuccessRates = new ArrayList<>();
        List<Double> bfsSuccessRates = new ArrayList<>();
        List<Double> astarSuccessRates = new ArrayList<>();


        // Run experiments for each obstacle density
        for (double obstacleDensity : densityLevels) {
            int numTrials = 1000;  // Number of trials per density


            // Compute probabilities for each search algorithm

            double dfsRate = runDFSExperiment(gridSize, obstacleDensity, numTrials, showVisualization, delay);
            double bfsRate = runBFSExperiment(gridSize, obstacleDensity, numTrials, showVisualization, delay);
            double astarRate = runAStarExperiment(gridSize, obstacleDensity, numTrials, showVisualization, delay);


            // Store results
            dfsSuccessRates.add(dfsRate);
            bfsSuccessRates.add(bfsRate);
            astarSuccessRates.add(astarRate);

            System.out.println("Obstacle Density: " + obstacleDensity);
            System.out.println("DFS Success Rate: " + dfsRate);
            System.out.println("BFS Success Rate: " + bfsRate);
            System.out.println("A* Success Rate: " + astarRate);
            System.out.println();
        }

        

          // Results printed in a tabular format for better readability
          System.out.printf("%-20s %-20s %-20s %-20s%n", "Obstacle Density", "DFS Probability", "BFS Probability", "A* Probability");
          System.out.println("-------------------------------------------------------------------------------------");
        
           // Print the tabular results for all obstacle densities
          for (int i = 0; i < densityLevels.length; i++) {
              System.out.printf("%-20.1f %-20.3f %-20.3f %-20.3f%n", 
                  densityLevels[i], dfsSuccessRates.get(i), bfsSuccessRates.get(i), astarSuccessRates.get(i));
          }


    }



    /**
     * Conducts experiments for Depth First Search (DFS).
     * 
     * @param gridSize        the size of the maze
     * @param obstacleDensity the density of obstacles in the maze
     * @param numTrials     the number of trials to run
     * @param showVisualization         whether to visually showVisualization the search
     * @param delay           delay in milliseconds for visualization
     * @return the probability of reaching the target using DFS
     */
    private static double runDFSExperiment(int gridSize, double obstacleDensity, int numTrials, boolean showVisualization, int delay) {
        int successfulTrialsDFS = 0;

        // Perform trials
        for (int i = 0; i < numTrials; i++) {
            Maze maze = new Maze(gridSize, gridSize, obstacleDensity);   // Generate a new maze
            Cell start = maze.get(0, 0);       // Start cell
            Cell target = maze.get(gridSize - 1, gridSize - 1);    // Target cell


            // Run DFS and check if a path was found
            AbstractMazeSearch dfs = new MazeDepthFirstSearch(maze);
            LinkedList<Cell> dfsPath = dfs.search(start, target, showVisualization, delay);

            if (dfsPath != null) {        // Path found
                successfulTrialsDFS++;
            }
        }
        // Return success probability

        return (double) successfulTrialsDFS / numTrials;
    }





     /**
     * Conducts experiments for Breadth First Search (BFS).
     * 
     * @param gridSize        the size of the maze
     * @param obstacleDensity the density of obstacles in the maze
     * @param numTrials     the number of trials to run
     * @param showVisualization         whether to visually showVisualization the search
     * @param delay           delay in milliseconds for visualization
     * @return the probability of reaching the target using BFS
     */
    private static double runBFSExperiment(int gridSize, double obstacleDensity, int numTrials, boolean showVisualization, int delay) {
        int successfulTrialsBFS = 0;

        // Perform trials
        for (int i = 0; i < numTrials; i++) {
            Maze maze = new Maze(gridSize, gridSize, obstacleDensity);   // Generate a new maze
            Cell start = maze.get(0, 0);                         // Start cell
            Cell target = maze.get(gridSize - 1, gridSize - 1);           // Target cell


            // Run BFS and check if a path was found
            AbstractMazeSearch bfs = new MazeBreadthFirstSearch(maze);
            LinkedList<Cell> bfsPath = bfs.search(start, target, showVisualization, delay);

            if (bfsPath != null) {
                successfulTrialsBFS++;
            }
        }


        // Return success probability
        return (double) successfulTrialsBFS / numTrials;
    }


    /**
     * Conducts experiments for A* Search.
     * 
     * @param gridSize        the size of the maze
     * @param obstacleDensity the density of obstacles in the maze
     * @param numTrials     the number of trials to run
     * @param showVisualization         whether to visually showVisualization the search
     * @param delay           delay in milliseconds for visualization
     * @return the probability of reaching the target using A* Search
     */
    private static double runAStarExperiment(int gridSize, double obstacleDensity, int numTrials, boolean showVisualization, int delay) {
        int successfulTrialsAStar = 0;


        // Perform trials

        for (int i = 0; i < numTrials; i++) {
            Maze maze = new Maze(gridSize, gridSize, obstacleDensity);
            Cell start = maze.get(0, 0);
            Cell target = maze.get(gridSize - 1, gridSize - 1);

            // Run A* and check if a path was found
            AbstractMazeSearch astar = new MazeAStarSearch(maze);
            LinkedList<Cell> astarPath = astar.search(start, target, showVisualization, delay);

            if (astarPath != null) {
                successfulTrialsAStar++;
            }
        }

        // Return success probability
        return (double) successfulTrialsAStar / numTrials;
    }
}
