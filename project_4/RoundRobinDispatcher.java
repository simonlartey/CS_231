/*
File Name:   RoundRobinDispatcher.java
Author:      Simon Lartey
Date:        10/19/2024
 Description: This class extends the JobDispatcher and implements a round-robin 
               scheduling strategy for distributing jobs across multiple servers.
               Each server is selected sequentially in a cyclic manner, ensuring 
               all servers receive jobs in a fair and predictable order.
  Usage:       This dispatcher can be integrated into the ServerFarmSimulation to 
               observe how jobs are assigned systematically to servers without bias.
How to Run:  N/A
*/

public class RoundRobinDispatcher extends JobDispatcher {
    /** 
     * Tracks the total number of jobs dispatched by this dispatcher.
     * This counter ensures that the server selection rotates in sequence.
     */
    int numberOfDispatches;

    /**
     * Initializes a new RoundRobinDispatcher with the specified number of servers.
     * Calls the parent constructor to set up the server farm and any visualizations.
     * 
     * @param k       The number of servers to manage.
     * @param showViz A boolean flag indicating whether to visualize the server farm.
     */
    public RoundRobinDispatcher(int k, boolean showViz) {
        super(k, showViz);              // Initialize servers via the parent class.

        numberOfDispatches = 0;          // Start with zero dispatches.
    }

   /**
     * Selects a server using a round-robin strategy, ensuring that each server 
     * receives jobs in a cyclic order. The selection cycles through the list of 
     * servers, starting from the first server, and wrapping around to the beginning.
     * 
     * @param job The job to be dispatched to a server.
     * @return The selected server based on the round-robin order.
     */
    @Override
    public Server pickServer(Job job) {

         // Calculate the index of the next server using modulo arithmetic.
        int selectedServer = numberOfDispatches % servers.size();

        // Increment the dispatch counter to move to the next server on subsequent calls.
        numberOfDispatches ++;

        // Return the selected server from the list.
        return servers.get(selectedServer);
    }
}
