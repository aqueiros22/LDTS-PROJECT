package Elements;

import Elements.Player;
import Options.*;
import Positions.Position;
import Positions.Cell;

public class Jail extends Cell {

    public Jail(String name, int index, Position position) {
        super(name, index, position);
    }

    public GameOption activate(Player player){
        if (player.isInJail())
            return new GetOutOfTheJailOption(player);
        return null;
    }
}
