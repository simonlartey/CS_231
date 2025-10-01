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

public class AntiSocialAgent extends Agent {

    public AntiSocialAgent(double x0, double y0, int radius) {
        super(x0, y0, radius);
        moved = false;
    }

    @Override
    public void draw(Graphics g) {
        if (!moved) g.setColor(new Color(255, 0, 0));
        else g.setColor(new Color(255, 125, 125));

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
                //System.out.println("AntiSocialAgent moved to (" + getX() + ", " + getY() + ")");
            } else {
                moved = false;
                //System.out.println("AntiSocialAgent did not move.");
            }
        } else {
            moved = false;
            //System.out.println("AntiSocialAgent did not move, no neighbors.");
        }
    }
}
