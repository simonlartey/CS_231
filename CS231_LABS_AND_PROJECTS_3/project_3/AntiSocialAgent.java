/*
File Name:   AntiSocialAgent.java
Author:      Simon Lartey
Date:         10/03/2024
Description: Implementation of an anti-social type of Agent in the agent simulation.
How to Run:  N/A
*/
package project_3;

import java.awt.*;
import java.util.Random;
import lab_3.LinkedList;


/**
 * The AntiSocialAgent class represents an agent that tries to avoid groups of agents.
 * It extends the abstract Agent class and implements behaviors that differ from the SocialAgent.
 */

public class AntiSocialAgent extends Agent {
    /**
     * Constructor for creating a new AntiSocialAgent at a specified position with a defined radius.
     * Calls the superclass constructor to initialize the x, y position and radius, and sets the
     * moved status to false by default.
     *
     * @param x0     The initial x-coordinate of the AntiSocialAgent.
     * @param y0     The initial y-coordinate of the AntiSocialAgent.
     * @param radius The interaction radius within which the AntiSocialAgent recognizes other agents.
     */
    public AntiSocialAgent(double x0, double y0, int radius) {
        super(x0, y0, radius);
        moved = false;                // Initialize 'moved' as false at the start
    }

     /**
     * Draws the AntiSocialAgent on the screen. If the agent moved during the last updateState,
     * it is drawn with a lighter shade of red. Otherwise, it is drawn with a darker shade of red.
     * The agent is represented as a circle with a radius of 5 pixels (fits in a 10x10 box).
     *
     * @param g The Graphics object used for rendering the AntiSocialAgent.
     */

    public void draw(Graphics g) {
        if (!moved) g.setColor(new Color(255, 0, 0));    // Dark red if the agent hasn't moved
        else g.setColor(new Color(255, 125, 125));        // Light red if the agent has moved

        g.fillOval((int) getX(), (int) getY(), 5, 5);  // Draw the agent as a 10x10 oval (radius 5)
    }

     /**
     * Updates the state of the AntiSocialAgent.
     * If there are multiple agents within the interaction radius, the AntiSocialAgent moves in a
     * random direction, avoiding the group. It checks that the new position is within the bounds
     * of the landscape, and updates its position if valid. Otherwise, the agent doesn't move.
     *
     * @param scape The landscape that contains all agents, used for determining neighbors.
     */

    public void updateState(Landscape scape){
        LinkedList<Agent> neighbors = scape.getNeighbors(getX(), getY(), radius);
        Random randomGenerator = new Random();

        // If there are multiple neighbors, the agent moves away randomly
        if (neighbors.size() > 1) {
            double changeX = randomGenerator.nextDouble(-10, 10);
            double changeY = randomGenerator.nextDouble(-10, 10);
            
            // Ensure the agent remains within the bounds of the landscape
            if ((changeX + getX() > scape.getWidth()) || (changeX + getX() < 0))
                changeX *= -1;
            if ((changeY + getY() > scape.getHeight()) || (changeY + getY() < 0))
                changeY *= -1;

            // Update the agent's position and mark it as having moved
            setX(getX() + changeX);
            setY(getY() + changeY);
            moved = true;
        }
        else
             // If no nearby agents, the agent doesn't move
            moved = false;
    }
}