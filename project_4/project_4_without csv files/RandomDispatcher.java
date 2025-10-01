/*
File Name:   RandomDispatcher.java
Author:      Simon Lartey
Date:        10/19/2024
Description:  * Description: An extension of the JobDispatcher class that allocates incoming 
 *              jobs randomly to one of the available servers. This dispatcher 
 *              demonstrates a non-deterministic job allocation strategy.
 * Usage:       Instantiate this class and pass it to the ServerFarmSimulation 
 *              to observe how jobs are distributed randomly across servers.
 
How to Run:  N/A
*/


import java.util.Random;

public class RandomDispatcher extends JobDispatcher {
    /**
     * Constructs a RandomDispatcher, initializing the server farm with the 
     * specified number of servers. Calls the parent class constructor to set 
     * up the dispatcher and its visualization.
     *
     * @param k       The number of servers to manage in this dispatcher.
     * @param showViz A boolean indicating whether the server farm's visualization 
     *                should be displayed during the simulation.
     */

    public RandomDispatcher(int k, boolean showViz) {
        super(k, showViz);                             // Call the parent constructor to initialize servers.

    }

    /**
     * Selects a server randomly from the pool of available servers to handle the 
     * given job. This method introduces a non-deterministic scheduling strategy, 
     * where any server has an equal chance of receiving the next job, regardless 
     * of workload or current state.
     *
     * @param job The job to be assigned to a randomly selected server.
     * @return A randomly chosen Server object from the available servers.
     */
    @Override
    public Server pickServer(Job job) {
        Random random = new Random();                           // Create a new Random object for generating indices.
        int randomIndex = random.nextInt(servers.size());      // Generate a random index.
        return servers.get(randomIndex);                      // Return the server at the generated index.
    }
}
