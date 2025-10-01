
/*
 * Author: Simon Lartey
 * Date: 12/10/2024
 * Project: Project 7
 * Description: This class implements the CentralityPlayerAlgorithm, which selects
 *              vertices in the Voronoi game based on their centrality within the graph.
 *              The algorithm uses degree centrality and proximity to the graph's
 *              center to prioritize vertices, aiming to maximize strategic control 
 *              and expansion opportunities. This algorithm is an extension to the 
 *              original project, designed to test performance on different types of 
 *              graph structures.
 * 
 * How to run: Assign this algorithm to a player in the VoronoiGame class. 
 */


import java.util.ArrayList;
import java.util.List;


public class CentralityPlayerAlgorithm extends VoronoiGraphPlayerAlgorithm {

/**
 * A centrality-based strategy that selects vertices based on their degree
 * and proximity to the graph's central regions.
 */
    public CentralityPlayerAlgorithm(VoronoiGraph g) {
        super(g);
    }


    /**
     * Chooses the next vertex to place a token based on centrality metrics.
     * 
     * @param playerIndex       The index of the player making the choice.
     * @param numRemainingTurns The number of turns left for the player.
     * @return The vertex selected for the next token placement.
     */
    @Override
    public Vertex chooseVertex(int playerIndex, int numRemainingTurns) {
        // Collect all unclaimed vertices
        List<Vertex> unclaimed = new ArrayList<>();
        for (Vertex v : graph.getVertices()) {

            // If there are no unclaimed vertices, throw an exception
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
            // Base score based on degree centrality (number of neighbors)
            double score = v.adjacentVertices().spliterator().getExactSizeIfKnown();

            // Add a proximity bonus for being closer to the "center" of the graph
            double proximityBonus = 0;
            for (Vertex other : graph.getVertices()) {
                if (!graph.hasToken(other)) {
                    proximityBonus += 1.0 / (graph.getDistance(v, other) + 1); // Weighted bonus
                }
            }
            score += proximityBonus;

            // Update the best vertex if this one has a higher score
            if (score > bestScore) {
                bestScore = score;
                bestVertex = v;
            }
        }

        return bestVertex;
    }
}
