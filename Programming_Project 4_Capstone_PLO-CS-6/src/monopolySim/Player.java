package monopolySim;

/**
 * Team: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course: CS 2430 - 501
 * Project: Programming Project 4 - Fall 2026
 * Author: Lia Day
 *
 *
 * Represents the player in the simulation 
 * with a specific position, jail status, jail turns,
 * and get out of jail free cards.
 */
public class Player {
	private int position;
	private boolean inJail;
	private int jailTurns;
	private Card chanceGetOutOfJail;
	private Card communityChestGetOutOfJail;

	public boolean isInJail() {
		return inJail;
	}

	public int getPosition() {
		return position;
	}

	public void sendToJail() {
		position = 10;
		inJail = true;
		jailTurns = 0;
	}

	/**
	 * Moves the player backwards or forward a specific number of spaces.
	 * Wraps the position around the board if needed.
	 * 
	 * @param total number of spaces to move
	 */
	public void move(int total) {
		position = Math.floorMod(position + total, 40);
	}

	public boolean hasGetOutOfJailCard() {
		return chanceGetOutOfJail != null || communityChestGetOutOfJail != null;
	}

	public void leaveJail() {
		inJail = false;
		jailTurns = 0;
	}

	public int getJailTurns() {
		return jailTurns;
	}
	
	 public void incrementJailTurns() {
		 jailTurns++;
	 }

	public Card useChanceGetOutOfJail() {
		Card card = chanceGetOutOfJail;
		chanceGetOutOfJail = null;
        return card;
	}

	public Card useCommunityChestGetOutOfJail() {
		 Card card = communityChestGetOutOfJail;
	     communityChestGetOutOfJail = null;
	     return card;
	}

	public void giveChanceGetOutOfJail(Card card) {
		chanceGetOutOfJail = card;
		
	}

	public void giveCommunityChestGetOutOfJail(Card card) {
		communityChestGetOutOfJail = card;
		
	}

	/**
	 * Sets the players to a specific position
	 * 
	 * @param destination the destination from 0 - 39
	 */
	public void setPosition(int destination) {
		if (destination < 0 || destination >= 40) {
            throw new IllegalArgumentException(
            		"Position must be between 0 and 39.");
        }

        position = destination;
	}

}
