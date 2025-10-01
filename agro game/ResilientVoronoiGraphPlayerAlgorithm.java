import java.util.*;

public class ResilientVoronoiGraphPlayerAlgorithm extends VoronoiGraphPlayerAlgorithm {

    public ResilientVoronoiGraphPlayerAlgorithm(VoronoiGraph g) {
        super(g);
    }

    @Override
    public Vertex chooseVertex(int playerIndex, int numRemainingTurns) {
        int depth = Math.min(3, numRemainingTurns); // Limit search depth for performance
        return findBestMove(playerIndex, numRemainingTurns, depth);
    }

    /**
     * Finds the best move using a minimax algorithm with alpha-beta pruning.
     */
    private Vertex findBestMove(int playerIndex, int numRemainingTurns, int depth) {
        Vertex bestMove = null;
        int maxScore = Integer.MIN_VALUE;

        for (Vertex v : graph.getVertices()) {
            if (!graph.hasToken(v)) {
                int score = minimax(v, playerIndex, numRemainingTurns, depth, Integer.MIN_VALUE, Integer.MAX_VALUE, true);
                if (score > maxScore) {
                    maxScore = score;
                    bestMove = v;
                }
            }
        }

        return bestMove;
    }

    /**
     * Minimax algorithm with alpha-beta pruning.
     */
    private int minimax(Vertex currentMove, int playerIndex, int remainingTurns, int depth, int alpha, int beta, boolean isMaximizingPlayer) {
        if (depth == 0 || remainingTurns == 0) {
            return evaluateBoard(playerIndex);
        }

        int opponentIndex = 1 - playerIndex;
        int bestScore = isMaximizingPlayer ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (Vertex nextMove : graph.getVertices()) {
            if (!graph.hasToken(nextMove) && nextMove != currentMove) {
                graph.placeToken(nextMove, isMaximizingPlayer ? playerIndex : opponentIndex);
                int score = minimax(nextMove, playerIndex, remainingTurns - 1, depth - 1, alpha, beta, !isMaximizingPlayer);
                graph.removeToken(nextMove); // Undo move

                if (isMaximizingPlayer) {
                    bestScore = Math.max(bestScore, score);
                    alpha = Math.max(alpha, score);
                } else {
                    bestScore = Math.min(bestScore, score);
                    beta = Math.min(beta, score);
                }

                if (beta <= alpha) {
                    break; // Alpha-beta pruning
                }
            }
        }

        return bestScore;
    }

    /**
     * Evaluates the board state for the current player.
     */
    private int evaluateBoard(int playerIndex) {
        int score = 0;

        for (Vertex v : graph.getVertices()) {
            int controlledBy = graph.getControlledBy(v);
            int value = graph.getValue(v);

            if (controlledBy == playerIndex) {
                score += value; // Add score for controlled vertices
                for (Vertex neighbor : v.adjacentVertices()) {
                    score += graph.getValue(neighbor) / 2; // Add influence from adjacent vertices
                }
            } else if (controlledBy == 1 - playerIndex) {
                score -= value / 2; // Penalize opponent's controlled vertices
            }
        }

        return score;
    }
}
