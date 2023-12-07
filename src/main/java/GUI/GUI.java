package GUI;
import Elements.Player;
import Positions.*;

import java.io.IOException;

public interface GUI {
    ACTION getNextAction() throws IOException;
    void drawChar(Position pos, char c, String col);
    void drawText(Position pos, String txt, String col);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
    void redrawPlayer(Position old, Player player);
    enum ACTION {UP, DOWN, LEFT, RIGHT, NONE, QUIT, CHOOSE}
}
