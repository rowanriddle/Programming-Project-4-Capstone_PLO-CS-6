package monopolySim;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Creates a card deck with draw and discard piles.
 * Handles drawing, discarding, and reshuffling cards
 * when the draw pile becomes empty.
 */
public class CardDeck {

    private ArrayList<Card> drawPile;
    private ArrayList<Card> discardPile;
    private Random random;

    /**
     * Creates a deck using existing draw and discard piles.
     */
    public CardDeck(ArrayList<Card> drawPile, ArrayList<Card> discardPile) {
        this.random = new Random();
        this.drawPile = new ArrayList<>(drawPile);
        this.discardPile = new ArrayList<>(discardPile);
    }

    /**
     * Creates a deck from a list of cards using a new Random instance.
     */
    public CardDeck(List<Card> cards) {
        this(cards, new Random());
    }

    /**
     * Creates a deck using a supplied Random instance.
     * This allows simulations with the same seed to be repeatable.
     */
    public CardDeck(List<Card> cards, Random random) {
        this.random = random;
        this.drawPile = new ArrayList<>(cards);
        this.discardPile = new ArrayList<>();

        Collections.shuffle(this.drawPile, this.random);
    }

    /**
     * Draws and removes the next card.
     *
     * @return the drawn card
     */
    public Card drawCard() {

        if (drawPile.isEmpty()) {
            reshuffleDiscardPile();
        }

        if (drawPile.isEmpty()) {
            throw new IllegalStateException(
                "Cannot draw a card: both piles are empty."
            );
        }

        return drawPile.remove(0);
    }

    /**
     * Moves discarded cards back into the draw pile and shuffles them.
     */
    private void reshuffleDiscardPile() {

        if (discardPile.isEmpty()) {
            return;
        }

        drawPile.addAll(discardPile);
        discardPile.clear();

        Collections.shuffle(drawPile, random);
    }

    public ArrayList<Card> getDrawPile() {
        return drawPile;
    }

    public ArrayList<Card> getDiscardPile() {
        return discardPile;
    }

    /**
     * Adds a card to the discard pile.
     */
    public void discardCard(Card card) {
        if (card != null) {
            discardPile.add(card);
        }
    }

    /**
     * Returns a Get Out of Jail Free card to the discard pile.
     */
    public void returnGetOutOfJailCard(Card card) {
        if (card != null) {
            discardPile.add(card);
        }
    }
}
