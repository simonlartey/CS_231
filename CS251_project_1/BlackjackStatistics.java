
/*
File Name:   BlackjackStatistics.java
Author:      Simon Lartey
Date:        09/23/2024
Description:  A class that simulates multiple games of Blackjack to gather and analyze statistical data on player and dealer performance,
                 including win counts, bust probabilities, and card distribution.
How to Run:   java BlackjackStatistics
*/


import java.util.*;

public class BlackjackStatistics {

    private static Random rand = new Random();

    // Method to simulate multiple games and collect statistics
    public static void simulateGames(int numGames) {
        int playerWins = 0;
        int dealerWins = 0;
        int pushes = 0;
        int playerBusts = 0;
        int dealerBusts = 0;
        int totalPlayerScore = 0;
        int totalDealerScore = 0;
        int playerStreak = 0, dealerStreak = 0, currentStreak = 0;
        String streakWinner = "";
        Map<Integer, Integer> cardDistribution = new HashMap<>();

        int hitCount = 0;
        int standCount = 0;
        int playerBustAfterHit = 0;
        int monteCarloPlayerBust = 0;
        int monteCarloDealerBust = 0;

        Blackjack game = new Blackjack();

        for (int i = 0; i < numGames; i++) {
            game.reset();  // Reset for a new game
            game.deal();   // Deal initial hands

            // Monte Carlo simulation for bust probability
            int playerInitialValue = game.getPlayerHand().getTotalValue();
            int dealerInitialValue = game.getDealerHand().getTotalValue();
            monteCarloPlayerBust += monteCarloSimulation(playerInitialValue, 10000);
            monteCarloDealerBust += monteCarloSimulation(dealerInitialValue, 10000);

            // Simulate the player's turn and dealer's turn
            boolean playerDidNotBust = game.playerTurn();
            boolean dealerDidNotBust = game.dealerTurn();

            int playerTotal = game.getPlayerHand().getTotalValue();
            int dealerTotal = game.getDealerHand().getTotalValue();

            // Track scores
            totalPlayerScore += playerTotal;
            totalDealerScore += dealerTotal;

            // Track player hit/stand behavior
            hitCount += game.getPlayerHitCount();
            standCount += game.getPlayerStandCount();

            // Track card distribution
            trackCardDistribution(game.getPlayerHand(), cardDistribution);
            trackCardDistribution(game.getDealerHand(), cardDistribution);

            // Determine game result
            if (playerDidNotBust && dealerDidNotBust) {
                if (playerTotal > dealerTotal) {
                    playerWins++;
                    updateStreak(true, streakWinner, currentStreak, playerStreak, dealerStreak);
                } else if (playerTotal < dealerTotal) {
                    dealerWins++;
                    updateStreak(false, streakWinner, currentStreak, playerStreak, dealerStreak);
                } else {
                    pushes++;
                    resetStreak(currentStreak, playerStreak, dealerStreak);
                }
            } else if (!playerDidNotBust) {
                playerBusts++;
                dealerWins++;
                playerBustAfterHit++;
                updateStreak(false, streakWinner, currentStreak, playerStreak, dealerStreak);
            } else if (!dealerDidNotBust) {
                dealerBusts++;
                playerWins++;
                updateStreak(true, streakWinner, currentStreak, playerStreak, dealerStreak);
            }
        }

        // Print statistics
        System.out.println("Statistics after " + numGames + " games:");
        System.out.println("Player Wins: " + playerWins);
        System.out.println("Dealer Wins: " + dealerWins);
        System.out.println("Pushes: " + pushes);
        System.out.println("Player Busts: " + playerBusts);
        System.out.println("Dealer Busts: " + dealerBusts);
        System.out.println("Average Player Score: " + (totalPlayerScore / (double) numGames));
        System.out.println("Average Dealer Score: " + (totalDealerScore / (double) numGames));

        // Streak information
        System.out.println("Longest Player Win Streak: " + playerStreak);
        System.out.println("Longest Dealer Win Streak: " + dealerStreak);

        // Hit/Stand behavior
        System.out.println("Player Hit Count: " + hitCount);
        System.out.println("Player Stand Count: " + standCount);
        System.out.println("Player Bust After Hit: " + playerBustAfterHit);

        // Monte Carlo Simulation results
        System.out.println("Player Bust Probability (Monte Carlo): " + monteCarloPlayerBust / (double) numGames);
        System.out.println("Dealer Bust Probability (Monte Carlo): " + monteCarloDealerBust / (double) numGames);

        // Card distribution tracking
        System.out.println("Card Distribution: ");
        for (Map.Entry<Integer, Integer> entry : cardDistribution.entrySet()) {
            System.out.println("Card " + entry.getKey() + ": " + entry.getValue());
        }
    }

    // Monte Carlo simulation for bust probability
    private static int monteCarloSimulation(int startingValue, int numSimulations) {
        int busts = 0;
        for (int i = 0; i < numSimulations; i++) {
            int total = startingValue;
            while (total < 21) {
                total += rand.nextInt(11) + 1; // Simulate a card draw
                if (total > 21) {
                    busts++;
                    break;
                }
            }
        }
        return busts;
    }

    // Track card distribution
    private static void trackCardDistribution(Hand hand, Map<Integer, Integer> cardDistribution) {
        for (int i = 0; i < hand.size(); i++) {
            int cardValue = hand.getCard(i).getValue();
            cardDistribution.put(cardValue, cardDistribution.getOrDefault(cardValue, 0) + 1);
        }
    }

    // Update win streaks
    private static void updateStreak(boolean isPlayerWin, String streakWinner, int currentStreak, int playerStreak, int dealerStreak) {
        if (isPlayerWin) {
            if (streakWinner.equals("Player")) {
                currentStreak++;
            } else {
                streakWinner = "Player";
                currentStreak = 1;
            }
            playerStreak = Math.max(playerStreak, currentStreak);
        } else {
            if (streakWinner.equals("Dealer")) {
                currentStreak++;
            } else {
                streakWinner = "Dealer";
                currentStreak = 1;
            }
            dealerStreak = Math.max(dealerStreak, currentStreak);
        }
    }

    // Reset streak when it's a push
    private static void resetStreak(int currentStreak, int playerStreak, int dealerStreak) {
        currentStreak = 0;
    }

    public static void main(String[] args) {
        simulateGames(1000);  // Simulate 1000 games
    }
}
