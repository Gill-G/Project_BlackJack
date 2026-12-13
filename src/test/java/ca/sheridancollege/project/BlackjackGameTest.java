/*
 * BlackjackGameTest.java
 * simple tests for BlackjackGame
 */
package ca.sheridancollege.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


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
}
