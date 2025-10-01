/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This program evaluates three pathfinding algorithms—Depth First Search (DFS),
 *              Breadth First Search (BFS), and A* Search—based on the number of realistic
 *              steps required to traverse a grid while accounting for physical movement.
 *              It determines the most efficient algorithm by comparing their average step counts
 *              over multiple trials and displays the results in a tabular format.
 */

public class RealisticPathSearchTest {

    public static void main(String[] args) {
        // Maze configuration
        int mazeSize = 20;
        double obstacleDensity = 0.2;
        int totalTrials = 100;

        // Run experiments for each algorithm
        double avgStepsDFS = runDFSRealisticSteps(mazeSize, obstacleDensity, totalTrials);
        double avgStepsBFS = runBFSRealisticSteps(mazeSize, obstacleDensity, totalTrials);
        double avgStepsAStar = runAStarRealisticSteps(mazeSize, obstacleDensity, totalTrials);

        // Find the best algorithm
        String bestAlgorithm = findBestAlgorithm(avgStepsDFS, avgStepsBFS, avgStepsAStar);

        // Print contextual information
        System.out.println("Realistic Pathfinding Step Analysis:");
        System.out.println("Each algorithm was evaluated based on the total steps required to traverse a grid.");
        System.out.println("Maze Size: " + mazeSize + "x" + mazeSize + ", Obstacle Density: " + obstacleDensity);
        System.out.println("Lower average steps indicate better performance.");
        System.out.println();

        // Print results in a tabular format
        System.out.printf("%-15s %-20s %-20s%n", "Algorithm", "Avg. Realistic Steps", "Best?");
        System.out.println("---------------------------------------------------------");
        System.out.printf("%-15s %-20.2f %-20s%n", "DFS", avgStepsDFS, bestAlgorithm.equals("DFS") ? "(Best)" : "");
        System.out.printf("%-15s %-20.2f %-20s%n", "BFS", avgStepsBFS, bestAlgorithm.equals("BFS") ? "(Best)" : "");
        System.out.printf("%-15s %-20.2f %-20s%n", "A*", avgStepsAStar, bestAlgorithm.equals("A*") ? "(Best)" : "");
    }

    private static String findBestAlgorithm(double dfs, double bfs, double aStar) {
        if (dfs <= bfs && dfs <= aStar) return "DFS";
        if (bfs <= dfs && bfs <= aStar) return "BFS";
        return "A*";
    }

    private static double runDFSRealisticSteps(int mazeSize, double obstacleDensity, int totalTrials) {
        int totalSteps = 0;

        for (int i = 0; i < totalTrials; i++) {
            Maze maze = new Maze(mazeSize, mazeSize, obstacleDensity);
            Cell start = maze.get(0, 0);
            Cell target = maze.get(mazeSize - 1, mazeSize - 1);

            AbstractMazeSearch dfs = new MazeDepthFirstSearch(maze);
            LinkedList<Cell> path = dfs.search(start, target, false, 0);

            if (path != null) {
                totalSteps += calculateSteps(path);
            }
        }

        return (double) totalSteps / totalTrials;
    }

    private static double runBFSRealisticSteps(int mazeSize, double obstacleDensity, int totalTrials) {
        int totalSteps = 0;

        for (int i = 0; i < totalTrials; i++) {
            Maze maze = new Maze(mazeSize, mazeSize, obstacleDensity);
            Cell start = maze.get(0, 0);
            Cell target = maze.get(mazeSize - 1, mazeSize - 1);

            AbstractMazeSearch bfs = new MazeBreadthFirstSearch(maze);
            LinkedList<Cell> path = bfs.search(start, target, false, 0);

            if (path != null) {
                totalSteps += calculateSteps(path);
            }
        }

        return (double) totalSteps / totalTrials;
    }

    private static double runAStarRealisticSteps(int mazeSize, double obstacleDensity, int totalTrials) {
        int totalSteps = 0;

        for (int i = 0; i < totalTrials; i++) {
            Maze maze = new Maze(mazeSize, mazeSize, obstacleDensity);
            Cell start = maze.get(0, 0);
            Cell target = maze.get(mazeSize - 1, mazeSize - 1);

            AbstractMazeSearch astar = new MazeAStarSearch(maze);
            LinkedList<Cell> path = astar.search(start, target, false, 0);

            if (path != null) {
                totalSteps += calculateSteps(path);
            }
        }

        return (double) totalSteps / totalTrials;
    }

    private static int calculateSteps(LinkedList<Cell> path) {
        int steps = 0;
        Cell prev = null;
        for (Cell cell : path) {
            if (prev != null) {
                steps += Math.abs(cell.getRow() - prev.getRow()) + Math.abs(cell.getCol() - prev.getCol());
            }
            prev = cell;
        }
        return steps;
    }
}
