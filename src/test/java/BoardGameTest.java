import BoardGame.BoardGame;
import Elements.Dice;
import Elements.Player;
import GUI.LanternaGUI;
import Positions.Position;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.*;

class BoardGameTest {
    @Mock
    private LanternaGUI graphics;
    @InjectMocks
    private BoardGame boardGame;
    private LanternaGUI mockGUI;
    private Player mockPlayer;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    void jailLogic() throws IOException {
        Player player = mock(Player.class);
        when(player.getJailCount()).thenReturn(2);
        when(player.getOutOfJailCards()).thenReturn(0);
        when(player.getMoney()).thenReturn(150);

        boardGame.handleInJail(player, 2, 2);

        verify(graphics, Mockito.times(1)).drawText(Mockito.any(Position.class), Mockito.anyString(), Mockito.anyString());
        verify(graphics, Mockito.times(1)).refresh();
    }



}
