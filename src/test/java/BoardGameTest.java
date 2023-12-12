import BoardGame.BoardGame;
import Elements.Board;
import Elements.Dice;
import Elements.Player;
import GUI.LanternaGUI;
import Positions.Position;
import Property.IndividualProperty;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.*;

class BoardGameTest {
    @Mock
    private LanternaGUI graphics;
    @InjectMocks
    private BoardGame boardGame;



    @Test
    void jailLogic() throws IOException {
        MockitoAnnotations.openMocks(this);
        Player player = mock(Player.class);
        when(player.getJailCount()).thenReturn(2);
        when(player.getOutOfJailCards()).thenReturn(0);
        when(player.getMoney()).thenReturn(150);

        boardGame.handleInJail(player, 2, 2);

        verify(graphics, Mockito.times(1)).drawText(Mockito.any(Position.class), Mockito.anyString(), Mockito.anyString());
        verify(graphics, Mockito.times(1)).refresh();
    }

    @Test
    void calculateWinnersShouldSetWinnersCorrectly() {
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
}
