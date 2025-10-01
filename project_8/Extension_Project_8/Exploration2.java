/*
 * Author: Simon Lartey
 * Date: 12/10/2024
 * Project: Project 7
 * Description: Implements the Exploration2 strategy for the Voronoi Game. 
 *              This algorithm prioritizes high-value vertices with strong 
 *              connectivity, encouraging aggressive expansion into unexplored 
 *              areas while maintaining control over connected regions.
 * 
 * How to run: Assign this algorithm to a player in the VoronoiGame class. 
 */

import java.util.ArrayList;
import java.util.List;

/**
 * An aggressive strategy that prioritizes high-value vertices with strong connectivity
 * to allow long-term control and expansion.
 */
public class Exploration2 extends VoronoiGraphPlayerAlgorithm {

     /**
     * Constructs the Exploration2 algorithm with the given graph.
     * 
     * @param g The VoronoiGraph to analyze.
     */
    public Exploration2(VoronoiGraph g) {
        super(g);
    }


     /**
     * Selects the next vertex to claim based on the Exploration2 strategy.
     * 
     * @param playerIndex       The index of the player using this algorithm.
     * @param numRemainingTurns The number of turns remaining for the player.
     * @return The Vertex selected by the algorithm.
     */
    @Override
    public Vertex chooseVertex(int playerIndex, int numRemainingTurns) {
        // Collect all unclaimed vertices
        List<Vertex> unclaimed = new ArrayList<>();
        for (Vertex v : graph.getVertices()) {
            if (!graph.hasToken(v)) {
                unclaimed.add(v);
            }
        }

        if (unclaimed.isEmpty()) {
            throw new IllegalStateException("No unclaimed vertices available.");
        }

        Vertex bestVertex = null;
        double bestScore = Double.NEGATIVE_INFINITY;

        for (Vertex v : unclaimed) {
            double score = graph.getValue(v); // Base score: vertex value

            // Add a bonus for the number of unclaimed neighbors
            int unclaimedNeighbors = 0;
            for (Vertex neighbor : v.adjacentVertices()) {
                if (!graph.hasToken(neighbor)) {
                    unclaimedNeighbors++;
                }
            }
            score += unclaimedNeighbors * 15.0; // Stronger weight for connectivity

            // Add a bonus for distance to existing tokens to encourage new clusters
            Vertex closestToken = graph.getClosestToken(v);
            if (closestToken == null || graph.getCurrentOwner(closestToken) != playerIndex) {
                score += graph.getValue(v) * 0.5; // Slight boost for unexplored areas
            }

            // Update the best vertex if the current score is higher
            if (score > bestScore) {
                bestScore = score;
                bestVertex = v;
            }
        }

        return bestVertex;
    }
}
