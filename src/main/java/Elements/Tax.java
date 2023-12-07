package Elements;

import Options.*;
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

    public GameOption activate(Player player, Parking parking) {
        return new PayTaxOption(player, parking, price);
    }

}