/*
 * ConsoleUI.java
 * everything the players see and type goes through this page. it asks the
 * questions, makes sure what they type is usable
 * and prints the table and the results.
 * @author Abdul-Samad Ajibodu, December 2026
 */
package ca.sheridancollege.project;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {

    private Scanner input;

    public ConsoleUI() {
        input = new Scanner(System.in);
    }

    public void displayWelcome(int startingCoins, int minBet) {
        System.out.println("=====================================");
        System.out.println("        Welcome to Blackjack!");
        System.out.println("=====================================");
        System.out.println("Get closer to 21 than the dealer without going over.");
        System.out.println("Everyone starts with " + startingCoins + " coins and the minimum bet is "
                + minBet + ".\n");
    }

    public int promptPlayerCount(int maxPlayers) {
        int count = readInt("How many players? (1-" + maxPlayers + "): ");
        while (count < 1 || count > maxPlayers) {
            System.out.println("Please enter a number from 1 to " + maxPlayers + ".");
            count = readInt("How many players? (1-" + maxPlayers + "): ");
        }
        return count;
    }

    public String promptName(int playerNumber) {
        System.out.print("Enter a name for player " + playerNumber + ": ");
        return input.nextLine().trim();
    }

    public int promptBet(BlackjackPlayer player, int minBet) {
        System.out.println();
        displayBalance(player);
        return readInt(player.getName() + ", place your bet (minimum " + minBet + "): ");
    }

    public String promptAction(boolean canDouble, boolean canSplit) {
        String options = "(h)it, (s)tand";
        String validLetters = "hs";
        if (canDouble) {
            options += ", (d)ouble down";
            validLetters += "d";
        }
        if (canSplit) {
            options += ", s(p)lit";
            validLetters += "p";
        }

        System.out.print("Choose " + options + ": ");
        String choice = input.nextLine().trim().toLowerCase();

        while (choice.length() != 1 || !validLetters.contains(choice)) {
            System.out.print("That's not an option. Choose " + options + ": ");
            choice = input.nextLine().trim().toLowerCase();
        }
        return choice;
    }

    public boolean promptPlayAgain() {
        System.out.print("\nPlay another round? (y/n): ");
        String answer = input.nextLine().trim().toLowerCase();
        while (!answer.equals("y") && !answer.equals("n")) {
            System.out.print("Please type y or n: ");
            answer = input.nextLine().trim().toLowerCase();
        }
        return answer.equals("y");
    }

    public void displayTable(Dealer dealer, List<BlackjackPlayer> players) {
        System.out.println("\n---------- THE TABLE ----------");
        displayDealer(dealer);
        for (BlackjackPlayer player : players) {
            for (Hand hand : player.getHands()) {
                displayHand(player.getName(), hand);
            }
        }
    }

    public void displayDealer(Dealer dealer) {
        if (dealer.isCardHidden()) {
            System.out.println(dealer.getName() + ": [" + dealer.getUpCard() + ", (hidden card)]");
        } else {
            displayHand(dealer.getName(), dealer.getHand());
        }
    }

    public void displayTurn(BlackjackPlayer player, Hand hand, Dealer dealer) {
        System.out.println("\n--- " + player.getName() + "'s turn (coins: " + player.getCoins()
                + ", bet: " + hand.getBet() + ") ---");
        System.out.println("Dealer shows: " + dealer.getUpCard());
        displayHand(player.getName(), hand);
    }

    public void displayHand(String name, Hand hand) {
        System.out.println(name + ": " + hand + "  value: " + describeValue(hand));
    }

    public void displayResult(BlackjackPlayer player, Hand hand, Outcome outcome) {
        int change = outcome.getPayout(hand.getBet()) - hand.getBet();
        String coins = "" + change;
        if (change > 0) {
            coins = "+" + change;
        }
        System.out.println(player.getName() + ": " + hand + "  value: " + hand.getValue()
                + "  ->  " + outcome + " (" + coins + " coins)");
    }

    public void displayBalance(BlackjackPlayer player) {
        System.out.println(player.getName() + " has " + player.getCoins() + " coins.");
    }

    public void displayWinners(List<BlackjackPlayer> winners) {
        if (winners.isEmpty()) {
            System.out.println("Everyone went broke... the house wins this time!");
        } else if (winners.size() == 1) {
            BlackjackPlayer winner = winners.get(0);
            System.out.println("The winner is " + winner.getName() + " with "
                    + winner.getCoins() + " coins!");
        } else {
            String names = "";
            for (int i = 0; i < winners.size(); i++) {
                if (i > 0) {
                    names += " and ";
                }
                names += winners.get(i).getName();
            }
            System.out.println("It's a tie between " + names + " with "
                    + winners.get(0).getCoins() + " coins each!");
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private String describeValue(Hand hand) {
        String text = "" + hand.getValue();
        if (hand.isBlackjack()) {
            text += "  BLACKJACK!";
        } else if (hand.isBust()) {
            text += "  BUST!";
        } else if (hand.isSoft()) {
            text += " (soft)";
        }
        return text;
    }
}
