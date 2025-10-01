
/*
 File Name: Exploration.java
 Author: Simon Lartey
 Date: 09/30/2024
 Description: This file Explores the effect of Grid size and initial status chance on quantity of living cells in the Game of Life.
 How to run: Java Exploration
 */




import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Exploration {
    private static final int GRID_SIZE = 100;  // Fixed grid size for all experiments
    private static final int TOTAL_ROUNDS = 1000;  // Number of rounds for each simulation
    private static final String OUTPUT_FILE = "simulation_results.csv";  // Output CSV file for results

    public static void main(String[] args) throws InterruptedException {
        // Prepare to store results
        ArrayList<Double> probabilities = new ArrayList<>();
        ArrayList<Integer> livingCounts = new ArrayList<>();

        // Run simulations for probabilities from 0.0 to 1.0
        for (double chance = 0.0; chance <= 1.0; chance += 0.1) {
            Landscape landscape = new Landscape(GRID_SIZE, GRID_SIZE, chance);
            for (int step = 0; step < TOTAL_ROUNDS; step++) {
                landscape.advance();  // Advance the simulation
            }

            // Count the number of living cells after the total rounds
            int livingCount = countLivingCells(landscape);
            probabilities.add(chance);
            livingCounts.add(livingCount);
        }

        // Save results to CSV
        saveResults(probabilities, livingCounts);
    }

    // Method to count living cells in the landscape
    private static int countLivingCells(Landscape landscape) {
        int count = 0;
        for (int row = 0; row < landscape.getRows(); row++) {
            for (int col = 0; col < landscape.getCols(); col++) {
                if (landscape.getCell(row, col).getAlive()) {
                    count++;
                }
            }
        }
        return count;
    }

    // Method to save the results to a CSV file
    private static void saveResults(ArrayList<Double> probabilities, ArrayList<Integer> livingCounts) {
        try (FileWriter writer = new FileWriter(OUTPUT_FILE)) {
            writer.write("Probability,Living Cells\n");
            for (int i = 0; i < probabilities.size(); i++) {
                writer.write(probabilities.get(i) + "," + livingCounts.get(i) + "\n");
            }
            System.out.println("Results saved to " + OUTPUT_FILE);
        } catch (IOException e) {
            System.out.println("Error writing results: " + e.getMessage());
        }
    }
}
