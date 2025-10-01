/*
File Name:   AgentSimulation.java
Author:      Simon Lartey
Date:         10/03/2024
Description: Runs a simulation of a landscape of SocialAgents and AntiSocialAgents inspired by Growing Artificial Societies by Epstein and Axtell.
How to compile: javac -cp . project_3/AgentSimulation.java
How to Run: java project_3.AgentSimulation 100 
*/
package project_3;

import java.util.Random;

public class AgentSimulation {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.out.println("Usage: java AgentSimulation n\n\t(To create an agent simulation with n initial social agents.)");
            throw new Exception("Please specify the number of social agents n.");
        }

        int numberOfAgents = Integer.parseInt(args[0]);
        Landscape landscape = new Landscape(1000, 1000);

        Random randomGenerator = new Random();
        for (int i = 0; i < numberOfAgents; i++) {
            landscape.addAgent(new SocialAgent(randomGenerator.nextDouble() * landscape.getWidth(),
                    randomGenerator.nextDouble() * landscape.getHeight(), 25));
        }

        // Add some AntiSocial, Curious, and BoundaryAvoiding agents for variety
        for (int i = 0; i < numberOfAgents / 4; i++) {
            landscape.addAgent(new AntiSocialAgent(randomGenerator.nextDouble() * landscape.getWidth(),
                    randomGenerator.nextDouble() * landscape.getHeight(), 50));
            landscape.addAgent(new CuriousAgent(randomGenerator.nextDouble() * landscape.getWidth(),
                    randomGenerator.nextDouble() * landscape.getHeight(), 25));
            landscape.addAgent(new BoundaryAvoidingAgent(randomGenerator.nextDouble() * landscape.getWidth(),
                    randomGenerator.nextDouble() * landscape.getHeight(), 50));
        }

        LandscapeDisplay display = new LandscapeDisplay(landscape);
        Statistics stats = new Statistics(landscape);

        int numberOfIterations = 5000;
        int numberOfMovedAgents = numberOfAgents; // Initial non-zero value

        while (numberOfIterations > 0 && numberOfMovedAgents > 0) {
            Thread.sleep(10);
            numberOfMovedAgents = landscape.updateAgents();
            numberOfIterations--;
            display.repaint();

            if (numberOfIterations % 100 == 0) { // Print stats every 100 iterations
                System.out.println("Iteration: " + (5000 - numberOfIterations));
                System.out.println("Average Distance Between Agents: " + stats.averageDistance());
                System.out.println("Percentage of Agents Moved: " + stats.percentageMoved() + "%");
                System.out.println("Average Cluster Size (Radius 50): " + stats.averageClusterSize(50));
                int[] typeCounts = stats.agentTypeCounts();
                System.out.println("Social Agents: " + typeCounts[0] +
                                   " | AntiSocial Agents: " + typeCounts[1] +
                                   " | Curious Agents: " + typeCounts[2] +
                                   " | BoundaryAvoiding Agents: " + typeCounts[3]);
                System.out.println();
            }
        }

        System.out.println("Total Number of Agents: " + numberOfAgents);
    }
}
