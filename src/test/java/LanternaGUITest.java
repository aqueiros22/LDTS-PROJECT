import GUI.LanternaGUI;
import GUI.GUI.ACTION;
import Elements.Player;
import Positions.Position;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class LanternaGUITest {

    private Screen screen;
    private LanternaGUI gui;
    private TextGraphics tg;

    @BeforeEach
    void setUp() {
        screen = Mockito.mock(Screen.class);
        tg = Mockito.mock(TextGraphics.class);

        Mockito.when(screen.newTextGraphics()).thenReturn(tg);

        gui = new LanternaGUI(screen);
    }

    @Test
    void testGetNextActionQuit() throws IOException {
        KeyStroke keyStroke = new KeyStroke(Character.valueOf('q'), false, false);
        when(screen.pollInput()).thenReturn(keyStroke);

        ACTION result = gui.getNextAction();

        assertEquals(ACTION.QUIT, result, "Pressing 'q' should result in QUIT action");
        verify(screen, times(1)).pollInput();
    }

    @Test
    void testGetNextActionArrowUp() throws IOException {
        KeyStroke keyStroke = new KeyStroke(KeyType.ArrowUp);
        when(screen.pollInput()).thenReturn(keyStroke);

        ACTION result = gui.getNextAction();

        assertEquals(ACTION.UP, result, "Pressing ArrowUp should result in UP action");
        verify(screen, times(1)).pollInput();
    }
    @Test
    void testDrawChar() {
        Position position = new Position(1, 1);
        char character = 'A';
        String color = "#FF0000";

        gui.drawChar(position, character, color);

        verify(tg, times(1)).setForegroundColor(TextColor.Factory.fromString(color));
        verify(tg, times(1)).putString(position.getX(), position.getY(), String.valueOf(character));
    }
    @Test
    void drawText() {
        Position position = new Position(1, 1);
        String text = "Monopoly";
        String color = "#336699";

        gui.drawText(position, text, color);

        Mockito.verify(tg, Mockito.times(1)).setForegroundColor(TextColor.Factory.fromString(color));
        Mockito.verify(tg, Mockito.times(1)).putString(position.getX(), position.getY(), text);
    }

    @Test
    void redrawPlayer() {
        Position oldPosition = new Position(1, 1);
        Player player = new Player("Player1", new Position(2, 2));

        gui.redrawPlayer(oldPosition, player);

        Mockito.verify(tg, Mockito.times(1)).setForegroundColor(TextColor.Factory.fromString("#000000"));
        Mockito.verify(tg, Mockito.times(1)).putString(oldPosition.getX(), oldPosition.getY(), " ");

        int expectedX = player.getPosition().getX() + Character.getNumericValue(player.getName().charAt(0));
        int expectedY = player.getPosition().getY();

        Mockito.verify(tg, Mockito.times(1)).setForegroundColor(TextColor.Factory.fromString("#FF8FF4"));
        Mockito.verify(tg, Mockito.times(1)).putString(expectedX, expectedY, String.valueOf(player.getName().charAt(0)));
    }
}
