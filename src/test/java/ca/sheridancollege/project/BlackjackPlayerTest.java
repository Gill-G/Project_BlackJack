/*
 * @author Abdul-Samad Ajibodu, December 2026
 * BlackjackPlayerTest.java
 * simple tests for BlackjackPlayer: betting, adding coins and starting a new round.
 */
package ca.sheridancollege.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class BlackjackPlayerTest {

    @Test
    public void testPlaceBetTakesCoins() {
        BlackjackPlayer player = new BlackjackPlayer("Alex", 1000);
        assertTrue(player.placeBet(100));
        assertEquals(900, player.getCoins());
    }

    @Test
    public void testCantBetMoreThanYouHave() {
        BlackjackPlayer player = new BlackjackPlayer("Alex", 50);
        assertFalse(player.placeBet(100));
        assertEquals(50, player.getCoins());
    }

    @Test
    public void testAddCoins() {
        BlackjackPlayer player = new BlackjackPlayer("Alex", 1000);
        player.addCoins(250);
        assertEquals(1250, player.getCoins());
    }

    @Test
    public void testCanAfford() {
        BlackjackPlayer player = new BlackjackPlayer("Alex", 10);
        assertTrue(player.canAfford(10));
        assertFalse(player.canAfford(11));
    }

}
