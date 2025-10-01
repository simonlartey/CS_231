import java.awt.Graphics;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


/**
 * Abstract base class for managing a collection of servers and distributing jobs among them.
 * This class provides methods for handling jobs, tracking system time, and calculating various 
 * statistical metrics such as average waiting time, variance, and standard deviation.
 * Concrete subclasses must implement the `pickServer` method to define specific job allocation strategies.
 */

public abstract class JobDispatcher {

    // List of servers managed by the dispatcher.
    protected ArrayList<Server> servers;

    // Tracks the current system time.
    protected double time;

    // Visualizes the server farm and job processing, if enabled.
    protected ServerFarmViz serverFarmViz;

    // Counts the total number of jobs handled so far.
    protected int numJobsHandled;

    // Stores the individual wait times of all jobs processed by the servers.
    protected List<Double> waitTimes;  


     /**
     * Constructs a new JobDispatcher with the specified number of servers.
     * Initializes the server farm, system time, and optional visualization.
     *
     * @param k       The number of servers to create and manage.
     * @param showViz A boolean indicating whether to enable visualization of the server farm.
     */


    public JobDispatcher(int k, boolean showViz) {
        servers = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            servers.add(new Server());
        }
        time = 0.0;
        numJobsHandled = 0;
        waitTimes = new ArrayList<>();
        serverFarmViz = new ServerFarmViz(this, showViz);
    }


    /**
     * Abstract method for selecting a server to handle the incoming job.
     * Each subclass must provide an implementation to define a specific job allocation strategy.
     *
     * @param job The job to be assigned to a server.
     * @return The server selected to handle the job.
     */


    public abstract Server pickServer(Job job);


    /**
     * Handles an incoming job by advancing the system time to the job's arrival time,
     * selecting an appropriate server, and adding the job to the server's queue.
     * The server farm visualization is refreshed before and after job assignment.
     *
     * @param job The job to be processed.
     */

    public void handleJob(Job job) {
        advanceTimeTo(job.getArrivalTime());
        serverFarmViz.repaint();
        pickServer(job).addJob(job);
        serverFarmViz.repaint();
        numJobsHandled++;
    }


    /**
     * Advances the system time to the specified time and processes all jobs
     * on each server up to that point.
     *
     * @param time The time to advance the system clock to.
     */

    public void advanceTimeTo(double time) {
        this.time = time;
        for (Server server : servers) {
            server.processTo(time);
        }
    }


    /**
     * Completes any remaining jobs across all servers by advancing the system time
     * to the point when all jobs have finished processing. It also collects wait times
     * from all servers for statistical analysis.
     */

    public void finishUp() {
        double earliestTime = 0.0;
        for (Server server : servers) {
            if (server.getRemainingTime() > earliestTime) {
                earliestTime = server.getRemainingTime();
            }
        }
        advanceTimeTo(time + earliestTime);

        // Collect all wait times from each server
        for (Server server : servers) {
            waitTimes.addAll(server.getAllWaitTimes());
        }
    }



      /**
     * Calculates and returns the average waiting time for all processed jobs.
     *
     * @return The average waiting time, or 0.0 if no jobs have been processed.
     */

    public double getAverageWaitingTime() {
        return waitTimes.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }


    /**
     * Calculates and returns the variance of the waiting times.
     *
     * @return The variance of the waiting times, or 0.0 if no jobs have been processed.
     */

    public double getVariance() {
        double mean = getAverageWaitingTime();
        return waitTimes.stream()
                        .mapToDouble(wait -> Math.pow(wait - mean, 2))
                        .average()
                        .orElse(0.0);
    }


    /**
     * Calculates and returns the standard deviation of the waiting times.
     *
     * @return The standard deviation of the waiting times, or 0.0 if no jobs have been processed.
     */
    public double getStandardDeviation() {
        return Math.sqrt(getVariance());
    }



    /**
     * Calculates a 95% confidence interval for the average waiting time.
     * Uses the standard error of the mean to compute the margin of error.
     *
     * @return A double array containing the lower and upper bounds of the 95% confidence interval.
     */

    public double[] getConfidenceInterval() {
        double mean = getAverageWaitingTime();
        double stdDev = getStandardDeviation();
        double marginOfError = 1.96 * stdDev / Math.sqrt(waitTimes.size());
        return new double[]{mean - marginOfError, mean + marginOfError};
    }


    /**
     * Exports the collected wait times to a CSV file for further analysis.
     *
     * @param filename The name of the file to which the wait times will be exported.
     */

    public void exportWaitTimesToCSV(String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("WaitTime\n");
            for (double waitTime : waitTimes) {
                writer.write(waitTime + "\n");
            }
            System.out.println("Wait times exported to " + filename);
        } catch (IOException e) {
            System.err.println("Error writing to CSV: " + e.getMessage());
        }
    }


    
    
    /**
     * Prints key statistical metrics about the job processing, including the
     * average waiting time, variance, standard deviation, and 95% confidence interval.
     */
    
    public void printStatistics() {
        System.out.println("Average Wait Time: " + getAverageWaitingTime());
        System.out.println("Variance: " + getVariance());
        System.out.println("Standard Deviation: " + getStandardDeviation());

        double[] confidenceInterval = getConfidenceInterval();
        System.out.println("95% Confidence Interval: [" 
                           + confidenceInterval[0] + ", " + confidenceInterval[1] + "]");
    }


    public void draw(Graphics g) {
        // A simple placeholder to ensure the method works.
        System.out.println("Drawing JobDispatcher state...");

        // Optional: Add logic to draw each server if needed.
    }
}
