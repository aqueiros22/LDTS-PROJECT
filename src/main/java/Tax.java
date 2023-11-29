public class Tax extends Special{

    private int price;

    public Tax(String name) {
        super(name);
        this.price = 100;
    }

    public GameOption activate(Player player, Parking parking) {
        return new PayTaxOption(player, parking, price);
    }

}