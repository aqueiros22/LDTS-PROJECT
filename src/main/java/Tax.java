public class Tax extends Special{

    private int price;

    public Tax(String name) {
        super(name);
        this.price = 100;
    }

//    public Option activate(Player player) {
//        return new PayTaxOption(player, price);
//    }

}