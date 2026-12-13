/**
 * GroupOfCards.java
 * any group of cards, from the starter code. Deck and Hand both extend this so
 * they share the same card list and shuffle method instead of writing their own.
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 * @author Gurnoor Gill (modified), December 2026
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Collections;

public class GroupOfCards {

    private ArrayList<Card> cards;
    private int size;

    public GroupOfCards(int size) {
        this.size = size;

        cards = new ArrayList<>();
    }

    public ArrayList<Card> getCards() {
        return cards;
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

}
