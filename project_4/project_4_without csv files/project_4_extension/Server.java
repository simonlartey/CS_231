import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

public class Server {
    /**
     * Queue of jobs to be processed by the server.
     */
    private LinkedList<Job> queue;

    /**
     * The current system time on the server.
     */
    private double time;

    /**
     * Total waiting time accumulated across all completed jobs.
     */
    private double totalWaitingTime;

    /**
     * Total processing time required for all jobs currently in the queue.
     */
    private double remainingTime;

    /**
     * Number of jobs processed by the server so far.
     */
    private int numJobs;

    /**
     * List to store wait times for all completed jobs.
     */
    private List<Double> allWaitTimes;

    /**
     * Creates a new Server object.
     */
    public Server() {
        queue = new LinkedList<>();
        time = 0.0;
        totalWaitingTime = 0.0;
        remainingTime = 0.0;
        numJobs = 0;
        allWaitTimes = new ArrayList<>();
    }

    /**
     * Adds the specified job to the queue.
     * 
     * @param job The job to be added.
     */
    public void addJob(Job job) {
        queue.offer(job);
        remainingTime += job.getProcessingTimeNeeded();
    }

    /**
     * Processes jobs in the queue until the specified system time is reached.
     * 
     * @param time The time to which the jobs should be processed.
     */
    public void processTo(double time) {
        double timeLeft = time - this.time;

        while (timeLeft > 0 && !queue.isEmpty()) {
            Job currentJob = queue.peek();
            double timeToProcess = Math.min(timeLeft, currentJob.getProcessingTimeRemaining());

            currentJob.process(timeToProcess, this.time);
            timeLeft -= timeToProcess;
            remainingTime -= timeToProcess;

            if (currentJob.isFinished()) {
                numJobs++;
                double jobWaitTime = currentJob.timeInQueue();
                totalWaitingTime += jobWaitTime;
                allWaitTimes.add(jobWaitTime);  // Store wait time for statistical analysis
                queue.poll();  // Remove the completed job from the queue
            }
        }

        this.time = time;  // Update the system time to the specified time
    }

    /**
     * Returns the total remaining processing time in the queue.
     * 
     * @return The total remaining processing time.
     */
    public double getRemainingTime() {
        return remainingTime;
    }

    /**
     * Returns the total waiting time of all completed jobs.
     * 
     * @return The total waiting time.
     */
    public double getTotalWaitingTime() {
        return totalWaitingTime;
    }

    /**
     * Returns the number of jobs processed by the server.
     * 
     * @return The number of jobs processed.
     */
    public int getNumJobs() {
        return numJobs;
    }

    /**
     * Returns the list of all wait times for statistical analysis.
     * 
     * @return A list of wait times for all completed jobs.
     */
    public List<Double> getAllWaitTimes() {
        return allWaitTimes;
    }

    /**
     * Returns the number of jobs currently in the queue.
     * 
     * @return The size of the job queue.
     */
    public int size() {
        return queue.size();
    }

    /**
     * Clears the server's queue and resets all tracked statistics.
     */
    public void clear() {
        queue.clear();
        time = 0.0;
        totalWaitingTime = 0.0;
        remainingTime = 0.0;
        numJobs = 0;
        allWaitTimes.clear();
    }

    /**
     * Draws the visualization of the server on the provided Graphics object.
     * 
     * @param g The Graphics object used for drawing.
     * @param c The color used to represent the server.
     * @param loc The location on the canvas where the server should be drawn.
     * @param numberOfServers The total number of servers being visualized.
     */
    public void draw(Graphics g, Color c, double loc, int numberOfServers) {
        double sep = (ServerFarmViz.HEIGHT - 20) / (numberOfServers + 2.0);

        // Draw text showing remaining work and number of jobs in the queue
        g.setColor(Color.BLACK);
        g.setFont(new Font(g.getFont().getName(), g.getFont().getStyle(),
                (int) (72.0 * (sep * 0.5) / Toolkit.getDefaultToolkit().getScreenResolution())));
        g.drawString("Work: " + (remainingTime < 1000 ? remainingTime : ">1000"), 
                     2, (int) (loc + 0.2 * sep));
        g.drawString("Jobs: " + (queue.size() < 1000 ? queue.size() : ">1000"), 
                     5, (int) (loc + 0.55 * sep));

        // Draw the work bar and status indicator
        g.setColor(c);
        g.fillRect((int) (3 * sep), (int) loc, (int) (0.8 * remainingTime), (int) sep);
        g.drawOval(2 * (int) sep, (int) loc, (int) sep, (int) sep);

        if (remainingTime == 0) {
            g.setColor(Color.GREEN.darker());
        } else {
            g.setColor(Color.RED.darker());
        }
        g.fillOval(2 * (int) sep, (int) loc, (int) sep, (int) sep);
    }

    /**
     * Returns a string representation of the server's state.
     * 
     * @return A string describing the current state of the server.
     */
    @Override
    public String toString() {
        return "Server[Time=" + time + ", JobsProcessed=" + numJobs + 
               ", TotalWaitingTime=" + totalWaitingTime + 
               ", RemainingTime=" + remainingTime + "]";
    }
}
