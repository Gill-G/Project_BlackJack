/*
 * BlackjackPlayer.java
 * a real person playing the game. they have a name (from Player), a coin balance,
 * and their hand(s) for the current round (they'd have two hands if they split).
 * @author Abdul-Samad Ajibodu, December 2026
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.List;

public class BlackjackPlayer extends Player {

    private int coins;

    private List<Hand> hands;

    public BlackjackPlayer(String name, int startingCoins) {
        super(name);
        this.coins = startingCoins;
        this.hands = new ArrayList<>();
    }

    public int getCoins() {
        return coins;
    }

    public List<Hand> getHands() {
        return hands;
    }

    public boolean placeBet(int amount) {
        if (amount <= 0 || amount > coins) {
            return false;
        }
        coins -= amount;
        return true;
    }

    public void addCoins(int amount) {
        if (amount > 0) {
            coins += amount;
        }
    }

    public boolean canAfford(int amount) {
        return amount <= coins;
    }

    public void startNewRound() {
        hands.clear();
        hands.add(new Hand());
    }

    @Override
    public void play() {

    }
}
