/*
File Name:   JobDispatcher.java
Author:      Simon Lartey
Date:        10/19/2024
Description:  Abstract class for managing a collection of servers and 
              dispatching jobs to them according to a scheduling strategy.
              This class provides core functionalities for handling system 
              time, visualizing the server farm, and tracking job statistics.
How to Run:  N/A
*/


import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

public abstract class JobDispatcher {

    // List of servers managed by this dispatcher.

    protected ArrayList<Server> servers;

    // Tracks the current system time of the dispatcher.

    double time;

    
    // Visualizes the state of servers and jobs in the dispatcher.

    ServerFarmViz serverFarmViz;

    // Total number of jobs processed by this dispatcher.

    int numJobsHandled;

    /**
     * Constructor: Initializes a JobDispatcher with a specified number of servers.
     * 
     * @param k       The number of servers to be created and managed.
     * @param showViz If true, enables visualization of the server farm.
     */

    public JobDispatcher(int k, boolean showViz) {
        servers = new ArrayList<>();

        // Create and add k servers to the server list.
        for (int i = 0; i < k; i ++)
            servers.add(new Server());

        // Initialize the system time and job count to 0.
        time = 0.0;
        numJobsHandled = 0;

        // Create the visualization component for this dispatcher.
        serverFarmViz = new ServerFarmViz(this, showViz);
    }

    /**
     * Retrieves the current system time of the dispatcher.
     *
     * @return A double representing the current system time.
     */

    public double getTime() {
        return time;
    }

   /**
     * Retrieves the list of servers managed by the dispatcher.
     *
     * @return An ArrayList containing the servers.
     */

    public ArrayList<Server> getServerList() {
        return servers;
    }

    /**
     * Advances the system time to the specified time and updates all servers.
     * Each server processes its queue up to the new system time.
     *
     * @param time The new system time to advance to.
     */

    public void advanceTimeTo(double time) {
        this.time = time;

        // Ensure all servers process jobs up to the new time.
        for (Server server : servers)
            server.processTo(time);
    }

    /**
     * Handles an incoming job by advancing the system time, selecting a server,
     * assigning the job to the chosen server, and updating the visualization.
     *
     * @param job The job to be handled by the dispatcher.
     */
    public void handleJob(Job job) {
        // Advance time to the job's arrival time.
        advanceTimeTo(job.getArrivalTime());
       
       // Repaint the visualization to reflect the new state.
        serverFarmViz.repaint();

        // Pick an appropriate server to handle the job.
        pickServer(job).addJob(job);

        // Update the visualization after the job assignment.
        serverFarmViz.repaint();

        // Increment the total number of jobs handled.
        numJobsHandled++;
    }

    
    
    
    
    
    
    /**
     * Advances the system time to the earliest point when all jobs are completed.
     * This ensures the simulation processes all pending jobs across all servers.
     */
    public void finishUp(){
        double earliestTime = 0.0;

        // Determine the latest completion time across all servers.
        for (Server server: servers)
            if (server.getRemainingTime() > earliestTime)
                earliestTime = server.getRemainingTime();


        // Advance time to when all jobs are finished.
        advanceTimeTo(time + earliestTime);
    }


    /**
     * Retrieves the total number of jobs handled by the dispatcher.
     *
     * @return The total count of handled jobs.
     */
    public int getNumJobsHandled(){
        return numJobsHandled;
    }

    /**
     * Computes the average waiting time for all handled jobs.
     *
     * @return The average waiting time across all jobs, or 0.0 if no jobs were handled.
     */
    public double getAverageWaitingTime() {
        double totalWaitingTime = 0.0;

        // Sum up the waiting time for each job.
        for(Server server: servers) {
            totalWaitingTime += server.getTotalWaitingTime();
        }

        return totalWaitingTime / servers.size();
    }

    /**
     * Abstract method to select the appropriate server for a given job.
     * The selection strategy will be defined by concrete subclasses.
     *
     * @param job The job to be assigned to a server.
     * @return The selected server for the given job.
     */
    public abstract Server pickServer(Job job);

    /**
     * Draws the current state of the server farm visualization.
     * This method is used by the ServerFarmViz component to render the GUI.
     *
     * @param g The Graphics object used for drawing.
     */
    public void draw(Graphics g) {
        // Calculate the vertical separation between server visuals.
        double sep = (ServerFarmViz.HEIGHT - 20) / (getServerList().size() + 2.0);

        // Display the current system time and number of jobs handled.
        g.drawString("Time: " + getTime(), (int) sep, ServerFarmViz.HEIGHT - 20);
        g.drawString("Jobs handled: " + getNumJobsHandled(), (int) sep, ServerFarmViz.HEIGHT - 10);
        
        // Draw each server in alternating colors.
        for(int i = 0; i < getServerList().size(); i++){
            getServerList().get( i ).draw(g, (i % 2 == 0) ? Color.GRAY : Color.DARK_GRAY, (i + 1) * sep, getServerList().size());
        }
    }


}
