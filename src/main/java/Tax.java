import Positions.Position;
import Positions.Special;

public class Tax extends Special {

    private int price;

    public Tax(String name, int index, Position position, int price) {
        super(name, index, position);
        this.price = 100;
    }

    public GameOption activate(Player player, Parking parking) {
        return new PayTaxOption(player, parking, price);
    }

}