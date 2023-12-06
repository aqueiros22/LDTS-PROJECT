package GUI;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;

import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class LanternaGUI implements GUI{
    private final Screen screen;

    public LanternaGUI(Screen screen) {
        this.screen = screen;
    }

    public LanternaGUI(int w, int h) throws IOException, FontFormatException, URISyntaxException {
        URL resource = getClass().getClassLoader().getResource("square.ttf");
        File fontFile = new File(resource.toURI());
        Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        ge.registerFont(font);

        Font loadedFont = font.deriveFont(Font.PLAIN, 15);
        AWTTerminalFontConfiguration fontConfig = AWTTerminalFontConfiguration.newInstance(loadedFont);
        Terminal terminal = createTerminal(w, h, fontConfig);
        this.screen = createScreen(terminal);
    }

    private Screen createScreen(Terminal terminal) throws IOException {
        final Screen screen;
        screen = new TerminalScreen(terminal);

        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
        return screen;
    }

    private Terminal createTerminal(int w, int h, AWTTerminalFontConfiguration fontConfig) throws IOException {
        TerminalSize terminalSize = new TerminalSize(w, h);
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory().setInitialTerminalSize(terminalSize);
        terminalFactory.setForceAWTOverSwing(true);
        terminalFactory.setTerminalEmulatorFontConfiguration(fontConfig);
        Terminal terminal = terminalFactory.createTerminal();
        return terminal;
    }


    public ACTION getNextAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null) return ACTION.NONE;

        if (keyStroke.getKeyType() == KeyType.EOF) return ACTION.QUIT;
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'q') return ACTION.QUIT;

        if (keyStroke.getKeyType() == KeyType.ArrowUp) return ACTION.UP;
        if (keyStroke.getKeyType() == KeyType.ArrowRight) return ACTION.RIGHT;
        if (keyStroke.getKeyType() == KeyType.ArrowDown) return ACTION.DOWN;
        if (keyStroke.getKeyType() == KeyType.ArrowLeft) return ACTION.LEFT;

        if (keyStroke.getKeyType() == KeyType.Enter) return ACTION.CHOOSE;

        return ACTION.NONE;
    }

    @Override
    public void drawChar(Positions.Position pos, char c, String col) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(col));
        tg.putString(pos.getX(), pos.getY(), ""+c);
    }

    @Override
    public void drawText(Positions.Position pos, String txt, String col) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(col));
        tg.putString(pos.getX(), pos.getY(), txt);
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }

    @Override
    public void drawBoard() throws IOException {
        this.clear();
        URL resource = LanternaGUI.class.getResource("/board/monopolyBoard.txt");
        BufferedReader br = new BufferedReader(new FileReader(resource.getFile()));
        List<String> lines = new ArrayList<>();
        for(String line; (line = br.readLine())!=null;) lines.add(line);
        for(int y = 0; y < lines.size(); y++){
            String l = lines.get(y);
            for(int x = 0; x < l.length(); x++){
                char c = l.charAt(x);
                switch(c){
                    case '@':
                        drawChar(new Positions.Position(x,y),'█', "#8C573C");
                        break;
                    case '!':
                        drawChar(new Positions.Position(x,y),'█', "#B5DFF9");
                        break;
                    case '.':
                        drawChar(new Positions.Position(x,y),'█', "#C94893");
                        break;
                    case ',':
                        drawChar(new Positions.Position(x,y),'█', "#DF993E");
                        break;
                    case '-':
                        drawChar(new Positions.Position(x,y),'█', "#D93831");
                        break;
                    case ';':
                        drawChar(new Positions.Position(x,y),'█', "#FCF150");
                        break;
                    case '/':
                        drawChar(new Positions.Position(x,y),'█', "#55AE63");
                        break;
                    case '+':
                        drawChar(new Positions.Position(x,y),'█', "#300BB5");
                        break;
                    case ':':
                        drawChar(new Positions.Position(x,y),'█', "#BEAAAA");
                        break;
                    case '<':
                        drawChar(new Positions.Position(x,y),'^', "#FFFF00");
                        break;
                    default:
                        drawChar(new Positions.Position(x,y),c, "#FFFFFF");
                        break;
                }
            }
        }

        this.refresh();
    }
}
