package Property;

import Elements.Player;
import Positions.Cell;
import Positions.Position;

public class IndividualProperty extends Cell implements MonopolyProperty{
    private int price;
    private int rent;

    private Player owner;


    public IndividualProperty(String name, int index, Position position, int price, int rent) {
        super(name, index, position);
        this.price = price;
        this.rent = rent;
        this.owner = null;
    }

    @Override
    public void displayInfo() {
        System.out.println("Name:" + getName());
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
