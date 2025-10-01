/*
File Name:   SocialAgent.java
Author:      Simon Lartey
Date:         10/03/2024
Description: Implementation of a social type of Agent in the agent simulation.
How to Run:  N/A
*/
package project_3;

import java.awt.*;
import java.util.Random;
import lab_3.LinkedList;


/**
 * A SocialAgent class that extends the Agent class.
 * This agent moves toward other agents and groups with them.
 */

public class SocialAgent extends Agent {

     /**
     * Constructor for SocialAgent.
     * Calls the superclass constructor to initialize the agent's position and radius.
     * 
     * @param x0     The x-coordinate of the agent.
     * @param y0     The y-coordinate of the agent.
     * @param radius The radius within which the agent considers other agents as neighbors.
     */


    public SocialAgent(double x0, double y0, int radius) {
        super(x0, y0, radius);
        moved = false;
    }

    /**
     * Draws the SocialAgent on the screen.
     * If the agent has moved during the last updateState, it is drawn in a lighter shade of blue.
     * Otherwise, it is drawn in a darker shade of blue.
     * 
     * @param g A Graphics object used for drawing the agent.
     */

    @Override
    public void draw(Graphics g) {
        if (!moved) g.setColor(new Color(0, 0, 255));  // Darker blue if the agent has not moved
        else g.setColor(new Color(125, 125, 255));      // Lighter blue if the agent has moved

        g.fillOval((int) getX(), (int) getY(), 5, 5);     // Draw a small circle representing the agent's position
    }

    /**
     * Updates the state of the SocialAgent. This method will eventually contain
     * logic to move the agent toward other agents in its neighborhood.
     * Currently, this method is left blank and will be implemented later.
     *
     * @param scape The landscape that contains all agents in the simulation.
     */

    public void updateState(Landscape scape) {
        LinkedList<Agent> neighbors = scape.getNeighbors(getX(), getY(), radius);
        Random randomGenerator = new Random();

        if (neighbors.size() < 4) {
            double changeX = randomGenerator.nextDouble(-10, 10);
            double changeY = randomGenerator.nextDouble(-10, 10);
            if ((changeX + getX() > scape.getWidth()) || (changeX + getX() < 0))
                changeX *= -1;
            if ((changeY + getY() > scape.getHeight()) || (changeY + getY() < 0))
                changeY *= -1;
            setX(getX() + changeX);
            setY(getY() + changeY);
            moved = true;
        }
        else
            moved = false;
    }
}