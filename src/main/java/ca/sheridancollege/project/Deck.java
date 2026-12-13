/*
 * Deck.java
 * the standard 52 card deck. it can fill itself back up with all 52 cards,
 * shuffle and deal cards off the top.
 * @author Simon Jaramillo, December 2026
 */
package ca.sheridancollege.project;

public class Deck extends GroupOfCards {

    public static final int DECK_SIZE = 52;

    public Deck() {
        super(DECK_SIZE);
        reset();
    }

    public void reset() {
        getCards().clear();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                getCards().add(new BlackjackCard(suit, rank));
            }
        }
    }

    public BlackjackCard deal() {

        if (getCards().isEmpty()) {
            reset();
            shuffle();
        }

        return (BlackjackCard) getCards().remove(0);
    }

    public int size() {
        return getCards().size();
    }
}
