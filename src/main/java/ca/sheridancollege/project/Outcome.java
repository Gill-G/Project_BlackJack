/*
 * Outcome.java
 * the four ways a hand can end up against the dealer, and how many coins the
 * player gets back for each one.
 * @author Baldeep Johal, December 2026
 */
package ca.sheridancollege.project;

public enum Outcome {
	WIN, LOSE, PUSH, BLACKJACK;

	public int getPayout(int bet) {

		switch (this) {
		case BLACKJACK:
			return bet + (bet * 3 / 2);
		case WIN:
			return bet * 2;
		case PUSH:
			return bet;
		default:
			return 0;
		}
	}
}
