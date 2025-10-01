/*
File Name:   ShortestQueueDispatcher.java
Author:      Simon Lartey
Date:        10/19/2024
  Description: An extension of the JobDispatcher class that assigns incoming jobs 
               to the server with the shortest queue, ensuring a balanced load 
               across servers. If multiple servers have the same smallest queue size, 
               one is selected arbitrarily.
  Usage:       Use this dispatcher in the ServerFarmSimulation to observe how jobs 
               are dynamically allocated to minimize server workload imbalance.
How to Run:  N/A
*/




public class ShortestQueueDispatcher extends JobDispatcher {
    
    /**
     * Constructs a ShortestQueueDispatcher with the specified number of servers.
     * Calls the parent class constructor to initialize the server farm and optional visualization.
     * 
     * @param k       The number of servers to manage.
     * @param showViz A boolean indicating whether to enable visualization of the server farm.
     */
    
    
     public ShortestQueueDispatcher(int k, boolean showViz){
        super(k, showViz);    // Call the parent class constructor to set up the server farm                   
    }

    /**
     * Selects the server with the smallest queue to handle the given job. This method 
     * iterates over all servers, comparing their queue sizes to find the one with the 
     * fewest jobs. If multiple servers have the same queue size, one of them is 
     * selected arbitrarily.
     * 
     * @param job The incoming job that needs to be dispatched to a server.
     * @return The server with the shortest queue at the time of selection.
     */
    @Override
    public Server pickServer(Job job){

         // Initialize with the first server as the current minimum.
        int minQueueLength = servers.getFirst().size();
        Server selectedServer = servers.getFirst();

       // Iterate through all servers to find the one with the smallest queue.
        for (Server server: servers){
            if (server.size() < minQueueLength){
                minQueueLength = server.size();           // Update the minimum queue size.
                selectedServer = server;                   // Select the server with the smaller queue.
            }
        }

        // Return the server that was found to have the shortest queue.
        return selectedServer;
    }
}