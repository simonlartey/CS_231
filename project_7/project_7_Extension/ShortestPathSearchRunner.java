/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: Test class for the ShortestPathSearch algorithm with visualization.
 */

 public class ShortestPathSearchRunner {

    public static void main(String[] args) {
        // Maze parameters
        int mazeSize = 20; // 20x20 grid
        double obstacleDensity = 0.2; // 20% obstacle density
        boolean display = true; // Enable visualization
        int delay = 100; // Visualization delay in milliseconds

        // Create a Maze
        Maze maze = new Maze(mazeSize, mazeSize, obstacleDensity);
        Cell start = maze.get(0, 0); // Starting cell
        Cell target = maze.get(mazeSize - 1, mazeSize - 1); // Target cell

        // Run the ShortestPathSearch with visualization
        AbstractMazeSearch search = new ShortestPathSearch(maze);
        LinkedList<Cell> path = search.search(start, target, display, delay);

        // Display results in console
        if (path != null) {
            System.out.println("Path found with Shortest Path Search!");
            System.out.println("Maze Dimensions: " + mazeSize + " x " + mazeSize);
            System.out.println("Obstacle Density: " + obstacleDensity);
            System.out.println("Path Length: " + path.size());
            System.out.println("Path:");
            int step = 1;
            for (Cell cell : path) {
                System.out.printf("Step %2d: %s%n", step++, cell);
            }
        } else {
            System.out.println("No path found with Shortest Path Search.");
        }
    }
}
