import Elements.Dice;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DiceTest {
    @Test
    public void testBothRolls() {
        Dice dice = new Dice();
        int roll = dice.roll();
        assertTrue(2 <= roll && roll <= 12);
    }

    @Test
    public void testRoll1() {
        Dice dice = new Dice();
        dice.roll();

        int roll1 = dice.getRoll1();
        assertTrue(roll1 >= 1 && roll1 <= 6);
    }

    @Test
    public void testRoll2() {
        Dice dice = new Dice();
        dice.roll();

        int roll2 = dice.getRoll2();
        assertTrue(roll2 >= 1 && roll2 <= 6);
    }
}