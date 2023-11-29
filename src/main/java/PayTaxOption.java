public class PayTaxOption extends GameOption {

    private int tax;
    private Player player;

    public PayTaxOption(Player p, int price) {
        isAutoActivated = true;
        this.tax = price;
        this.player = player;
    }

    @Override
    public String activate() {
        player.pay(tax);
        return toString();
    }

    public String toString(){
        return player.toString()+" pays: " + tax + "to the bank";
    }
}