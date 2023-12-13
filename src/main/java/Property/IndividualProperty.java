package Property;

import Elements.Player;
import Positions.Cell;
import Positions.Position;

public class IndividualProperty extends Cell implements MonopolyProperty{
    private int price;
    private int rent;
    private Player owner;
    private String group;
    private boolean isMortgaged = false;


    public IndividualProperty(String name, int index, Position position, int price, int rent, String group) {
        super(name, index, position);
        this.price = price;
        this.rent = rent;
        this.owner = null;
        this.group=group;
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
    public String getGroup() {
        return group;
    }
    public void setGroup(String group) {
        this.group = group;
    }
    public boolean isMortgaged() {
        return isMortgaged;
    }

    public int getMortgageValue() {
       return price / 4;
    }

    public void setMortgaged(boolean mortgaged) {
        isMortgaged = true;
    }
    public int getUnmortgageValue() {
        return price * 3 / 4;
    }

    public void setUnmortgaged() {
        isMortgaged = false;
    }
}
