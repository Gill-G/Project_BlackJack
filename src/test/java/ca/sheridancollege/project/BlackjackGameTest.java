/*
 * BlackjackGameTest.java
 * simple tests for BlackjackGame
 */
package ca.sheridancollege.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertSame;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BlackjackGameTest {

    private BlackjackGame game;

    @BeforeEach
    public void setUp() {
        game = new BlackjackGame(new ConsoleUI());
    }

    @Test
    public void testRegisterPlayer() {
        assertTrue(game.registerPlayer("Alex"));
        assertEquals(1, game.getPlayers().size());
        assertEquals(1000, game.getBlackjackPlayers().get(0).getCoins());
    }

    @Test
    public void testNamesMustBeUniqueAndNotBlank() {
        game.registerPlayer("Alex");
        assertFalse(game.registerPlayer("alex"));
        assertFalse(game.registerPlayer("   "));
    }

    @Test
    public void testNoMoreThanFourPlayers() {
        game.registerPlayer("Alex");
        game.registerPlayer("Simon");
        game.registerPlayer("Baldeep");
        game.registerPlayer("Gurnoor");
        assertFalse(game.registerPlayer("Casey"));
    }
    
    @Test
    public void testWinnerHasTheMostCoins() {
        game.registerPlayer("Alex");
        game.registerPlayer("Simon");
        game.getBlackjackPlayers().get(1).addCoins(500);
        assertEquals("Simon", game.getWinners().get(0).getName());
    }

    @Test
    public void testSplitCreatesTwoHands() {
        game.registerPlayer("Alex");

        BlackjackPlayer player = game.getBlackjackPlayers().get(0);
        player.startNewRound();

        Hand hand = player.getHands().get(0);

        // Place a bet
        player.placeBet(50);
        hand.setBet(50);

        // Add two cards of the same rank to the hand
        BlackjackCard firstCard = new BlackjackCard(Suit.HEARTS, Rank.EIGHT);
        BlackjackCard secondCard = new BlackjackCard(Suit.SPADES, Rank.EIGHT);

        hand.addCard(firstCard);
        hand.addCard(secondCard);

        // Ensure the hand can be split
        game.split(player, hand);

        // After splitting, the player should have two hands
        assertEquals(2, player.getHands().size());

        Hand newHand = player.getHands().get(1);

        //  Both hands should have one card each
        assertEquals(2, hand.getCards().size());
        assertEquals(2, newHand.getCards().size());

        // Both hands should have the same bet amount
        assertEquals(50, hand.getBet());
        assertEquals(50, newHand.getBet());

        // The second card from the original hand should now be in the new hand
        assertSame(secondCard, newHand.getCards().get(0));

        // The player's coins should be reduced by the amount of the bet for the new hand
        assertEquals(900, player.getCoins());
}
}
