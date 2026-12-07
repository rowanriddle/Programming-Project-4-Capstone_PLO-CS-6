package monopolySim;

import monopolySim.CardType;

/**
 * Team: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course: CS 2430 - 501
 * Project: Programming Project 4 - Fall 2026
 *
 * Represents a Monopoly card with a description, card type,
 * destination space, and movement information.
 */
public class Card {

    private String description;
    private CardType type;
    private int spaceIndex;
    private int movement;
    private boolean pastGo;

    public Card(String description, CardType type,
                int spaceIndex, int movement) {

        this.description = description;
        this.type = type;
        this.spaceIndex = spaceIndex;
        this.movement = movement;
        this.pastGo = false;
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

    public int getDestination() {
        return spaceIndex;
    }

    public int getMovement() {
        return movement;
    }

    public boolean getpastGo() {
        return pastGo;
    }

    public void setPastGo(boolean pastGo) {
        this.pastGo = pastGo;
    }
}
