package Options;

import Elements.Parking;
import Elements.Player;

public class PayTaxOption extends GameOption {

    private int tax;
    private Player player;
    private Parking parking;

    public PayTaxOption(Player p, Parking parking, int price) {
        isAutoActivated = true;
        this.tax = price;
        this.parking = parking;
        this.player = player;
    }

    @Override
    public String activate() {
        player.pay(tax);
        parking.addMoney(tax);
        return toString();
    }

    public String toString(){
        return player.toString()+" pays: " + tax + "to the bank";
    }
}