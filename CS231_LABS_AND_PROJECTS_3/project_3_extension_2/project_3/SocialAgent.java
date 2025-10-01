/*
File Name:   LinkedList.java
Author:      Lartey Simon
Date:        10/03/2024
Description: This class defines a SocialAgent that extends the Agent class. 
             The SocialAgent moves towards the center of mass of neighboring agents, 
             creating clusters over time. The agent's movement depends on the distance to neighbors 
             and is represented visually in blue, with a lighter shade indicating movement.
How to Compile: javac -cp . project_3/SocialAgent.java
How to Run:    N/A (This class is part of a larger simulation and invoked by a simulation controller.)
*/





package project_3;

import java.awt.*;
import lab_3.LinkedList;

public class SocialAgent extends Agent {

    public SocialAgent(double x0, double y0, int radius) {
        super(x0, y0, radius);
        moved = false;
    }

    @Override
    public void draw(Graphics g) {
        if (!moved) g.setColor(new Color(0, 0, 255));
        else g.setColor(new Color(125, 125, 255));

        g.fillOval((int) getX(), (int) getY(), 10, 10);
    }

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

            // Move towards the center of mass
            double deltaX = centerX - getX();
            double deltaY = centerY - getY();
            double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY);

            // Apply a minimal threshold for movement
            double stepSize = Math.min(20, distance + 1);  // Increased step size and added threshold
            if (distance > 0) {
                setX(getX() + (deltaX / distance) * stepSize);
                setY(getY() + (deltaY / distance) * stepSize);
                moved = true;
                //System.out.println("SocialAgent moved to (" + getX() + ", " + getY() + ")");
            } else {
                moved = false;
                //System.out.println("SocialAgent did not move.");
            }
        } else {
            moved = false;
           // System.out.println("SocialAgent did not move, no neighbors.");
        }
    }
}
