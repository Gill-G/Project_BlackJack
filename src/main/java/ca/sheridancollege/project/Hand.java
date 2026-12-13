/*
 * Hand.java
 * one hand of cards for a player or the dealer. it works out what the hand is
 * worth, checks for bust and blackjack, and keeps track
 * of the bet on the hand and whether the hand is finished.
 * @author Baldeep Johal, December 2026
 */
package ca.sheridancollege.project;

public class Hand extends GroupOfCards {

	public static final int MAX_CARDS = 11;

	private int bet;
	private boolean finished;

	public Hand() {
		super(MAX_CARDS);
		bet = 0;
		finished = false;
	}

	public void addCard(BlackjackCard card) {
		getCards().add(card);
	}

	public int getValue() {
		int total = getHardTotal();
		if (hasAce() && total + 10 <= 21) {
			total += 10;
		}
		return total;
	}

	public boolean isSoft() {
		return hasAce() && getHardTotal() + 10 <= 21;
	}

	public boolean isBust() {
		return getValue() > 21;
	}

	public boolean isBlackjack() {
		return getCards().size() == 2 && getValue() == 21;
	}

	public boolean canSplit() {
		if (getCards().size() != 2) {
			return false;
		}
		BlackjackCard first = (BlackjackCard) getCards().get(0);
		BlackjackCard second = (BlackjackCard) getCards().get(1);
		return first.getValue() == second.getValue();
	}

	public boolean canDoubleDown() {
		return getCards().size() == 2;
	}

	public void finish() {
		finished = true;
	}

	public boolean isFinished() {
		return finished || getValue() >= 21;
	}

	public int getBet() {
		return bet;
	}

	public void setBet(int bet) {
		this.bet = bet;
	}

	@Override
	public String toString() {
		return getCards().toString();
	}

	private int getHardTotal() {
		int total = 0;
		for (Card card : getCards()) {
			BlackjackCard bjCard = (BlackjackCard) card;
			total += bjCard.getValue();
		}
		return total;
	}

	private boolean hasAce() {
		for (Card card : getCards()) {
			BlackjackCard bjCard = (BlackjackCard) card;
			if (bjCard.isAce()) {
				return true;
			}
		}
		return false;
	}
}
