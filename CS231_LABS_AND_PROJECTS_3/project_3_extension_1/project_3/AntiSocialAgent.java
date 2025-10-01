/*
File Name:   AntiSocialAgent.java
Author:      Simon Lartey
Date:         10/03/2024
Description: Implementation of an anti-social type of Agent in the agent simulation.
How to Run:  N/A
*/
package project_3;

import java.awt.*;
import lab_3.LinkedList;

/**
 * The AntiSocialAgent class represents agents that move away from groups of other agents.
 * It extends the Agent class and implements behavior to avoid clusters of agents by moving
 * in the opposite direction from the center of mass of neighboring agents.
 */

public class AntiSocialAgent extends Agent {

      /**
     * Constructor for AntiSocialAgent. Initializes the agent at a specific position (x0, y0) with a defined interaction radius.
     * The agent's initial movement state is set to false.
     *
     * @param x0     The initial x-coordinate of the agent.
     * @param y0     The initial y-coordinate of the agent.
     * @param radius The radius within which the agent considers others as neighbors.
     */

    public AntiSocialAgent(double x0, double y0, int radius) {
        super(x0, y0, radius);
        moved = false;       // Initially, the agent has not moved
    }


     /**
     * Renders the AntiSocialAgent on the screen. The agent is represented as a red circle.
     * If the agent has moved, it is drawn in a lighter shade of red; otherwise, it is drawn in a darker shade.
     *
     * @param g The Graphics object used to draw the agent.
     */

    @Override
    public void draw(Graphics g) {
        if (!moved) g.setColor(new Color(255, 0, 0));
        else g.setColor(new Color(255, 125, 125));

        g.fillOval((int) getX(), (int) getY(), 10, 10);
    }


     /**
     * Updates the state of the AntiSocialAgent by moving it away from the center of mass of its neighboring agents.
     * If there are no neighbors, the agent does not move.
     *
     * @param scape The landscape that contains all agents. Used to find the neighbors of this agent.
     */

    public void updateState(Landscape scape) {
        // Get a list of neighboring agents within the specified radius
        LinkedList<Agent> neighbors = scape.getNeighbors(getX(), getY(), radius);

        // Move away from neighbors only if there are any
        
        if (neighbors.size() > 0) {
            double centerX = 0;
            double centerY = 0;

            // Calculate center of mass of neighbors
            for (Agent agent : neighbors) {
                centerX += agent.getX();
                centerY += agent.getY();
            }
            centerX /= neighbors.size();        // Average x-coordinate of neighbors
            centerY /= neighbors.size();          // Average y-coordinate of neighbors

            // Move away from the center of mass
            double deltaX = getX() - centerX;
            double deltaY = getY() - centerY;
            double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY);

            // Apply a minimal threshold for movement
            double stepSize = Math.min(20, distance + 1);  // Increased step size and added threshold
            if (distance > 0) {
                setX(getX() + (deltaX / distance) * stepSize);
                setY(getY() + (deltaY / distance) * stepSize);
                moved = true;
                System.out.println("AntiSocialAgent moved to (" + getX() + ", " + getY() + ")");
            } else {
                moved = false;
                System.out.println("AntiSocialAgent did not move.");
            }
        } else {
            moved = false;
            System.out.println("AntiSocialAgent did not move, no neighbors.");
        }
    }
}
