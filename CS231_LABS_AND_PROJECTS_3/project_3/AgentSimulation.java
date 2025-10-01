/*
File Name:   AgentSimulation.java
Author:      Simon Lartey
Date:         10/03/2024
Description: This class runs a simulation of a landscape populated by SocialAgents and AntiSocialAgents, 
             inspired by the book Growing Artificial Societies by Epstein and Axtell. 
             The simulation uses a command-line parameter to control the number of agents.

How to compile: javac -cp . project_3/AgentSimulation.java
How to Run: java project_3.AgentSimulation 100 
*/
package project_3;

import java.util.Random;

public class AgentSimulation {
    /**
     * Main entry point of the simulation program. 
     * This method runs a simulation of SocialAgents based on a user-defined number passed as a command-line argument.
     * Each agent is randomly placed on a 500x500 landscape with a radius of 25.
     *
     * @param args Command-line arguments where args[0] is the number of SocialAgents to generate.
     * @throws Exception If the number of agents is not provided.
     */

    public static void main(String[] args) throws Exception {
       // Verify that the correct number of arguments is provided
        if (args.length < 1) {
            System.out.println("Usage: java AgentSimulation n\n\t(To create a simulation with n social agents.)");
            throw new Exception("Please specify the number of social agents");
        }
        
        
        // Parse the number of agents from the command-line argument
        int numberOfAgents = Integer.parseInt(args[0]);

        // Create a Landscape of size 500x500
        Landscape landscape = new Landscape(500, 500);

        // Generate and randomly place the SocialAgents on the Landscape
        Random randomGenerator = new Random();
        for (int i = 0; i < numberOfAgents; i++) {
            landscape.addAgent(new SocialAgent(randomGenerator.nextDouble() * landscape.getWidth(),
                    randomGenerator.nextDouble() * landscape.getHeight(), 25));
        }

        // Create a LandscapeDisplay for visualizing the landscape and agents
        LandscapeDisplay display = new LandscapeDisplay(landscape);

        // Set up the simulation variables
        int numberOfIterations = 5000;
        int numberOfMovedAgents = numberOfAgents;              // Set to a non-zero value to start the loop

        
        // Run the simulation loop: continue while agents are moving and iteration limit not reached
        while (numberOfIterations > 0 && numberOfMovedAgents > 0) {
            Thread.sleep(10);  // Pause briefly to allow visualization of the simulation
            
            // Update the agents on the landscape and get the number of agents that moved
            numberOfMovedAgents = landscape.updateAgents();
            
            // Decrement the iteration counter
            numberOfIterations--; 

            // Repaint the display to reflect the current state of the simulation
            display.repaint(); 

            // (Optional) Save a screenshot of the current iteration to track simulation progress
            // Uncomment the line below to enable saving images for each step:
            // display.saveImage("src/project_3/data/radius_25/" + (5000 - numberOfIterations) + ".png");
        }

        // Print a summary of the simulation results

        System.out.println("Total Number of Agents: " + numberOfAgents + 
                           "\nNumber of Moved Agents in Last Step: " + numberOfMovedAgents + 
                           "\nNumber of Iterations: " + (5000 - numberOfIterations));
    }
}

