/*
File Name:   LeastWorkDispatcher.java
Author:      Simon Lartey
Date:        10/19/2024
 Description: A subclass of JobDispatcher that assigns incoming jobs to the 
               server with the least remaining processing time in its queue. 
               This strategy aims to minimize delays by balancing workloads 
               across servers. If multiple servers have the same remaining time, 
               one is chosen arbitrarily.
  Usage:       Use this dispatcher in the ServerFarmSimulation to observe how 
               it balances workloads by prioritizing servers with lighter queues.
 
How to Run:  N/A
*/

public class LeastWorkDispatcher extends JobDispatcher {
    /**
     * Initializes a new LeastWorkDispatcher, setting up the specified number of servers. 
     * The dispatcher ensures jobs are directed to servers with the least remaining workload. 
     * Visualization can be enabled by setting the showViz flag to true.
     * 
     * @param k       The number of servers to manage.
     * @param showViz A boolean indicating whether to enable visualization of the server farm.
     */


    public LeastWorkDispatcher(int k, boolean showViz) {
        super(k, showViz);
    }

   /**
     * Selects the server with the least remaining processing time to handle the given job.
     * This strategy prioritizes servers with lighter workloads to reduce waiting times.
     * If multiple servers have the same remaining processing time, one is selected arbitrarily.
     * 
     * @param job The job to be assigned to a server.
     * @return The server with the least remaining workload at the time of selection.
     */
    @Override


    public Server pickServer(Job job) {

        // Initialize with the first server's remaining time as the minimum.
        double minRemainingTime = servers.getFirst().getRemainingTime();
        Server selectedServer = servers.getFirst();

        // Iterate over all servers to find the one with the least remaining processing time.
        for (Server server : servers) {
            if (server.getRemainingTime() < minRemainingTime) {
                minRemainingTime = server.getRemainingTime();  // Update the minimum remaining time
                selectedServer = server;                       // Select the server with the lighter workload.
            }
        }

        // Return the server with the least remaining processing time.
        return selectedServer;
    }
}