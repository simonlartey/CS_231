import java.util.Arrays;
import java.util.List;

/*
file name:      ServerFarmSimulation.java
author:         Simon Lartey
description:    Simulates multiple dispatchers and prints their performance.
How to run: java ServerFarmSimulation
*/

public class ServerFarmSimulation {

    public static void main(String[] args) {
        // Settings for the experiments
        int numServers = 34;
        int numJobs = 10000000;
        int meanArrivalTime = 3;
        int meanProcessingTime = 100;
        boolean showViz = false;

        // List of dispatcher types to run
        List<String> dispatchers = Arrays.asList("random", "round", "shortest", "least");

        // Run simulation for each dispatcher type
        for (String type : dispatchers) {
            System.out.println("\nRunning simulation for: " + type + " dispatcher");
            JobDispatcher dispatcher = createDispatcher(type, numServers, showViz);
            runSimulation(dispatcher, numJobs, meanArrivalTime, meanProcessingTime);
            System.out.printf("Dispatcher: %s, Avg. Wait time: %.2f\n", 
                                type, dispatcher.getAverageWaitingTime());

            // Export wait times to CSV
            String filename = type + "_dispatcher_wait_times.csv";
            dispatcher.exportWaitTimesToCSV(filename);
            System.out.println("Wait times exported to " + filename);
        }
    }

    /**
     * Creates the appropriate JobDispatcher based on the type.
     */
    private static JobDispatcher createDispatcher(String type, int numServers, boolean showViz) {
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

    /**
     * Runs the simulation with the given dispatcher and settings.
     */
    private static void runSimulation(JobDispatcher dispatcher, int numJobs, 
                                      int meanArrivalTime, int meanProcessingTime) {
        JobMaker jobMaker = new JobMaker(meanArrivalTime, meanProcessingTime);
        for (int i = 0; i < numJobs; i++) {
            dispatcher.handleJob(jobMaker.getNextJob());
        }
        dispatcher.finishUp(); // Ensure all jobs are processed
    }
}
