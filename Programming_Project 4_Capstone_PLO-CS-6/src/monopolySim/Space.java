package monopolySim;

/**
 * Team Name: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course and Section: CS 2430 - 501
 * Project Name: Programming Project 4 – Fall 2026
 * Author: Lia Day
 */

public class Space {
	
	private String name;
	private int position;
	private SpaceType type;
	
	public Space(String name, int position, SpaceType type) {
		this.name = name;
		this.position = position;
		this.type = type;
	}

	public String getName() {
		return name;
	}

	public int getPosition() {
		return position;
	}

	public SpaceType getType() {
		return type;
	}
}
