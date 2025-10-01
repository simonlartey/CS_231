/*
File Name:   LinkedList.java
Author:      Lartey Simon
Date:        10/03/2024
Description: This class defines a CuriousAgent that extends the Agent class. 
             The CuriousAgent behaves based on the number of neighboring agents: 
             it moves toward groups if there are fewer than 3 neighbors and moves away 
             from larger groups (more than 3 neighbors). The agent is drawn in green, 
             with a lighter shade when it moves.
How to Compile: javac -cp . project_3/CuriousAgent.java
How to Run:    N/A (This class is part of a larger simulation and invoked by a simulation controller.)
*/





package project_3;

import java.awt.*;
import lab_3.LinkedList;

public class CuriousAgent extends Agent {
    
    /**
     * Creates a new CuriousAgent
     *
     * @param x0     The x position of the curious agent.
     * @param y0     The y position of the curious agent.
     * @param radius The radius of the curious agent.
     */
    public CuriousAgent(double x0, double y0, int radius) {
        super(x0, y0, radius);
        moved = false;
    }

    /**
     * Draws the curious agent.
     *
     * @param g A Graphics object required for drawing the agent.
     */
    public void draw(Graphics g) {
        if (!moved) g.setColor(new Color(0, 255, 0)); // Dark green for no movement
        else g.setColor(new Color(125, 255, 125)); // Light green for movement

        g.fillOval((int) getX(), (int) getY(), 10, 10);
    }

    /**
     * Updates the state of the curious agent.
     *
     * @param scape A Landscape of agents in which the agent is located.
     */
    
    
     public void updateState(Landscape scape) {
        LinkedList<Agent> neighbors = scape.getNeighbors(getX(), getY(), radius);
    
        if (neighbors.size() > 0) {
            double centerX = 0;
            double centerY = 0;
    
            // Calculate center of mass of neighbors
            for (Agent agent : neighbors) {
                centerX += agent.getX();
                centerY += agent.getY();
            }
            centerX /= neighbors.size();
            centerY /= neighbors.size();
    
            double deltaX = centerX - getX();
            double deltaY = centerY - getY();
            double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
            double stepSize = Math.min(10, distance); // Limit movement to a max of 10 units per update
    
            if (neighbors.size() <= 3) {
                // Move towards if fewer than 3 neighbors
                //System.out.println("CuriousAgent moving towards a group of fewer than 3 neighbors.");
                if (distance > 0) {
                    setX(getX() + (deltaX / distance) * stepSize);
                    setY(getY() + (deltaY / distance) * stepSize);
                    moved = true;
                } else {
                    moved = false;
                }
            } else {
                // Move away if more than 3 neighbors
                //System.out.println("CuriousAgent moving away from a group of more than 3 neighbors.");
                if (distance > 0) {
                    setX(getX() - (deltaX / distance) * stepSize);
                    setY(getY() - (deltaY / distance) * stepSize);
                    moved = true;
                } else {
                    moved = false;
                }
            }
        } else {
            moved = false; // No neighbors, no movement
        }
    }
    
}
