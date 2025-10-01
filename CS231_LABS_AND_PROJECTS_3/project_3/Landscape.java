/*
File Name:   Landscape.java
Author:      Simon Lartey
Date:         10/03/2024
Description: A data structure storing all Agents in the agent simulation.
How to Run:  N/A
*/
package project_3;

import java.awt.*;
import java.util.Random;
import lab_3.LinkedList;



/**
 * The Landscape class represents the environment in which agents interact.
 * It stores the width and height of the landscape and a list of all agents.
 */

public class Landscape {
    /**
     * A LinkedList storing all agents in the landscape.
     */
    LinkedList<Agent> landscape;

     /**
     * The width of the landscape, representing the horizontal boundary.
     */
    int width;

    /**
     * The height of the landscape, representing the vertical boundary.
     */
    int height;

    /**
     * Constructs a new Landscape with specified width and height.
     * Initializes the list that stores all agents on the landscape.
     *
     * @param w The width of the landscape.
     * @param h The height of the landscape.
     */

    public Landscape(int w, int h) {
        width = w;
        height = h;
        landscape = new LinkedList<>();
    }

    /**
     * Gets the height of the landscape.
     *
     * @return The height of the landscape.
     */
    public int getHeight() {
        return height;
    }

    /**
    * Gets the width of the landscape.
    *
    * @return The width of the landscape.
    */
    public int getWidth() {
        return width;
    }

     /**
     * Adds an agent to the landscape. The agent is added to the list of agents.
     *
     * @param agent The agent to be added to the landscape.
     */
    public void addAgent(Agent agent) {
        landscape.add(agent);
    }

        /**
     * Provides a string representation of the landscape, which includes the number of agents present.
     *
     * @return A string indicating the number of agents currently on the landscape.
     */

    public String toString() {
        return "Landscape Size: " + landscape.size() + " Agents";
    }

    /**
     * Finds and returns a list of agents that are within a specified radius from a given position (x0, y0).
     * The distance between agents is calculated using the Euclidean distance formula.
     *
     * @param x0     The x-coordinate of the reference position.
     * @param y0     The y-coordinate of the reference position.
     * @param radius The maximum distance within which other agents are considered neighbors.
     * @return A LinkedList of agents that are within the given radius of the position (x0, y0).
     */
    public LinkedList<Agent> getNeighbors(double x0, double y0, double radius) {
        LinkedList<Agent> neighbors = new LinkedList<>();

        for (Agent agent : landscape) {
            double dx = agent.getX() - x0;
            double dy = agent.getY() - y0;
            double distance = Math.sqrt(dx * dx + dy * dy);
    
            if (distance <= radius) {
                neighbors.add(agent);
            }
        }
        return neighbors;
    }

    /**
     * Calls the draw method of each agent in the landscape to render them on the screen.
     *
     * @param g The Graphics object used to render the agents on the landscape.
     */
    public void draw(Graphics g) {
        for (Agent agent : landscape) {
            agent.draw(g);
        }
    }

   /**
     * Updates the state of all agents in the landscape.
     * Randomly selects one agent and replaces it with an AntiSocialAgent. After that, each agent's state is updated.
     * The method returns the number of agents that moved during the update.
     *
     * @return The number of agents that moved during the update process.
     */
    public int updateAgents() {
        // select random agent and replace with an Antisocial agent
        Random randomGenerator = new Random();
        int randomIndex = randomGenerator.nextInt(landscape.size());
        Agent removedAgent = landscape.remove(randomIndex);
        AntiSocialAgent antiSocialAgent = new AntiSocialAgent(removedAgent.getX(), removedAgent.getY(), removedAgent.getRadius());
        landscape.add(antiSocialAgent);

        int movedAgents = 0;  // Counter for agents that moved

        // Update the state of each agent in the landscape
        for (Agent agent : landscape) {
            agent.updateState(this);
            movedAgents += agent.getMoved() ? 1 : 0; // Increment count if the agent moved
        }

        return movedAgents;
    }
}
