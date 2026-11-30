package monopolySim;

import java.util.Random;

public class Dice {

    private int dice1;
    private int dice2;
    private Random random;

    public Dice() {
        random = new Random();
    }

    public Dice(Random random) {
        this.random = random;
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
