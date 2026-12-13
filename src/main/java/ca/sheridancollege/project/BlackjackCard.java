/*
 * BlackjackCard.java
 * one playing card with a suit and a rank. this is the card we actually use in
 * the game, it extends the starter's abstract Card class.
 * @author Simon Jaramillo, December 2026
 */
package ca.sheridancollege.project;

public class BlackjackCard extends Card {

	private final Suit suit;
	private final Rank rank;

	public BlackjackCard(Suit suit, Rank rank) {
		this.suit = suit;
		this.rank = rank;
	}

	public Suit getSuit() {
		return suit;
	}

	public Rank getRank() {
		return rank;
	}

	public int getValue() {
		return rank.getValue();
	}

	public boolean isAce() {
		return rank == Rank.ACE;
	}

	@Override
	public String toString() {
		return rank + " of " + suit;
	}
}
