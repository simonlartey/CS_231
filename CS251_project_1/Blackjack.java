
/*
File Name:   Blackjack.java
Author:      Simon Lartey
Date:        09/23/2024
Description:  A class designed to simulate a simplified version of the card game Blackjack.
How to Run:   java Blackjack
*/



public class Blackjack {
    /** Represents the deck of cards used in the game */
    private Deck deck;

    /** Holds the cards dealt to the player */
    private Hand playerHand;

       /** Holds the cards dealt to the dealer. */
    private Hand dealerHand;

    /** Specifies the minimum number of cards left in the deck that triggers a reshuffle. */
    private int reshuffleCutoff;




    // This is an additional code for the purpose of the extension
     /** Counts the number of times the player hits. */
     private int playerHitCount;

     /** Counts the number of times the player stands. */
     private int playerStandCount; 




    /**
    * Constructs a Blackjack game instance, initializing the deck and setting the reshuffle cutoff.
    * @param reshuffleCutoff The minimum number of cards left in the deck before it should be reshuffled. When the number
    *                        of cards in the deck falls below this threshold, the deck will be reset and reshuffled.
    */
    public Blackjack(int reshuffleCutoff) {
        this.reshuffleCutoff = reshuffleCutoff;
        deck = new Deck();
        deck.shuffle();
        reset();
    }

    /**
     * Initializes a new Blackjack game with a default reshuffle threshold of 26 cards.
     */
    public Blackjack() {
        this(26);
    }

    /**
     * Resets the game state by clearing both player and dealer hands.
     * If the number of cards in the deck is less than the cutoff, a new deck is created.
     */
    public void reset() {
        playerHand = new Hand();
        dealerHand = new Hand();

        if (deck.size() < reshuffleCutoff) {
            deck = new Deck();
            deck.shuffle();
        }
    }

    /**
     * Deals one card to the player and one card to the dealer from the deck.
     * This method should be called prior to the player's turn.
     */
    public void deal() {
        playerHand.add(deck.deal());
        dealerHand.add(deck.deal());
    }

    /**
     * Simulates the player's turn, allowing them to draw cards until their total value reaches at least 16.
     * @return `true` if the player's hand total is 21 or less; `false` if they exceed 21 (bust).
     */
    public boolean playerTurn() {
        while (playerHand.getTotalValue() < 16) {
            playerHand.add(deck.deal());
        }
        return (playerHand.getTotalValue() <= 21);
    }

    /**
     * Simulates the dealer's turn, drawing cards until the total value reaches at least 17.
     * @return `true` if the dealer's hand total is 21 or less; `false` if they exceed 21 (bust).
     */
    public boolean dealerTurn() {
        while (dealerHand.getTotalValue() < 17) {
            dealerHand.add(deck.deal());
        }
        return (dealerHand.getTotalValue() <= 21);
    }





    /**
     * Updates the reshuffle cutoff value.
     * @param cutoff The new cutoff value for reshuffling, must be 52 or less.
     */
    public void setReshuffleCutoff(int cutoff) {
        if (cutoff <= 52)
            reshuffleCutoff = cutoff;
        else
            System.out.println("Invalid Reshuffle Cutoff point!");
    }

    /**
     * Retrieves the current reshuffle cutoff value.
     * @return The current reshuffle cutoff as an integer.
     */
    public int getReshuffleCutoff() {
        return reshuffleCutoff;
    }

    
    // Accessor methods for testing and observing game state
    /**
     * Provides the current deck of cards.
     * @return The Deck object representing the active deck.
     */
    public Deck getDeck(){
        return deck;
    }

    
    /**
     * Provides the current hand of the player.
     * @return The Hand object representing the player's cards.
     */
    public Hand getPlayerHand(){
        return playerHand;
    }

    
    
    
    
     /**
     * Provides the current hand of the dealer.
     * @return The Hand object representing the dealer's cards.
     */
    public Hand getDealerHand(){
        return dealerHand;
    }





    // this part of the code is for the purpose of the extension

    /**
     * Gets the count of how many times the player has hit during the game.
     * @return The total number of hits.
     */
    public int getPlayerHitCount() {
        return playerHitCount;
    }

    /**
     * Returns the number of times the player stood during the game.
     * @return An integer representing the number of times the player stood.
     */
    public int getPlayerStandCount() {
        return playerStandCount;
    }







   /**
     * Generates a string representation of the game's current state.
     * @return A String summarizing player hands, dealer hands, deck status, and reshuffle threshold.
     */
    public String toString() {
        return "Player Hand --> " + playerHand + "\nDealer Hand --> " + dealerHand + "\nDeck --> " + deck + "\nReshuffle Cutoff --> " + reshuffleCutoff;
    }

       /**
     * Simulates a complete round of Blackjack and returns the outcome.
     * @param verbose If true, prints detailed information about the game; otherwise, prints nothing.
     * @return An integer representing the game's outcome: 1 for player win, -1 for dealer win, 0 for a tie.
     */

    public int game(boolean verbose){
        int gameResult;  // Holds the result of the round

        
        reset();     // Prepare the game for a new round

        
        deal();       // Deal initial cards to player and dealer

        // Print initial hands if verbose mode is enabled
        if (verbose){
            System.out.println("--INITIAL HANDS--");
            System.out.println("Player Hand --> " + playerHand + "\nDealer Hand --> " + dealerHand);
        }

        // Execute player and dealer turns
        boolean playerDidNotBust = playerTurn();
        boolean dealerDidNotBust = dealerTurn();


       // Determine the outcome of the game based on the results
        if (playerDidNotBust){
            if (dealerDidNotBust){ // Both players stayed within limits
                int playerTotal = playerHand.getTotalValue();
                int dealerTotal = dealerHand.getTotalValue();
                if (playerTotal > dealerTotal)
                    gameResult = 1;  // player scored higher
                else if (playerTotal < dealerTotal)
                    gameResult = -1;  // dealer scored higher
                else
                    gameResult = 0;  // Tie
            }
            else
                gameResult = 1;  // player didn't bust but dealer busted
        }
        else
            gameResult = -1;  // player busted before dealer's turn

        // Print final results if verbose mode is enabled
        if (verbose){
            System.out.println("--FINAL HANDS--");
            System.out.println("Player Hand --> " + playerHand + "\nDealer Hand --> " + dealerHand);
            System.out.println("--GAME RESULTS--");
            switch (gameResult){
                case 1:
                    System.out.println("Player has won!");
                    break;
                case -1:
                    System.out.println("Dealer has won!");
                    break;
                case 0:
                    System.out.println("Player and Dealer have tied!");
                    break;
            }
        }

        return gameResult;
    }

     /**
     * Main method to run the Blackjack game.
     * @param args Command-line arguments for running the program.
     */
    public static void main(String[] args) {
        // test that the Blackjack class works as expected using game() method
        Blackjack blackjack = new Blackjack();
        blackjack.game(true);
    }
}

