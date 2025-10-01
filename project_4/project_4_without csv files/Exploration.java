import java.io.FileWriter;
import java.io.IOException;

/*
  File Name:   Exploration.java
  Author:      Simon Lartey
  Date:        10/19/2024
  Description: This class runs experiments to compare the performance of different 
               job dispatchers and analyze how changing the number of servers impacts 
               the average job waiting time. The results are formatted for readability 
               and saved to a CSV for further analysis.
  Usage:       Run this class to observe the performance of dispatchers and generate 
               data for analyzing load balancing strategies.
  How to run: NA
 */

public class Exploration {

    public static void main(String[] args) {
    // Experiment configuration: number of jobs, job parameters, and visualization.
        int meanArrivalTime = 3;
        int meanProcessingTime = 100;
        int numJobs = 10000000;
        boolean showViz = false;     // Visualization off for faster results

         
        // Experiment 1: Comparing four dispatchers with 34 servers.
        System.out.println("Experiment 1: Comparing Dispatchers with 34 Servers");
        compareDispatchers(34, numJobs, meanArrivalTime, meanProcessingTime, showViz);

        // Experiment 2: Analyzing ShortestQueueDispatcher with 30 to 40 servers.
        System.out.println("\nExperiment 2: Analyzing ShortestQueue Dispatcher with 30 to 40 Servers");
        analyzeShortestQueue(numJobs, meanArrivalTime, meanProcessingTime, showViz);
    }

    
    
      /**
     * Compares the average waiting time across four different job dispatchers 
     * (Random, Round-Robin, ShortestQueue, and LeastWork) using the specified settings.
     * The results are printed in a tabular format for easy comparison.
     * 
     * @param numServers        Number of servers in the server farm.
     * @param numJobs           Total number of jobs to simulate.
     * @param meanArrivalTime   Average time between job arrivals.
     * @param meanProcessingTime Average job processing time.
     * @param showViz           Boolean flag to enable or disable visualization.
     */

    private static void compareDispatchers(
        int numServers, int numJobs, int meanArrivalTime, int meanProcessingTime, boolean showViz) {

        String[] dispatchers = {"random", "round", "shortest", "least"};
        System.out.printf("%-15s %-15s\n", "Dispatcher", "Avg. Wait Time");

        for (String type : dispatchers) {
            JobDispatcher dispatcher = createDispatcher(type, numServers, showViz);
            runSimulation(dispatcher, numJobs, meanArrivalTime, meanProcessingTime);
            System.out.printf("%-15s %-15.2f\n", type, dispatcher.getAverageWaitingTime());
        }
    }

  


     /**
     * Analyzes how the average waiting time changes for the ShortestQueueDispatcher 
     * as the number of servers increases from 30 to 40. Results are printed to the console 
     * and saved to a CSV file for further analysis.
     * 
     * @param numJobs           Total number of jobs to simulate.
     * @param meanArrivalTime   Average time between job arrivals.
     * @param meanProcessingTime Average job processing time.
     * @param showViz           Boolean flag to enable or disable visualization.
     */

    private static void analyzeShortestQueue(
        int numJobs, int meanArrivalTime, int meanProcessingTime, boolean showViz) {

        try (FileWriter writer = new FileWriter("shortest_queue_results.csv")) {

            // Write CSV header.
            writer.write("Number of Servers,Average Wait Time\n");


            // Simulate with server counts from 30 to 40 and log results.
            for (int numServers = 30; numServers <= 40; numServers++) {
                ShortestQueueDispatcher dispatcher =
                    new ShortestQueueDispatcher(numServers, showViz);
                runSimulation(dispatcher, numJobs, meanArrivalTime, meanProcessingTime);
                double avgWaitTime = dispatcher.getAverageWaitingTime();


                // Log results to both the console and the CSV file.
                writer.write(numServers + "," + avgWaitTime + "\n");
                System.out.printf("Servers: %d, Avg. Wait Time: %.2f\n", numServers, avgWaitTime);
            }

            System.out.println("Results saved to shortest_queue_results.csv.");
        } catch (IOException e) {
            System.err.println("Error writing to CSV: " + e.getMessage());
        }
    }

     /**
     * Runs the server farm simulation using the specified dispatcher and job parameters.
     * This method processes all jobs sequentially and ensures that the dispatcher completes 
     * any remaining work before concluding the simulation.
     * 
     * @param dispatcher        The dispatcher used to allocate jobs to servers.
     * @param numJobs           Total number of jobs to simulate.
     * @param meanArrivalTime   Average time between job arrivals.
     * @param meanProcessingTime Average job processing time.
     */


    private static void runSimulation(
        JobDispatcher dispatcher, int numJobs, int meanArrivalTime, int meanProcessingTime) {

        JobMaker jobMaker = new JobMaker(meanArrivalTime, meanProcessingTime);

        // Generate and handle each job sequentially.
        for (int i = 0; i < numJobs; i++) {
            dispatcher.handleJob(jobMaker.getNextJob());
        }
        // Ensure the dispatcher completes all pending jobs.
        dispatcher.finishUp();
    }

    
    /**
     * Creates an instance of the appropriate dispatcher based on the given type.
     * This factory method abstracts away the logic for initializing different dispatchers.
     * 
     * @param type      The type of dispatcher to create ("random", "round", "shortest", or "least").
     * @param numServers Number of servers to initialize for the dispatcher.
     * @param showViz   Boolean flag to enable or disable visualization.
     * @return A JobDispatcher instance of the specified type.
     */
    
    private static JobDispatcher createDispatcher(
        String type, int numServers, boolean showViz) {

        switch (type) {
            case "random":
                return new RandomDispatcher(numServers, showViz);
            case "round":
                return new RoundRobinDispatcher(numServers, showViz);
            case "shortest":
                return new ShortestQueueDispatcher(numServers, showViz);
            case "least":
                return new LeastWorkDispatcher(numServers, showViz);
            default:
                throw new IllegalArgumentException("Invalid dispatcher type: " + type);
        }
    }
}

