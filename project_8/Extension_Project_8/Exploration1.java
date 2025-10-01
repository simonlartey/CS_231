/*
 * Author: Simon Lartey
 * Date: 12/10/2024
 * Project: Project 7
 * Description: Implements the Exploration1 strategy for the Voronoi Game, which 
 *              selects vertices based on value, clustering potential, and proximity
 *              to the player's tokens. The goal is to maximize control and optimize 
 *              the player's influence on the graph.
 * 
 * How to run: Assign this algorithm to a player in the VoronoiGame class. 
 */


import java.util.ArrayList;
import java.util.List;

public class Exploration1 extends VoronoiGraphPlayerAlgorithm {

    public Exploration1(VoronoiGraph g) {
        super(g);
    }


    /**
     * Selects the next vertex to claim based on the Exploration1 strategy.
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

        // Evaluate each unclaimed vertex
        for (Vertex v : unclaimed) {
            double score = graph.getValue(v); // Base score: vertex value

            // Add clustering bonus for proximity to multiple player's tokens
            for (Vertex neighbor : v.adjacentVertices()) {
                if (graph.getCurrentOwner(neighbor) != null && graph.getCurrentOwner(neighbor) == playerIndex) {
                    score += 15.0 / (graph.getDistance(v, neighbor) + 1); // Clustering weight
                }
            }

            // Penalize isolated vertices far from player's existing tokens
            Vertex closestToken = graph.getClosestToken(v);
            if (closestToken != null && graph.getCurrentOwner(closestToken) == playerIndex) {
                score -= 10.0 / (graph.getDistance(v, closestToken) + 1); // Isolation penalty
            }

            if (score > bestScore) {
                bestScore = score;
                bestVertex = v;
            }
        }

        return bestVertex;
    }
}
