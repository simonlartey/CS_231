/*
 * Author: Simon Lartey
 * Date: 12/10/2024
 * Project: Project 7
 * Description: This class implements a utility for calculating and displaying 
 *              game statistics in the Voronoi Game. It computes metrics such as
 *              total vertices controlled by each player, average vertex value,
 *              maximum vertex value controlled, total distance of claimed vertices 
 *              from starting positions, and percentage of the graph controlled.
 *              These statistics provide deeper insights into player performance 
 *              and gameplay strategies.
 * 
 * How to run: N/A
 */



import java.util.HashMap;
import java.util.Map;

/**
 * A utility class for calculating and displaying game statistics
 * at the end of a Voronoi game.
 */
public class GameStats {

    private VoronoiGraph graph;

    /**
     * Constructs the GameStats utility with the given VoronoiGraph.
     * 
     * @param graph The VoronoiGraph to analyze for statistics.
     */
    public GameStats(VoronoiGraph graph) {
        this.graph = graph;
    }

    /**
     * Calculates the total number of vertices controlled by each player.
     * 
     * @return A map of player indices to the count of vertices they control.
     */
    public Map<Integer, Integer> calculateControlledVertices() {
        Map<Integer, Integer> controlledVertices = new HashMap<>();
        for (Vertex v : graph.getVertices()) {
            Integer owner = graph.getCurrentOwner(v);
            if (owner != null) {
                controlledVertices.put(owner, controlledVertices.getOrDefault(owner, 0) + 1);
            }
        }
        return controlledVertices;
    }

    /**
     * Calculates the average vertex value for each player's controlled vertices.
     * 
     * @return A map of player indices to their average vertex values.
     */
    public Map<Integer, Double> calculateAverageVertexValue() {
        Map<Integer, Integer> totalValues = new HashMap<>();
        Map<Integer, Integer> vertexCounts = calculateControlledVertices();

        for (Vertex v : graph.getVertices()) {
            Integer owner = graph.getCurrentOwner(v);
            if (owner != null) {
                totalValues.put(owner, totalValues.getOrDefault(owner, 0) + graph.getValue(v));
            }
        }

        Map<Integer, Double> averageValues = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry : totalValues.entrySet()) {
            int player = entry.getKey();
            double average = (double) entry.getValue() / vertexCounts.getOrDefault(player, 1);
            averageValues.put(player, average);
        }
        return averageValues;
    }

    /**
     * Calculates the maximum value of a single vertex controlled by each player.
     * 
     * @return A map of player indices to their maximum vertex value.
     */
    public Map<Integer, Integer> calculateMaxVertexValue() {
        Map<Integer, Integer> maxValues = new HashMap<>();
        for (Vertex v : graph.getVertices()) {
            Integer owner = graph.getCurrentOwner(v);
            if (owner != null) {
                maxValues.put(owner, Math.max(maxValues.getOrDefault(owner, 0), graph.getValue(v)));
            }
        }
        return maxValues;
    }

    /**
     * Calculates the total distance of claimed vertices from each player's starting positions.
     * 
     * @param startingVertices A map of player indices to their starting vertices.
     * @return A map of player indices to the total distance of their claimed vertices.
     */
    public Map<Integer, Double> calculateTotalDistanceFromStart(Map<Integer, Vertex> startingVertices) {
        Map<Integer, Double> totalDistances = new HashMap<>();

        for (Vertex v : graph.getVertices()) {
            Integer owner = graph.getCurrentOwner(v);
            if (owner != null && startingVertices.containsKey(owner)) {
                Vertex start = startingVertices.get(owner);
                totalDistances.put(owner, totalDistances.getOrDefault(owner, 0.0) + graph.getDistance(start, v));
            }
        }
        return totalDistances;
    }

    /**
     * Calculates the percentage of the graph controlled by each player.
     * 
     * @return A map of player indices to the percentage of vertices they control.
     */
    public Map<Integer, Double> calculateGraphControlPercentage() {
        int totalVertices = graph.size();
        Map<Integer, Integer> controlledVertices = calculateControlledVertices();

        Map<Integer, Double> percentages = new HashMap<>();
        for (Integer player : controlledVertices.keySet()) {
            percentages.put(player, (controlledVertices.get(player) * 100.0) / totalVertices);
        }
        return percentages;
    }

    /**
     * Displays the game statistics in a readable format.
     * 
     * @param startingVertices A map of player indices to their starting vertices.
     */
    public void displayGameStats(Map<Integer, Vertex> startingVertices) {
        System.out.println("Game Statistics:");
        Map<Integer, Integer> controlledVertices = calculateControlledVertices();
        Map<Integer, Double> averageValues = calculateAverageVertexValue();
        Map<Integer, Double> totalDistances = calculateTotalDistanceFromStart(startingVertices);
        Map<Integer, Integer> maxValues = calculateMaxVertexValue();
        Map<Integer, Double> percentages = calculateGraphControlPercentage();

        for (Integer player : controlledVertices.keySet()) {
            System.out.println("Player " + (player + 1) + ":");
            System.out.println("  - Total Vertices Controlled: " + controlledVertices.get(player));
            System.out.println("  - Average Vertex Value: " + String.format("%.2f", averageValues.get(player)));
            System.out.println("  - Total Distance of Claimed Vertices: " + String.format("%.2f", totalDistances.get(player)));
            System.out.println("  - Maximum Vertex Value Controlled: " + maxValues.get(player));
            System.out.println("  - Percentage of Graph Controlled: " + String.format("%.2f", percentages.get(player)) + "%");
        }
    }
}
