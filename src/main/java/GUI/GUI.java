package GUI;
import java.io.IOException;

public interface GUI {
    ACTION getNextAction() throws IOException;
    void drawChar(Positions.Position pos, char c, String col);
    void drawText(Positions.Position pos, String txt, String col);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;

    void drawBoard() throws IOException;

    enum ACTION {UP, DOWN, LEFT, RIGHT, NONE, QUIT, CHOOSE}
}
