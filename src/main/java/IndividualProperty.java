public class IndividualProperty implements MonopolyProperty{
    private String name;
    private int price;
    private int rent;


    public IndividualProperty(String name, int price, int rent) {
        this.name = name;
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
}
