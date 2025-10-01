/*
File Name:   Deck.java
Author:      Simon Lartey
Date:        09/23/2024
Description:  this is the  class for representing the deck in a game of Blackjack.
How to Run:   java Deck
*/ 




import java.util.ArrayList;
import java.util.Random;

public class Deck {
   
    /**
     * Creates the underlying deck as an ArrayList of Card objects. 
     * Calls build() as a subroutine to build the deck itself.
     */
    private  ArrayList<Card> deck;

    public Deck() {
        build();
    }

    /**
     * Builds the underlying deck as a standard 52 card deck. 
     * Replaces any current deck stored. 
     */
    public void build() {
        //creates an deck
        deck = new ArrayList<>();


        for(int i = 0; i<4; i++){
            for(int j = 2; j<=9; j++){
                Card cardFrom2To9 = new Card(j);
                deck.add(cardFrom2To9);
            }


            // add one card from 11
            Card card11 = new Card(11);
            deck.add(card11);


            //add four cards with value 10
            for(int k = 0; k<4; k++){
                Card card10 = new Card(10);
                deck.add(card10);
            }

        }
    }

    /**
     * Returns the number of cards left in the deck. 
     * @return the number of cards left in the deck
     */
    public int size() {
        return deck.size();
    }

    /**
     * Returns and removes the first card of the deck.
     * @return the first card of the deck
     */
    public Card deal() {
        Card topCard = deck.getFirst();
        deck.removeFirst();
        return topCard;
    }

    /**
     * Shuffles the cards currently in the deck. 
     */
    public void shuffle() {
        ArrayList<Card> shuffleDeck = new ArrayList<>();
        Random random = new Random();

        for(int i =0; i<52; i++){
            int randomIndex = random.nextInt(deck.size());
            Card randomCard = deck.get(randomIndex);
            shuffleDeck.add(randomCard);
            deck.remove(randomIndex);
        }
        deck = shuffleDeck;
    }

    /**
     * Returns a string representation of the deck.
     * @return a string representation of the deck
     */
    public String toString() {
        return "" + deck;
    }



    // define additional getter for testinf purposes.
    /*
    * Returns an arraylist of integers representing the value of the cards in the deck

    */

    public ArrayList<Integer> getCardValues(){
        ArrayList<Integer> deckValues = new ArrayList<>();

        for (Card card : deck)
            deckValues.add(card.getValue());
        return  deckValues;
    }
}





   