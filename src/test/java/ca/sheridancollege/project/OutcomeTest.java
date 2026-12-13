/*
 * OutcomeTest.java
 * simple tests for Outcome
 * @author Baldeep Johal, December 2026
 */
package ca.sheridancollege.project;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class OutcomeTest {

    @Test
    public void testWinPaysDouble() {
        assertEquals(200, Outcome.WIN.getPayout(100));
    }

    @Test
    public void testBlackjackPaysThreeToTwo() {
        assertEquals(250, Outcome.BLACKJACK.getPayout(100));
    }

    @Test
    public void testPushGivesTheBetBack() {
        assertEquals(100, Outcome.PUSH.getPayout(100));
    }

    @Test
    public void testLosePaysNothing() {
        assertEquals(0, Outcome.LOSE.getPayout(100));
    }
}
