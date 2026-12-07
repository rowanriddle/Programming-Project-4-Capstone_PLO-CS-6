package monopolySim;

import java.util.Random;

/**
 * Represents two six-sided dice used in the Monopoly simulation.
 */
public class Dice {

    private int dice1;
    private int dice2;
    private Random random;

    /**
     * Creates dice with a new random number generator.
     */
    public Dice() {
        random = new Random();
    }

    /**
     * Creates dice using a supplied random number generator.
     * Allows repeatable simulations when using a seeded Random.
     */
    public Dice(Random random) {
        if (random == null) {
            throw new IllegalArgumentException("Random cannot be null.");
        }

        this.random = random;
    }

    /**
     * Rolls both dice.
     */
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
