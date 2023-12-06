package Elements;

import java.util.Random;

public class Dice {
    private int numberOfDice;
    private Random random;
    private int roll1;
    private int roll2;

    public Dice() {
        this.random = new Random();
        this.roll1 = 0;
        this.roll2 = 0;
    }

    public int roll() {
        roll1 = random.nextInt(6) + 1;
        roll2 = random.nextInt(6) + 1;
        return roll1 + roll2;
    }

    public int getRoll1(){
        return roll1;
    }

    public int getRoll2(){
        return roll2;
    }
}
