package project_3;

import java.awt.*;
import lab_3.LinkedList;

/**
 * The SocialAgent class represents agents that move towards other agents, forming groups.
 * It extends the Agent class and implements behavior for moving towards the center of mass of neighboring agents.
 */

public class SocialAgent extends Agent {


    /**
     * Constructor for SocialAgent. Initializes the agent at a specific position (x0, y0) with a defined interaction radius.
     * The agent's initial movement state is set to false.
     *
     * @param x0     The initial x-coordinate of the agent.
     * @param y0     The initial y-coordinate of the agent.
     * @param radius The radius within which the agent considers others as neighbors.
     */

    public SocialAgent(double x0, double y0, int radius) {
        super(x0, y0, radius);
        moved = false;            // Initially, the agent has not moved

    }


     /**
     * Renders the SocialAgent on the screen. The agent is represented as a blue circle.
     * If the agent has moved, it is drawn in a lighter shade of blue; otherwise, it is drawn in a darker shade.
     *
     * @param g The Graphics object used to draw the agent.
     */

    @Override
    public void draw(Graphics g) {
        if (!moved) g.setColor(new Color(0, 0, 255));
        else g.setColor(new Color(125, 125, 255));

        g.fillOval((int) getX(), (int) getY(), 10, 10);
    }



    /**
     * Updates the state of the SocialAgent by moving it towards the center of mass of its neighboring agents.
     * If there are no neighbors, the agent does not move.
     *
     * @param scape The landscape that contains all agents. Used to find the neighbors of this agent.
     */

    public void updateState(Landscape scape) {

        // Get a list of neighboring agents within the specified radius

        LinkedList<Agent> neighbors = scape.getNeighbors(getX(), getY(), radius);
        
        // Move towards neighbors only if there are any
    
        if (neighbors.size() > 0) {
            double centerX = 0;
            double centerY = 0;

            // Calculate center of mass of neighbors
            for (Agent agent : neighbors) {
                centerX += agent.getX();                  // Average x-coordinate of neighbors
                centerY += agent.getY();                  // Average y-coordinate of neighbors

            }
            centerX /= neighbors.size();
            centerY /= neighbors.size();

            
            // Calculate the direction towards the center of mass
            double deltaX = centerX - getX();       
            double deltaY = centerY - getY();
            double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY);   // Calculate distance to center

            
            // Move towards the center of mass with a maximum step size
            double stepSize = Math.min(20, distance + 1);  // Increased step size and added threshold
            if (distance > 0) {
                // Update position in the direction of the center of mass
                setX(getX() + (deltaX / distance) * stepSize);
                setY(getY() + (deltaY / distance) * stepSize);
                moved = true;                              // Mark the agent as having moved
                System.out.println("SocialAgent moved to (" + getX() + ", " + getY() + ")");
            } else {
                moved = false;                         // If no movement occurred, mark the agent as not moved
                System.out.println("SocialAgent did not move.");
            }
        } else {
            // No neighbors, so the agent does not move
            moved = false;
            System.out.println("SocialAgent did not move, no neighbors.");
        }
    }
}
