/*
 * BlackjackCardTest.java
 * simple tests for BlackjackCard
 * @author Simon Jaramillo, December 2026
 */
package ca.sheridancollege.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class BlackjackCardTest {

    @Test
    public void testNumberCardIsWorthItsNumber() {
        BlackjackCard card = new BlackjackCard(Suit.HEARTS, Rank.SEVEN);
        assertEquals(7, card.getValue());
    }

    @Test
    public void testAce() {
        BlackjackCard card = new BlackjackCard(Suit.SPADES, Rank.ACE);
        assertTrue(card.isAce());
        assertEquals(1, card.getValue());
    }

    @Test
    public void testToString() {
        BlackjackCard card = new BlackjackCard(Suit.DIAMONDS, Rank.QUEEN);
        assertEquals("QUEEN of DIAMONDS", card.toString());
    }
}
