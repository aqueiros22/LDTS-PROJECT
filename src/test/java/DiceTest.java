import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DiceTest {
    @Test
    public void dice() {
        Dice dice = new Dice(2);
        int roll = dice.roll();
        assertTrue(2 <= roll && roll <= 12);
    }
}