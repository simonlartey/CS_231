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

    @Override
    public Vertex chooseVertex(int playerIndex, int numRemainingTurns) {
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
