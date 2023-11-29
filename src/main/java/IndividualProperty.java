public class IndividualProperty extends Position implements MonopolyProperty{
    private String name;
    private int index;
    private final int price;
    private int rent;
    private Player owner;

    public IndividualProperty(int index, String name, int price, int rent) {
        super(index,name);
        this.price = price;
        this.rent = rent;
    }

    @Override
    public void displayInfo() {
        System.out.println("Property: " + name);
        System.out.println("Price: $" + price);
        System.out.println("Rent: $" + rent);
    }

    @Override
    public int calculateRent() {
        return rent;
    }
    @Override
    public int calculatePrice(){
        return price;
    }

    public Player getOwner() {
        return owner;
    }

    public void setOwner(Player owner) {
        this.owner = owner;
    }
}
