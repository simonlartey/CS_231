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
        // Settings for the experiments
        int meanArrivalTime = 3;
        int meanProcessingTime = 100;
        int numJobs = 10000000;
        boolean showViz = false;

        // **Required Result 1:** Compare the four dispatchers with 34 servers
        System.out.println("Experiment 1: Comparing Dispatchers with 34 Servers");
        compareDispatchers(34, numJobs, meanArrivalTime, meanProcessingTime, showViz);

        // **Required Result 2:** Vary number of servers from 30 to 40 with ShortestQueueDispatcher
        System.out.println("\nExperiment 2: Analyzing ShortestQueue Dispatcher with 30 to 40 Servers");
        analyzeShortestQueue(numJobs, meanArrivalTime, meanProcessingTime, showViz);
    }

    /**
     * Compares the performance of four dispatchers with the specified settings.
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
     * Analyzes the performance of the ShortestQueueDispatcher as the number of servers increases.
     */
    private static void analyzeShortestQueue(
        int numJobs, int meanArrivalTime, int meanProcessingTime, boolean showViz) {

        try (FileWriter writer = new FileWriter("shortest_queue_results.csv")) {
            writer.write("Number of Servers,Average Wait Time\n");

            for (int numServers = 30; numServers <= 40; numServers++) {
                ShortestQueueDispatcher dispatcher =
                    new ShortestQueueDispatcher(numServers, showViz);
                runSimulation(dispatcher, numJobs, meanArrivalTime, meanProcessingTime);
                double avgWaitTime = dispatcher.getAverageWaitingTime();
                writer.write(numServers + "," + avgWaitTime + "\n");
                System.out.printf("Servers: %d, Avg. Wait Time: %.2f\n", numServers, avgWaitTime);
            }

            System.out.println("Results saved to shortest_queue_results.csv.");
        } catch (IOException e) {
            System.err.println("Error writing to CSV: " + e.getMessage());
        }
    }

    /**
     * Runs the simulation with the specified dispatcher and settings.
     */
    private static void runSimulation(
        JobDispatcher dispatcher, int numJobs, int meanArrivalTime, int meanProcessingTime) {

        JobMaker jobMaker = new JobMaker(meanArrivalTime, meanProcessingTime);
        for (int i = 0; i < numJobs; i++) {
            dispatcher.handleJob(jobMaker.getNextJob());
        }
        dispatcher.finishUp();
    }

    /**
     * Creates the appropriate dispatcher based on the type.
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

