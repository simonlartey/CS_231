

/*
File Name:   Statistics.java
Author:      Simon Lartey
Date:        10/08/2024
Description: This class provides statistical analysis for an agent-based simulation. 
             It calculates various metrics such as the average distance between agents, 
             the percentage of agents that moved, the average cluster size, and the 
             count of different agent types on the landscape.
How to Compile: javac -cp . project_3/Statistics.java
How to Run:    N/A (This class is meant to be part of a larger simulation and called by other classes.)
*/



package project_3;

import lab_3.LinkedList;

public class Statistics {

    private Landscape landscape;

    /**
     * Creates a new Statistics object for analyzing the simulation.
     *
     * @param landscape The landscape that contains all agents.
     */
    public Statistics(Landscape landscape) {
        this.landscape = landscape;
    }

    /**
     * Calculates the average distance between all agents.
     *
     * @return The average distance between agents.
     */
    public double averageDistance() {
        LinkedList<Agent> agents = landscape.landscape;
        double totalDistance = 0.0;
        int count = 0;

        for (int i = 0; i < agents.size(); i++) {
            Agent a1 = agents.get(i);
            for (int j = i + 1; j < agents.size(); j++) {
                Agent a2 = agents.get(j);
                double dx = a1.getX() - a2.getX();
                double dy = a1.getY() - a2.getY();
                totalDistance += Math.sqrt(dx * dx + dy * dy);
                count++;
            }
        }

        return (count > 0) ? totalDistance / count : 0;
    }

    /**
     * Calculates the percentage of agents that moved in the last iteration.
     *
     * @return The percentage of agents that moved.
     */
    public double percentageMoved() {
        LinkedList<Agent> agents = landscape.landscape;
        int movedCount = 0;

        for (Agent agent : agents) {
            if (agent.getMoved()) {
                movedCount++;
            }
        }

        return (double) movedCount / agents.size() * 100;
    }

    /**
     * Returns the average cluster size, which is the average number of neighbors
     * within a specified radius.
     *
     * @param radius The radius within which to consider agents as neighbors.
     * @return The average number of neighbors for all agents.
     */
    public double averageClusterSize(double radius) {
        LinkedList<Agent> agents = landscape.landscape;
        double totalNeighbors = 0;

        for (Agent agent : agents) {
            LinkedList<Agent> neighbors = landscape.getNeighbors(agent.getX(), agent.getY(), radius);
            totalNeighbors += neighbors.size();
        }

        return totalNeighbors / agents.size();
    }

    /**
     * Counts the number of agents of each type on the landscape.
     *
     * @return An array where each element represents a count for a specific type of agent.
     */
    public int[] agentTypeCounts() {
        int socialAgents = 0;
        int antiSocialAgents = 0;
        int curiousAgents = 0;
        int boundaryAvoidingAgents = 0;

        for (Agent agent : landscape.landscape) {
            if (agent instanceof SocialAgent) {
                socialAgents++;
            } else if (agent instanceof AntiSocialAgent) {
                antiSocialAgents++;
            } else if (agent instanceof CuriousAgent) {
                curiousAgents++;
            } else if (agent instanceof BoundaryAvoidingAgent) {
                boundaryAvoidingAgents++;
            }
        }

        return new int[]{socialAgents, antiSocialAgents, curiousAgents, boundaryAvoidingAgents};
    }
}

