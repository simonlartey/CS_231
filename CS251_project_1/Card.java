/*
File Name:   Card.java
Author:      Simon Lartey
Date:        09/23/2024
Description: Helper class that supports functionality for the Blackjack.java program
How to Run:  N/A
*/



public class Card {

    /**
     * The value of the card.
     */
    private int value;

    /**
     * Constructs a card with the specified value.
     * @param val
     */
    public Card(int val) {
        if(val>=2 && val<=11){
            value = val;
        }
        else{
            System.out.println("Card value is invalid");
        }
    }

    /**
     * Returns the value of the card.
     * @return the value of the card
     */
    public int getValue() {
        return this.value;
    }
    
    /**
     * Returns a string representation of this card.
     * @return a string representation of this card
     */
    public String toString() {
        return "" + value;
    }
}


