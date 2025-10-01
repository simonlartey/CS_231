/*
 * Author: Simon Lartey
 * Date: 12/19/2024
 * Project: Voronoi Game Strategy
 * Description: This class implements a strategic algorithm for selecting vertices 
 *              in the Voronoi game. The algorithm considers several factors, such as 
 *              vertex value, proximity to the player's existing tokens, and the ability 
 *              to block the opponent, to make optimal vertex selections.
 * 
 *              The strategy is as follows:
 *              - Prioritize vertices with higher inherent value.
 *              - Favor vertices that are closer to the player's existing tokens.
 *              - Penalize vertices that are closer to the opponent's tokens.
 *              - Select the vertex with the highest calculated score as the next move.
 * 
 * How to run:  Assign this algorithm to a player in the VoronoiGame class. 
 */



import java.util.ArrayList;
import java.util.List;


public class VoronoiStrategicPlayerAlgorithm extends VoronoiGraphPlayerAlgorithm {

     /**
     * Constructs a new strategic player algorithm for the given Voronoi graph.
     *
     * @param g The Voronoi graph to be used by this algorithm.
     */

    public VoronoiStrategicPlayerAlgorithm(VoronoiGraph g) {
        super(g);
    }


     /**
     * Chooses the best vertex for the player to claim in the current turn.
     * The decision is based on a scoring algorithm that considers:
     * - Inherent value of the vertex.
     * - Proximity to the player's existing tokens (adds a positive weight).
     * - Proximity to the opponent's tokens (subtracts a penalty).
     *
     * @param playerIndex      The index of the current player.
     * @param numRemainingTurns The number of remaining turns in the game.
     * @return The vertex that the player should claim.
     * @throws IllegalStateException if no unclaimed vertices are available.
     */
    @Override
    public Vertex chooseVertex(int playerIndex, int numRemainingTurns) {
        List<Vertex> unclaimed = new ArrayList<>();

        // Collect all unclaimed vertices
        for (Vertex v : graph.getVertices()) {
            if (!graph.hasToken(v)) {
                unclaimed.add(v);
            }
        }

        // If no unclaimed vertices are available, the game state is invalid
        if (unclaimed.isEmpty()) {
            throw new IllegalStateException("No unclaimed vertices available.");
        }

        Vertex bestVertex = null;      // Best vertex to claim
        double bestScore = Double.NEGATIVE_INFINITY;     // Highest score encountered


        // Evaluate all unclaimed vertices
        for (Vertex v : unclaimed) {
            // Calculate a score based on value and proximity to existing tokens
            double score = graph.getValue(v);  // Base score is the vertex's inherent value

            // Add a weight if it's close to the player's existing tokens
            Vertex closestToken = graph.getClosestToken(v);
            if (closestToken != null && graph.getCurrentOwner(closestToken) == playerIndex) {
                score += 10.0 / (graph.getDistance(v, closestToken) + 1); // Add weight for proximity
            }

            // Subtract a weight if it's close to the opponent's tokens
            if (closestToken != null && graph.getCurrentOwner(closestToken) != playerIndex) {
                score -= 5.0 / (graph.getDistance(v, closestToken) + 1); // Reduce weight for opponent proximity
            }

            // Update the best vertex if this one has a higher score
            if (score > bestScore) {
                bestScore = score;
                bestVertex = v;
            }
        }

        return bestVertex;   // Return the vertex with the highest score
    } 
}
