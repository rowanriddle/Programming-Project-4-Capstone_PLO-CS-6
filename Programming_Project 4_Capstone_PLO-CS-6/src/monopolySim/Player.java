
package monopolySim;

/**
 * Team: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course: CS 2430 - 501
 * Project: Programming Project 4 – Fall 2026
 *
 * Stores the player's current position, jail status,
 * jail attempts, and Get Out of Jail Free cards.
 */
public class Player {

    // Current position on the 40-space board.
    private int position;

    // Whether the player is currently incarcerated.
    private boolean inJail;

    // Number of failed attempts to roll doubles while in Jail.
    private int jailTurns;

    // Get Out of Jail Free cards.
    private Card chanceGetOutOfJail;
    private Card communityChestGetOutOfJail;

    /**
     * Creates a player starting on GO.
     */
    public Player() {
        reset();
    }

    /**
     * Moves the player forward around the board.
     * The board contains 40 spaces, numbered 0 through 39.
     */
    public void move(int spaces) {
        position = Math.floorMod(position + spaces, 40);
    }

    /**
     * Sends the player directly to Jail.
     */
    public void sendToJail() {
        position = 10;
        inJail = true;
        jailTurns = 0;
    }

    /**
     * Releases the player from Jail.
     */
    public void leaveJail() {
        inJail = false;
        jailTurns = 0;
    }

    public int getPosition() {
        return position;
    }

    /**
     * Sets the player's position on the board.
     */
    public void setPosition(int position) {
        this.position = Math.floorMod(position, 40);
    }

    public boolean isInJail() {
        return inJail;
    }

    public int getJailTurns() {
        return jailTurns;
    }

    public void incrementJailTurns() {
        jailTurns++;
    }

    /**
     * Returns whether the player has at least one
     * Get Out of Jail Free card.
     */
    public boolean hasGetOutOfJailCard() {
        return chanceGetOutOfJail != null
                || communityChestGetOutOfJail != null;
    }

    public void giveChanceGetOutOfJail(Card card) {
        chanceGetOutOfJail = card;
    }

    public void giveCommunityChestGetOutOfJail(Card card) {
        communityChestGetOutOfJail = card;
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

    /**
     * Resets the player for a new independent simulation.
     */
    public void reset() {
        position = 0;
        inJail = false;
        jailTurns = 0;
        chanceGetOutOfJail = null;
        communityChestGetOutOfJail = null;
    }
}
