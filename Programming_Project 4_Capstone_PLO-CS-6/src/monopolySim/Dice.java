package monopolySim;

/**
 * Team Name: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course and Section: CS 2430 - 501
 * Project Name: Programming Project 4 – Fall 2026
 * Author: Lia Day
 */

import java.util.Random;

public class Dice {

	private int dice1;
	private int dice2;
	private Random random;
	
	
	public Dice(Random random) {
		this.random = new Random();
	}
	
	public void roll() {
		dice1 = random.nextInt(6) + 1;
		dice2 = random.nextInt(6) + 1;
	}

	public int getDice1() {
		return dice1;
	}

	public int getDice2() {
		return dice2;
	}
	
	public int getTotal() {
		return dice1 + dice2;
	}
	
	public boolean isDoubles() {
		return dice1 == dice2; 
	}
}
