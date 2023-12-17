import BoardGame.BoardGame;
import Elements.Board;
import Elements.Dice;
import Elements.Player;
import GUI.LanternaGUI;
import Positions.Position;
import Property.IndividualProperty;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BoardGameTest {
    @Mock
    private LanternaGUI graphics;
    @InjectMocks
    private BoardGame boardGame;


    @Test
    void calculateWinnersLogicTest() {
        MockitoAnnotations.openMocks(this);
        boardGame = new BoardGame(graphics);
        Player player1 = boardGame.getPlayers().get(0);
        Player player2 = boardGame.getPlayers().get(1);
        player1.setMoney(500);
        player2.setMoney(700);

        boardGame.calculateWinners();

        assertEquals(1, boardGame.getWinners().size());
        assertEquals(player2, boardGame.getWinners().get(0));
    }

    @Test
    void movePlayerGoTest() throws IOException {
        Player player = mock(Player.class);
        when(player.getIndex()).thenReturn(26); // Assuming an index that triggers receivePayment logic
        when(player.getName()).thenReturn("test");
        when(player.getMoney()).thenReturn(100); // Set initial money value
        when(player.getPosition()).thenReturn(new Position(99,62)); // Set initial position

        LanternaGUI graphics = mock(LanternaGUI.class);

        // Create the BoardGame instance with the mocked objects
        BoardGame boardGame = new BoardGame(graphics);

        // Call the method you want to test
        boardGame.movePlayer(player, 2);

        // Verify that drawText and refresh methods are called as expected
        verify(graphics, times(1)).drawText(
                eq(new Position(16,20)),
                eq("You receive 200!"),
                eq("#FFFFFF")
        );
        verify(player, times(1)).receivePayment(200);
        verify(graphics, times(2)).refresh();
    }

    @Test
    void jailLogicTest_PlayerHasOutOfJailCard() throws IOException {
        MockitoAnnotations.openMocks(this);
        Player player = mock(Player.class);
        when(player.getOutOfJailCards()).thenReturn(1);

        boardGame.handleInJail(player, 1, 2);

        verify(graphics, times(1)).drawText(eq(new Position(16, 21)), eq("You use a card to leave jail!"), eq("#FFFFFF"));
        verify(graphics, times(1)).refresh();
        verify(player, times(1)).incrementOutOfJailCards(-1);
        verify(player, times(1)).setInJail(false);
        verify(player, times(1)).resetJailCount();
    }
    @Test
    void jailLogicTest_PlayerSpentThreeTurns() throws IOException {
        MockitoAnnotations.openMocks(this);
        Player player = mock(Player.class);
        when(player.getJailCount()).thenReturn(3);

        boardGame.handleInJail(player, 1, 2);

        verify(graphics, times(1)).drawText(eq(new Position(16, 21)), eq("You have spent 3 turns in jail. You are now free!"), eq("#FFFFFF"));
        verify(graphics, times(1)).refresh();
        verify(player, times(1)).setInJail(false);
        verify(player, times(1)).resetJailCount();
    }

    @Test
    void jailLogicTest_PlayerRollsDouble() throws IOException {
        MockitoAnnotations.openMocks(this);
        Player player = mock(Player.class);
        when(player.getMoney()).thenReturn(0);

        boardGame.handleInJail(player, 3, 3);

        verify(graphics, times(1)).drawText(eq(new Position(16, 21)), eq("You rolled a double, you are free from jail!"), eq("#FFFFFF"));
        verify(graphics, times(1)).refresh();
        verify(player, times(1)).setInJail(false);
        verify(player, times(1)).resetJailCount();
    }

    @Test
    public void testWait() {
        BoardGame boardGame = new BoardGame(graphics);

        long startTime = System.currentTimeMillis();
        int waitTime = 1000;

        boardGame.wait(waitTime);

        long endTime = System.currentTimeMillis();
        long elapsedTime = endTime - startTime;

        long acceptableError = 50;

        assertTrue(elapsedTime >= (waitTime - acceptableError));
        assertTrue(elapsedTime <= (waitTime + acceptableError));
    }

    @Test
    public void testGetLandingName() {
        BoardGame boardGame = new BoardGame(graphics);

        Player playerSpecial = new Player("1", new Position(98, 61));
        playerSpecial.setIndex(4);
        assertEquals("CHANCE", boardGame.getLandingName(playerSpecial));

        Player playerHouse = new Player("2", new Position(98, 61));
        playerHouse.setIndex(2);
        assertEquals("BIBLIOTECA", boardGame.getLandingName(playerHouse));
    }
}

