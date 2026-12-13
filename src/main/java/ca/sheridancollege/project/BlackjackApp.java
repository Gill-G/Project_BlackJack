/*
 * BlackjackApp.java
 * where the program starts. it makes the console ui, hands it to the game,
 * and starts playing. all the real work happens in BlackjackGame.
 */
package ca.sheridancollege.project;

public class BlackjackApp {

	public static void main(String[] args) {
		ConsoleUI ui = new ConsoleUI();
		BlackjackGame game = new BlackjackGame(ui);
		game.play();
	}
}
