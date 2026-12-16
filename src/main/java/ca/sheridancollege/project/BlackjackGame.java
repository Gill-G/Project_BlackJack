/*
 * BlackjackGame.java
 * this file is where the game actually runs. it signs up the players, then plays
 * rounds until everyone stops or runs out of coins, and then declares the winner.
 * it extends the starter Game class and uses ConsoleUI for all input and output.
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.List;

public class BlackjackGame extends Game {

	public static final int STARTING_COINS = 1000;
	public static final int MIN_BET = 10;
	public static final int MAX_PLAYERS = 4;
	public static final int MAX_HANDS_PER_PLAYER = 2;

	private Dealer dealer;

	private ConsoleUI ui;

	public BlackjackGame(ConsoleUI ui) {
		super("Blackjack");
		this.ui = ui;
		this.dealer = new Dealer();
	}

	@Override
	public void play() {
		ui.displayWelcome(STARTING_COINS, MIN_BET);
		registerAllPlayers();

		boolean keepPlaying = true;
		while (keepPlaying) {
			playRound();
			if (getPlayersWhoCanBet().isEmpty()) {
				ui.showMessage("\nNobody has enough coins left to bet.");
				keepPlaying = false;
			} else {
				keepPlaying = ui.promptPlayAgain();
			}
		}
		declareWinner();
	}

	public boolean registerPlayer(String name) {
		if (name == null || name.trim().isEmpty()) {
			return false;
		}
		if (getPlayers().size() >= MAX_PLAYERS) {
			return false;
		}

		for (Player player : getPlayers()) {
			if (player.getName().equalsIgnoreCase(name.trim())) {
				return false;
			}
		}
		getPlayers().add(new BlackjackPlayer(name.trim(), STARTING_COINS));
		return true;
	}

	private void registerAllPlayers() {
		int count = ui.promptPlayerCount(MAX_PLAYERS);
		for (int i = 1; i <= count; i++) {
			String name = ui.promptName(i);
			while (!registerPlayer(name)) {
				ui.showMessage("That name is blank or already taken, please pick another one.");
				name = ui.promptName(i);
			}
			ui.showMessage("Welcome, " + name.trim() + "! You start with " + STARTING_COINS + " coins.");
		}
	}

	public void playRound() {
		ui.showMessage("\n========== NEW ROUND ==========");

		List<BlackjackPlayer> roundPlayers = getPlayersWhoCanBet();
		for (BlackjackPlayer player : getBlackjackPlayers()) {
			if (!roundPlayers.contains(player)) {
				ui.showMessage(player.getName() + " doesn't have enough coins and sits out.");
			}
		}

		dealer.startNewRound();
		for (BlackjackPlayer player : roundPlayers) {
			player.startNewRound();
		}

		for (BlackjackPlayer player : roundPlayers) {
			takeBet(player);
		}

		for (int i = 0; i < 2; i++) {
			for (BlackjackPlayer player : roundPlayers) {
				player.getHands().get(0).addCard(dealer.dealCard());
			}
			dealer.takeCard();
		}
		ui.displayTable(dealer, roundPlayers);

		for (BlackjackPlayer player : roundPlayers) {
			playerTurn(player);
		}

		resolveRound(roundPlayers);
	}

	private void takeBet(BlackjackPlayer player) {
		boolean validBet = false;
		while (!validBet) {
			int bet = ui.promptBet(player, MIN_BET);
			if (bet < MIN_BET) {
				ui.showMessage("The minimum bet is " + MIN_BET + " coins.");
			} else if (!player.canAfford(bet)) {
				ui.showMessage("You don't have enough coins for that bet.");
			} else {
				player.placeBet(bet);
				player.getHands().get(0).setBet(bet);
				validBet = true;
			}
		}
	}

	private void playerTurn(BlackjackPlayer player) {

		for (int i = 0; i < player.getHands().size(); i++) {
			playHand(player, player.getHands().get(i));
		}
	}

	private void playHand(BlackjackPlayer player, Hand hand) {
		ui.displayTurn(player, hand, dealer);
		while (!hand.isFinished()) {

			boolean canDouble = hand.canDoubleDown() && player.canAfford(hand.getBet());
			boolean canSplit = canSplit(player, hand);
			String action = ui.promptAction(canDouble, canSplit);
			if (action.equals("h")) {
				hit(hand);
				ui.displayHand(player.getName(), hand);
			} else if (action.equals("s")) {
				stand(hand);
			} else if (action.equals("d")) {
				doubleDown(player, hand);
				ui.displayHand(player.getName(), hand);
			} else if (action.equals("p")) {
				split(player, hand);
			}
		}
	}

	public void hit(Hand hand) {
		hand.addCard(dealer.dealCard());
	}

	public void stand(Hand hand) {
		hand.finish();
	}

	public void doubleDown(BlackjackPlayer player, Hand hand) {
		if (!hand.canDoubleDown()) {
			ui.showMessage("You can only double down on your first two cards.");
		} else if (!player.canAfford(hand.getBet())) {
			ui.showMessage("You don't have enough coins to double down.");
		} else {
			player.placeBet(hand.getBet());
			hand.setBet(hand.getBet() * 2);
			hand.addCard(dealer.dealCard());
			hand.finish();
		}
	}

	private boolean canSplit(BlackjackPlayer player, Hand hand) {

    	return hand.canSplit()
            && player.getHands().size() < MAX_HANDS_PER_PLAYER
            && player.canAfford(hand.getBet());
	}

	public void split(BlackjackPlayer player, Hand hand) {

    // Check if the player can split the hand
    if (!canSplit(player, hand)) {
        ui.showMessage("You cannot split this hand.");
        return;
    }

    // Take the bet for the new hand
    player.placeBet(hand.getBet());

    // Create a new hand for the split
    Hand newHand = new Hand();
    newHand.setBet(hand.getBet());

    // Move the second card from the original hand to the new hand
    BlackjackCard secondCard =
            (BlackjackCard) hand.getCards().remove(1);

    newHand.addCard(secondCard);

    // Add this hand to the players current hand
    player.getHands().add(newHand);

    // Deal new card to each hand
    hand.addCard(dealer.dealCard());
    newHand.addCard(dealer.dealCard());

    // Display the hands
    ui.displayHand(player.getName(), hand);
    ui.displayHand(player.getName(), newHand);
}

	public void resolveRound(List<BlackjackPlayer> roundPlayers) {

		ui.showMessage("\n--- Dealer's turn ---");
		dealer.play();
		ui.displayDealer(dealer);

		ui.showMessage("\n========== RESULTS ==========");
		for (BlackjackPlayer player : roundPlayers) {
			for (Hand hand : player.getHands()) {
				Outcome outcome = getOutcome(hand, dealer.getHand());
				player.addCoins(outcome.getPayout(hand.getBet()));
				ui.displayResult(player, hand, outcome);
			}
		}

		ui.showMessage("");
		for (BlackjackPlayer player : getBlackjackPlayers()) {
			ui.displayBalance(player);
		}
	}

	public Outcome getOutcome(Hand playerHand, Hand dealerHand) {
		if (playerHand.isBust()) {
			return Outcome.LOSE;
		} else if (playerHand.isBlackjack() && dealerHand.isBlackjack()) {
			return Outcome.PUSH;
		} else if (playerHand.isBlackjack()) {
			return Outcome.BLACKJACK;
		} else if (dealerHand.isBlackjack()) {
			return Outcome.LOSE;
		} else if (dealerHand.isBust()) {
			return Outcome.WIN;
		} else if (playerHand.getValue() > dealerHand.getValue()) {
			return Outcome.WIN;
		} else if (playerHand.getValue() < dealerHand.getValue()) {
			return Outcome.LOSE;
		} else {
			return Outcome.PUSH;
		}
	}

	@Override
	public void declareWinner() {
		ui.showMessage("\n========== GAME OVER ==========");
		for (BlackjackPlayer player : getBlackjackPlayers()) {
			ui.displayBalance(player);
		}
		ui.displayWinners(getWinners());
	}

	public List<BlackjackPlayer> getWinners() {
		int mostCoins = 0;
		for (BlackjackPlayer player : getBlackjackPlayers()) {
			if (player.getCoins() > mostCoins) {
				mostCoins = player.getCoins();
			}
		}

		List<BlackjackPlayer> winners = new ArrayList<>();
		for (BlackjackPlayer player : getBlackjackPlayers()) {
			if (mostCoins > 0 && player.getCoins() == mostCoins) {
				winners.add(player);
			}
		}
		return winners;
	}

	public List<BlackjackPlayer> getBlackjackPlayers() {
		List<BlackjackPlayer> list = new ArrayList<>();
		for (Player player : getPlayers()) {
			list.add((BlackjackPlayer) player);
		}
		return list;
	}

	private List<BlackjackPlayer> getPlayersWhoCanBet() {
		List<BlackjackPlayer> list = new ArrayList<>();
		for (BlackjackPlayer player : getBlackjackPlayers()) {
			if (player.canAfford(MIN_BET)) {
				list.add(player);
			}
		}
		return list;
	}
}
