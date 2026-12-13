/**
 * Game.java
 * the base game class from the starter code. it holds the game's name and the
 * list of players. BlackjackGame extends this and fills in play() and declareWinner().
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 * @author Gurnoor Gill (modified), December 2026
 */
package ca.sheridancollege.project;

import java.util.ArrayList;

public abstract class Game {

	private final String name;

	private ArrayList<Player> players;

	public Game(String name) {
		this.name = name;
		players = new ArrayList<>();
	}

	public String getName() {
		return name;
	}

	public ArrayList<Player> getPlayers() {
		return players;
	}

	public void setPlayers(ArrayList<Player> players) {
		this.players = players;
	}

	public abstract void play();

	public abstract void declareWinner();

}
