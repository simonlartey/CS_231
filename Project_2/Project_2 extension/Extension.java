/*
File Name:   LifeSimulation.java
Author:      Simon Lartey
Date:        10/02/2024
Description: Class for running one simulation of Conway's Game of Life.
How to Run:  java LifeSimulation [gridSize] [initialDensity] [numIterations]
*/





public class Extension {
    /**
     * The main entry point into the program.
     * Runs a simulation of Conway's Game of Life with conditions based on command-line arguments.
     *
     * @param args An array of Strings denoting command-line arguments passed to the program.
     */
    public static void main(String[] args) throws InterruptedException {
        // default game parameters
        int gridSize = 100;
        int totalSteps = -1;
        double chance = 0.25;

        // Check if help is requested
        if (args.length == 1 && args[0].equalsIgnoreCase("--help")) {
            displayHelp();
            return;
        }

        // Set game parameters based on command-line arguments
        switch (args.length) {
            case 1:
                gridSize = Integer.parseInt(args[0]);
                break;

            case 2:
                gridSize = Integer.parseInt(args[0]);
                chance = Double.parseDouble(args[1]);
                break;

            case 3:
                gridSize = Integer.parseInt(args[0]);
                chance = Double.parseDouble(args[1]);
                totalSteps = Integer.parseInt(args[2]);
                break;

            default:
                // If there are too many or no arguments, show usage instructions
                System.out.println("Invalid number of arguments provided.");
                displayHelp();
                return;
        }

        // Display game parameters
        System.out.println("--GAME PARAMETERS--\n" +
                "GridSize: " + gridSize + " x " + gridSize + "\n" +
                "Chance: " + chance + "\n" +
                "Game Steps: " + totalSteps);

        // Display initial game state
        Landscape landscape = new Landscape(gridSize, gridSize, chance);
        LandscapeDisplay display = new LandscapeDisplay(landscape, 6);

        // Run the game and display state at each step
        int step = 1; // current step of the simulation
        while (true) {
            Thread.sleep(250);  // Display current landscape for 0.25 seconds
            landscape.advance();  // Update the landscape
            display.repaint();  // Display updated landscape

            // Save an image of the updated landscape
            display.saveImage("https://drive.google.com/drive/folders/19fNlrsYE4-FE5SuIMUKc0hQW4EYeT1Pu?usp=drive_link/life_frame" + String.format("%03d", step) + ".png");

            step++;  // Increment counter for number of steps
            if (totalSteps != -1 && step > totalSteps) {
                break;
            }
        }
    }

    /**
     * Displays the help information to guide users on how to use the program.
     */
    private static void displayHelp() {
        System.out.println("Usage: java LifeSimulation [gridSize] [initialDensity] [numIterations]");
        System.out.println("   gridSize: The size of the grid (e.g., 50 for a 50x50 grid). Default is 100.");
        System.out.println("   initialDensity: The probability that a cell is alive at the start (0.0 - 1.0). Default is 0.25.");
        System.out.println("   numIterations: Number of time steps to run the simulation. Default is unlimited (-1).");
        System.out.println();
        System.out.println("Examples:");
        System.out.println("   java LifeSimulation 50          // Creates a 50x50 grid with default density 0.25 and unlimited steps.");
        System.out.println("   java LifeSimulation 50 0.5      // Creates a 50x50 grid with 50% initial density and unlimited steps.");
        System.out.println("   java LifeSimulation 50 0.5 100  // Creates a 50x50 grid with 50% initial density and 100 steps.");
        System.out.println("   java LifeSimulation --help      // Displays this help message.");
    }
}
