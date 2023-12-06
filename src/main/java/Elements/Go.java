package Elements;

import Elements.Player;
import Positions.Position;
import Positions.Cell;

public class Go extends Cell {
    final static int goPass = 200;

    public Go(String name, int index, Position position) {
        super(name, index, position);
    }

    public void activate (Player player){
        player.receivePayment(goPass);
    }
}
