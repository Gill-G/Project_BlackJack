/*
 * @author Abdul-Samad Ajibodu, December 2026
 * DealerTest.java
 * simple tests for Dealer: the hit-until-17 rule and the dealer's turn.
 */
package ca.sheridancollege.project;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class DealerTest {

    @Test
    public void testDealerHitsUnder17() {
        Dealer dealer = new Dealer();
        dealer.getHand().addCard(new BlackjackCard(Suit.HEARTS, Rank.TEN));
        dealer.getHand().addCard(new BlackjackCard(Suit.CLUBS, Rank.SIX));
        assertTrue(dealer.shouldHit());
    }

    @Test
    public void testDealerStandsOnSoft17() {
        Dealer dealer = new Dealer();
        dealer.getHand().addCard(new BlackjackCard(Suit.HEARTS, Rank.ACE));
        dealer.getHand().addCard(new BlackjackCard(Suit.CLUBS, Rank.SIX));
        assertFalse(dealer.shouldHit());
    }
}
