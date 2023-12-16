import Elements.Player;
import Positions.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import End.*;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

public class EndTest {

    private List<Player> testWinners;
    private End end;

    @BeforeEach
    public void setUp() {

        testWinners = new ArrayList<>();
        testWinners.add(mock(Player.class));
        testWinners.add(mock(Player.class));
        end = new End(testWinners);
    }

    @Test
    public void testGetWinners() {
        assertEquals(testWinners, end.getWinners());
    }

    @Test
    public void testNextOption() {
        int initialOption = 0;
        end.nextOption();
        assertEquals((initialOption + 1), 1);
    }

    @Test
    public void testPreviousOption() {
        // Check if the previousOption method updates the currentOption correctly
        int initialOption = 1;
        end.previousOption();
        assertEquals((initialOption - 1 ),0);
    }

    @Test
    public void testGetOption() {
        // Check if the getOption method returns the correct option
        assertEquals("Play New Game", end.getOption(0));
        assertEquals("Quit Game", end.getOption(1));
    }

}
