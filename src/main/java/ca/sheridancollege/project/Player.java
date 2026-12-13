/**
 * Player.java
 * the base player class from the starter code. every player has a unique name.
 * BlackjackPlayer (the real people) and Dealer (the computer) both extend this.
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 */
package ca.sheridancollege.project;

public abstract class Player {

	private String name;

	public Player(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public abstract void play();

}
