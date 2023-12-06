package Elements;

import Elements.Player;
import Positions.Position;
import Positions.Cell;

public class GoToJail extends Cell {

    public GoToJail(String name, int index, Position position) {
        super(name, index, position);
    }

    public void activate(Player player){
        player.goToJail();
    }
}
