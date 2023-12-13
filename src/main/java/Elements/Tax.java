package Elements;

import Positions.Position;
import Positions.Cell;

public class Tax extends Cell {

    public int getPrice() {
        return price;
    }

    private final int price = 100;

    public Tax(String name, int index, Position position) {
        super(name, index, position);
    }

}