

/*
File Name:   LinkedList.java
Author:      Lartey Simon
Date:        10/03/2024
Description: This class defines a BoundaryAvoidingAgent that extends the Agent class. 
             The agent moves within a landscape, avoiding boundaries by adjusting its position 
             when it gets too close to the edges. The agent's movement is random unless 
             proximity to the boundary triggers avoidance. 
             The agent is drawn in yellow, with a lighter shade when it moves.
How to Compile: javac -cp . project_3/BoundaryAvoidingAgent.java
How to Run:    N/A (This class is meant to be part of a larger simulation and called from a main simulation class.)
*/


package project_3;

import java.awt.*;
import java.util.Random;

public class BoundaryAvoidingAgent extends Agent {
    private static final int BOUNDARY_THRESHOLD = 50; // How close to the boundary triggers avoidance

    /**
     * Creates a new BoundaryAvoidingAgent
     *
     * @param x0     The x position of the agent.
     * @param y0     The y position of the agent.
     * @param radius The radius of the agent.
     */
    public BoundaryAvoidingAgent(double x0, double y0, int radius) {
        super(x0, y0, radius);
        moved = false;
    }

    /**
     * Draws the boundary-avoiding agent.
     *
     * @param g A Graphics object required for drawing the agent.
     */
    public void draw(Graphics g) {
        if (!moved) g.setColor(new Color(255, 255, 0)); // Yellow for no movement
        else g.setColor(new Color(255, 255, 125)); // Light yellow for movement

        g.fillOval((int) getX(), (int) getY(), 10, 10);
    }

    /**
     * Updates the state of the boundary-avoiding agent by ensuring it moves away from the edges.
     *
     * @param scape A Landscape of agents in which the agent is located.
     */
    public void updateState(Landscape scape) {
        Random random = new Random();
        double changeX = random.nextDouble() * 10 - 5; // Random change between -5 and 5
        double changeY = random.nextDouble() * 10 - 5;
    
        // Check proximity to boundaries
        if (getX() < BOUNDARY_THRESHOLD) {
            changeX = Math.abs(changeX); // Move right
            //System.out.println("BoundaryAvoidingAgent is avoiding left boundary.");
        } else if (getX() > scape.getWidth() - BOUNDARY_THRESHOLD) {
            changeX = -Math.abs(changeX); // Move left
            //System.out.println("BoundaryAvoidingAgent is avoiding right boundary.");
        }
    
        if (getY() < BOUNDARY_THRESHOLD) {
            changeY = Math.abs(changeY); // Move down
            //System.out.println("BoundaryAvoidingAgent is avoiding top boundary.");
        } else if (getY() > scape.getHeight() - BOUNDARY_THRESHOLD) {
            changeY = -Math.abs(changeY); // Move up
            //System.out.println("BoundaryAvoidingAgent is avoiding bottom boundary.");
        }
    
        setX(getX() + changeX);
        setY(getY() + changeY);
        moved = true;
    }
    
}

