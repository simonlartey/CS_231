/*
File Name:   Agent.java
Author:      Simon Lartey
Date:        10/03/2024
Description: Abstract class representing an agent in a 2D simulation inspired by Growing Artificial Societies by Epstein and Axtell.
             This class provides the base functionality for agents, including storing position, radius, and movement status.
How to Run:  N/A
*/

package project_3;

import java.awt.*;

public abstract class Agent {

    /**
     * The x-coordinate (horizontal position) of the agent on the grid.
     */
    private double x;

    /**
     * The y-coordinate (vertical position) of the agent on the grid.
     */
    private double y;

    /**
     * The radius within which the agent considers other agents as neighbors.
     * This field is protected to allow access in subclasses.
     */
    protected int radius;

    /**
     * Indicates whether the agent has moved since the last update.
     * This field is protected to allow access in subclasses.
     */
    protected boolean moved;

    /**
     * Constructs an agent at the specified (x0, y0) coordinates with a given radius.
     *
     * @param x0     The initial x-coordinate of the agent.
     * @param y0     The initial y-coordinate of the agent.
     * @param radius The radius within which the agent considers other agents as neighbors.
     */
    public Agent(double x0, double y0, int radius) {
        this.x = x0;
        this.y = y0;
        this.radius = radius;
    }

    /**
     * Gets the current x-coordinate of the agent.
     *
     * @return The x-coordinate of the agent.
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the current y-coordinate of the agent.
     *
     * @return The y-coordinate of the agent.
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the radius within which the agent considers other agents as neighbors.
     *
     * @return The radius of the agent.
     */
    public int getRadius() {
        return radius;
    }

    /**
     * Returns whether the agent moved during the last update.
     *
     * @return True if the agent moved, false otherwise.
     */
    public boolean getMoved() {
        return moved;
    }

    /**
     * Sets the x-coordinate of the agent to a new value.
     *
     * @param newX The new x-coordinate of the agent.
     */
    public void setX(double newX) {
        x = newX;
    }

    /**
     * Sets the y-coordinate of the agent to a new value.
     *
     * @param newY The new y-coordinate of the agent.
     */
    public void setY(double newY) {
        y = newY;
    }

    /**
     * Sets the radius of the agent to a new value.
     *
     * @param newRadius The new radius within which the agent considers other agents as neighbors.
     */
    public void setRadius(int newRadius) {
        radius = newRadius;
    }

    /**
     * Returns a string representation of the agent's position.
     *
     * @return A string showing the agent's x and y coordinates in the format "(x, y)".
     */
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    /**
     * Updates the agent's state based on its surroundings.
     * This method must be implemented by subclasses to define specific agent behaviors.
     *
     * @param scape The landscape containing all agents in the simulation.
     */
    public abstract void updateState(Landscape scape);

    /**
     * Draws the agent on the screen.
     * Subclasses must implement this method to define how the agent is visualized.
     *
     * @param g A Graphics object used for drawing the agent.
     */
    public abstract void draw(Graphics g);
}
