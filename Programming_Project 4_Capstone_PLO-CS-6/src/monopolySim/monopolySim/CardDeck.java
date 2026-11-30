package monopolySim;

/**
 * Team Name: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course and Section: CS 2430 - 501
 * Project Name: Programming Project 4 – Fall 2026
 * Author: Lia Day
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Creates a card deck with draw and discard piles. 
 * Handles card mechanics of drawing, discarding draw cards and reshuffling
 * when the draw pile is empty.
 */
public class CardDeck {

	private ArrayList<Card> drawPile;
	private ArrayList<Card> discardPile;
	
	
	public CardDeck(ArrayList<Card> drawPile, ArrayList<Card> discardPile) {
		drawPile = new ArrayList<Card>();
		discardPile = new ArrayList<Card>();
	}
	
	public CardDeck(List<Card> chanceCards) {
		// TODO Auto-generated constructor stub
	}

	/**
	 * Draws a card from the draw pile.
	 * 
	 * @return the first card in the draw pile, which is removed
	 *  and returned.
	 */
	public Card drawCard() {
		if (drawPile.isEmpty()) {
			reshuffleDiscardPile();
		}
		
		if (drawPile.isEmpty()) {
			return null;
		}
		
		return drawPile.remove(0);
	}


	private void reshuffleDiscardPile() {
		drawPile.addAll(discardPile);
		discardPile.clear();
		
		Collections.shuffle(drawPile);
		
	}


	public ArrayList<Card> getDrawPile() {
		return drawPile;
	}


	public ArrayList<Card> getDiscardPile() {
		return discardPile;
	}

	public void returnGetOutOfJailCard(Card card) {
		// TODO Auto-generated method stub
		
	}

	public void discardCard(Card card) {
		// TODO Auto-generated method stub
		
	}
	
	
}
