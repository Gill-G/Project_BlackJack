/*
 * DeckTest.java
 * simple tests for Deck
 * @author Simon Jaramillo, December 2026
 */
package ca.sheridancollege.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

public class DeckTest {

    @Test
    public void testNewDeckHas52Cards() {
        Deck deck = new Deck();
        assertEquals(52, deck.size());
    }

    @Test
    public void testNoDuplicateCards() {
        Deck deck = new Deck();

        Set<String> uniqueCards = new HashSet<>();
        for (Card card : deck.getCards()) {
            uniqueCards.add(card.toString());
        }
        assertEquals(52, uniqueCards.size());
    }

    @Test
    public void testDealTakesOneCard() {
        Deck deck = new Deck();
        BlackjackCard card = deck.deal();
        assertNotNull(card);
        assertEquals(51, deck.size());
    }
}
