/*
 * Dealer.java
 * This file is the dealer. it owns the deck and deals all the cards, keeps
 * its second card hidden until the players are done, then plays its own hand
 * by the house rule (keep hitting until it has 17 or more)
 * @author Abdul-Samad Ajibodu, December 2026
 */
package ca.sheridancollege.project;

public class Dealer extends Player {

    public static final int STAND_VALUE = 17;

    private Hand hand;
    private Deck deck;
    private boolean cardHidden;

    public Dealer() {
        super("Dealer");
        hand = new Hand();
        deck = new Deck();
        cardHidden = true;
    }

    public void startNewRound() {
        deck.reset();
        deck.shuffle();
        hand = new Hand();
        cardHidden = true;
    }

    public BlackjackCard dealCard() {
        return deck.deal();
    }

    public void takeCard() {
        hand.addCard(dealCard());
    }

    public boolean shouldHit() {
        return hand.getValue() < STAND_VALUE;
    }

    @Override
    public void play() {
        revealHiddenCard();
        while (shouldHit()) {
            takeCard();
        }
    }

    public void revealHiddenCard() {
        cardHidden = false;
    }

    public boolean isCardHidden() {
        return cardHidden;
    }

    public BlackjackCard getUpCard() {
        return (BlackjackCard) hand.getCards().get(0);
    }

    public Hand getHand() {
        return hand;
    }
}
