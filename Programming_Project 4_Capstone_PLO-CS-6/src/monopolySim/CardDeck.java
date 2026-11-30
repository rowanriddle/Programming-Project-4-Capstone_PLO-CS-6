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

/**
 * Creates a card deck with draw and discard piles. 
 * The draw pile is initially shuffled.
 * Handles card mechanics of drawing and discarding draw cards 
 * and reshuffling when the draw pile is empty.
 */
public class CardDeck {

	private ArrayList<Card> drawPile;
	private ArrayList<Card> discardPile;
	
	
	public CardDeck(ArrayList<Card> drawPile) {
		this.drawPile = new ArrayList<Card>(drawPile);
		this.discardPile = new ArrayList<Card>(discardPile);
		
		Collections.shuffle(this.drawPile);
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
	
	/**
	 * Adds a drawn card to the discard pile.
	 * @param card the card being discarded.
	 */
	public void discardCard(Card card) {
		if(card != null) {
			discardPile.add(card);
		}
	}


	private void reshuffleDiscardPile() {
		drawPile.addAll(discardPile);
		discardPile.clear();
		
		Collections.shuffle(drawPile);
		
	}

	public void returnGetOutOfJailCard(Card card) {
		if (card != null) {
            drawPile.add(card);
            Collections.shuffle(drawPile);
        }
	}

	public ArrayList<Card> getDrawPile() {
		return drawPile;
	}


	public ArrayList<Card> getDiscardPile() {
		return discardPile;
	}
	
	
}
