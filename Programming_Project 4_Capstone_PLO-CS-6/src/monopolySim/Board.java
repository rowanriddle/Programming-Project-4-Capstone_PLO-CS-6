package monopolySim;

/**
 * Team Name: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course and Section: CS 2430 - 501
 * Project Name: Programming Project 4 – Fall 2026
 * Author: Lia Day
 */

import java.util.ArrayList;

/**
 * Creates the monopoly board.
 * Stores all 40 spaces and tracks the 
 * number of visits to each space during
 * the simulation.
 */
public class Board {

	private ArrayList<Space> spaces;
	private int[] visitsPerSpace;
	private int totalVisits;
	
	
	public Board() {
	    spaces = new ArrayList<Space>();
	    visitsPerSpace = new int[40];
	    totalVisits = 0;
	    initializeBoard();
	}


	public ArrayList<Space> getSpaces() {
		return spaces;
	}


	public int[] getVisitsPerSpace() {
		return visitsPerSpace;
	}


	public int getTotalVisits() {
		return totalVisits;
	}
	
	public void recordVisit(int position) {
		visitsPerSpace[position]++;
		totalVisits++;
	}
	
	public void initializeBoard() {
		spaces.add(new Space("GO", 0, SpaceType.GO));
		spaces.add(new Space("Mediterranean Avenue", 1, SpaceType.PROPERTY));
		spaces.add(new Space("Community Chest", 2, SpaceType.COMMUNITY_CHEST));
		spaces.add(new Space("Baltic Avenue", 3, SpaceType.PROPERTY));
		spaces.add(new Space("Income Tax", 4, SpaceType.TAX));
		spaces.add(new Space("Reading Railroad", 5, SpaceType.RAILROAD));
		spaces.add(new Space("Oriental Avenue", 6, SpaceType.PROPERTY));
		spaces.add(new Space("Chance", 7, SpaceType.CHANCE));
		spaces.add(new Space("Vermont Avenue", 8, SpaceType.PROPERTY));
		spaces.add(new Space("Connecticut Avenue", 9, SpaceType.PROPERTY));
		spaces.add(new Space("Jail / Just Visiting", 10, SpaceType.JAIL));
		spaces.add(new Space("St. Charles Place", 11, SpaceType.PROPERTY));
		spaces.add(new Space("Electric Company", 12, SpaceType.UTILITY));
		spaces.add(new Space("States Avenue", 13, SpaceType.PROPERTY));
		spaces.add(new Space("Virginia Avenue", 14, SpaceType.PROPERTY));
		spaces.add(new Space("Pennsylvania Railroad", 15, SpaceType.RAILROAD));
		spaces.add(new Space("St. James Place", 16, SpaceType.PROPERTY));
		spaces.add(new Space("Community Chest", 17, SpaceType.COMMUNITY_CHEST));
		spaces.add(new Space("Tennessee Avenue", 18, SpaceType.PROPERTY));
		spaces.add(new Space("New York Avenue", 19, SpaceType.PROPERTY));
		spaces.add(new Space("Free Parking", 20, SpaceType.FREE_PARKING));
		spaces.add(new Space("Kentucky Avenue", 21, SpaceType.PROPERTY));
		spaces.add(new Space("Chance", 22, SpaceType.CHANCE));
		spaces.add(new Space("Indiana Avenue", 23, SpaceType.PROPERTY));
		spaces.add(new Space("Illinois Avenue", 24, SpaceType.PROPERTY));
		spaces.add(new Space("B&O Railroad", 25, SpaceType.RAILROAD));
		spaces.add(new Space("Atlantic Avenue", 26, SpaceType.PROPERTY));
		spaces.add(new Space("Ventnor Avenue", 27, SpaceType.PROPERTY));
		spaces.add(new Space("Water Works", 28, SpaceType.UTILITY));
		spaces.add(new Space("Marvin Gardens", 29, SpaceType.PROPERTY));
		spaces.add(new Space("Go To Jail", 30, SpaceType.GO_TO_JAIL));
		spaces.add(new Space("Pacific Avenue", 31, SpaceType.PROPERTY));
		spaces.add(new Space("North Carolina Avenue", 32, SpaceType.PROPERTY));
		spaces.add(new Space("Community Chest", 33, SpaceType.COMMUNITY_CHEST));
		spaces.add(new Space("Pennsylvania Avenue", 34, SpaceType.PROPERTY));
		spaces.add(new Space("Short Line Railroad", 35, SpaceType.RAILROAD));
		spaces.add(new Space("Chance", 36, SpaceType.CHANCE));
		spaces.add(new Space("Park Place", 37, SpaceType.PROPERTY));
		spaces.add(new Space("Luxury Tax", 38, SpaceType.TAX));
		spaces.add(new Space("Boardwalk", 39, SpaceType.PROPERTY));
	}
	
}
