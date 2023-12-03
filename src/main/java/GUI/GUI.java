package GUI;
import Positions.*;
import javax.swing.text.Position;
import java.io.IOException;

public interface GUI {
    ACTION getNextAction() throws IOException;
    void drawColor(Position pos);
    void drawText(Positions.Position pos, String txt, String col);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;

    enum ACTION {UP, DOWN, LEFT, RIGHT, NONE, QUIT, CHOOSE}
}
