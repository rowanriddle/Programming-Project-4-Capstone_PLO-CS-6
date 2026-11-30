package monopolySim;

/**
 * Team Name: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course and Section: CS 2430 - 501
 * Project Name: Programming Project 4 – Fall 2026
 * Author: Lia Day
 */


/**
 * Represents cards in monopoly with a specific description, type of card, 
 * and space index (the space the card will take you to) if applicable.
 */
public class Card {
	private String description;
	private CardType type;
	private int spaceIndex;
	private boolean pastGo;
	
	public Card(String description, CardType type, int spaceIndex, int i) {
		this.description = description;
		this.type = type;
		this.spaceIndex = spaceIndex;
	}

	public String getDescription() {
		return description;
	}

	public CardType getType() {
		return type;
	}

	public int getSpaceIndex() {
		return spaceIndex;
	}
	
	public boolean getpastGo() {
		return pastGo;
	}

	public Object getDestination() {
		// TODO Auto-generated method stub
		return null;
	}

	public int getMovement() {
		// TODO Auto-generated method stub
		return 0;
	}
}
