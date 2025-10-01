/*
File Name:   Server.java
Author:      Simon Lartey
Date:        10/19/2024
Description: Implementation of a server in a server farm simulation. 
 *           Manages a queue of jobs, tracks system time, and calculates 
 *           statistics for job processing and waiting times.

 How to Run:  N/A
*/


import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Toolkit;


public class Server {
    
    /** 
     * A queue of jobs managed by the server, stored as a linked list. 
     * Jobs are processed in a first-in, first-out (FIFO) manner.
     */

    private LinkedList<Job> queue;

    /** Tracks the current system time of the server, updated as jobs are processed. */
    private double time;

    /** Accumulates the total waiting time across all jobs handled by the server. */
    private double totalWaitingTime;

    /** 
     * Holds the remaining processing time required to complete all jobs currently in the queue.
     * This field is updated whenever jobs are added, processed, or removed.
     */
    private double remainingTime;

    
    
    // Counts the total number of jobs that have been processed by this server. 
    private int numJobs;

    
    // Stores the current size of the job queue to enable faster access.
    private int size;

    /**
     * Constructs a new Server instance with all tracking fields initialized to zero.
     * The queue is initially empty, and the system time starts at zero.
     */
    public Server() {
        queue = new LinkedList<>();
        time = 0.0;
        totalWaitingTime = 0.0;
        remainingTime = 0.0;
        numJobs = 0;
        size = 0;
    }

    
    /**
     * Adds a new job to the server's queue, increasing the remaining processing time accordingly.
     * 
     * @param job The job to be added to the queue.
     */
    public void addJob(Job job) {
        
        queue.offer(job); // Add the job to the end of the queue.
        remainingTime += job.getProcessingTimeNeeded();
        size++;  // Increment the queue size.
    }

     /**
     * Advances the system time to the specified value, processing jobs until the new time is reached.
     * If a job is completed during this period, it is removed from the queue, and relevant statistics are updated.
     * 
     * @param time The target system time to which processing should be advanced.
     */
    public void processTo(double time) {
       
        double timeLeft = time - this.time;   // Calculate the time available for processing.

        
        // Process jobs in the queue while time is available and the queue is not empty.

        while (timeLeft > 0 && size > 0) { // extension: check that the queue is not empty.

            Job currentJob = queue.peek();  // Get the job at the front of the queue.

            double timeToProcessFor = Math.min(timeLeft, currentJob.getProcessingTimeRemaining());
            currentJob.process(timeToProcessFor, this.time);   // Process the job.
            timeLeft -= timeToProcessFor;                       // Decrement available time.
            remainingTime -= timeToProcessFor;

            // If the job is finished, remove it from the queue and update statistics.
            if (currentJob.isFinished()) {
                numJobs++;
                totalWaitingTime += currentJob.timeInQueue();
                queue.poll();          // Remove the completed job from the queue.
                size--;                // Decrease the queue size.
            }
        }

        // Update the server's system time to the specified value.
        this.time = time;
    }

    /**
     * Returns the total remaining processing time required for all jobs in the queue.
     * 
     * @return The remaining processing time in the queue.
     */
    public double remainingWorkInQueue() {
        return remainingTime;
    }

    /**
     * Returns the current size of the job queue.
     * 
     * @return The number of jobs currently in the queue.
     */
    public int size() {
        return size;
    }

   /**
     * Renders a visual representation of the server's state on the provided canvas.
     * The visualization includes the amount of remaining work and the number of jobs in the queue.
     * 
     * @param g               The Graphics object used to draw the server.
     * @param c               The color used to render the server.
     * @param loc             The y-coordinate on the canvas for this server.
     * @param numberOfServers The total number of servers in the simulation.
     */


    public void draw(Graphics g, Color c, double loc, int numberOfServers) {
        double sep = (ServerFarmViz.HEIGHT - 20) / (numberOfServers + 2.0);
         // Set font size based on screen resolution.

        g.setColor(Color.BLACK);
        g.setFont(new Font(g.getFont().getName(), g.getFont().getStyle(), (int) (72.0 * (sep * .5) / Toolkit.getDefaultToolkit().getScreenResolution())));

        // Draw text showing the remaining work and job count.
        g.drawString("Work: " + (remainingWorkInQueue() < 1000 ? remainingWorkInQueue() : ">1000"), 2, (int) (loc + .2 * sep));
        g.drawString("Jobs: " + (size() < 1000 ? size() : ">1000"), 5, (int) (loc + .55 * sep));
        
        // Draw a rectangle representing the workload and an oval indicating server state.
        g.setColor(c);
        g.fillRect((int) (3 * sep), (int) loc, (int) (.8 * remainingWorkInQueue()), (int) sep);
        g.drawOval(2 * (int) sep, (int) loc, (int) sep, (int) sep);
        if (remainingWorkInQueue() == 0) g.setColor(Color.GREEN.darker());
        else g.setColor(Color.RED.darker());
        g.fillOval(2 * (int) sep, (int) loc, (int) sep, (int) sep);
    }

     
    /**
     * Retrieves the total remaining processing time for jobs in the queue.
     * 
     * @return The total remaining processing time.
     */
    public double getRemainingTime() {
        return remainingTime;
    }

    /**
     * Returns the cumulative waiting time for all jobs processed by this server.
     * @return The total waiting time for all completed jobs.
     */
    public double getTotalWaitingTime() {
        return totalWaitingTime;
    }
}
