/*
 * Rank.java
 * the 13 card ranks and how many points each one is worth in blackjack.
 * number cards are worth their number, face cards are worth 10, and an ace starts at 1
 * @author Simon Jaramillo, December 2026
 */
package ca.sheridancollege.project;

public enum Rank {
    TWO(2), THREE(3), FOUR(4), FIVE(5), SIX(6), SEVEN(7), EIGHT(8), NINE(9), TEN(10),
    JACK(10), QUEEN(10), KING(10), ACE(1);

    private final int value;

    Rank(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
