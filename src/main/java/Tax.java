import Positions.Position;
import Positions.Special;

public class Tax extends Special {

    private int price = 100;

    public Tax(String name, int index, Position position) {
        super(name, index, position);
    }

    public GameOption activate(Player player, Parking parking) {
        return new PayTaxOption(player, parking, price);
    }

}