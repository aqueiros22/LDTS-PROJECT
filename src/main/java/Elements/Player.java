package Elements;

import Property.*;
import Positions.*;
import java.util.ArrayList;
import java.util.List;

public class Player{
    static int jail_price = 100;
    private String name;
    private int money;
    private List<IndividualProperty> ownedProperties;
    private boolean inJail = false;
    private int outOfJailCards = 0;
    private int jailCount = 0;
    private int index = 0;
    private Position position;

    public Player(String name, Position pos) {
        this.name = name;
        this.money = 2000;
        this.ownedProperties = new ArrayList<>();
        this.position=pos;
    }

    public String getName() {
        return name;
    }

    public int getMoney() {
        return money;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public void setInJail(boolean inJail) {
        this.inJail = inJail;
    }

    public void pay(int value) {
        if (money < value) {
            boolean soldProperties = sellPropertiesUntilAffordable(value);
            if (!soldProperties) {
                System.out.println(name + " is bankrupt!");
                return;
            }
        }
        money -= value;
        System.out.println(name + " paid " + value + " money.");
    }

    public void receivePayment(int value) {
        money += value;
    }

    public int getOutOfJailCards() {
        return outOfJailCards;
    }

    public void incrementOutOfJailCards(int val) {
        this.outOfJailCards+=val;
    }


    public List<IndividualProperty> getOwnedProperties() {
        return ownedProperties;
    }
    public void addPlayerProperty(IndividualProperty property){
        ownedProperties.add(property);
    }

    public boolean InJail(){
        jailCount--;
        if (jailCount < 0){
            inJail = false;
        }

        return inJail;
    }

    public String goToJail(){
        inJail = true;
        jailCount = 3;
        index = 7;
        return name + " has gone to jail!";
    }
    public boolean getOutOfJail(){
        if (money < jail_price)
            return false;
        money -= 100;
        this.inJail = false;
        return true;
    }
    public boolean isInJail(){
        return inJail;
    }

    public void setIndex(int index){
        if(index > 27 || index < 0) return;
        this.index = index;
    }

    public int getIndex() {
        return index;
    }


    public boolean sellPropertiesUntilAffordable(int amountNeeded) {
        while (money < amountNeeded && !ownedProperties.isEmpty()) {
            IndividualProperty propertyToSell = ownedProperties.remove(0);
            int salePrice = propertyToSell.calculatePrice();
            money += salePrice;
            System.out.println(name + " sold " + propertyToSell.getName() + " for " + salePrice + " money.");
            propertyToSell.setOwner(null);
        }
        return money >= amountNeeded;
    }

    public boolean isBankrupt(int amountNeeded) {
        if (money < amountNeeded) {
            boolean soldProperties = sellPropertiesUntilAffordable(amountNeeded);
            if (!soldProperties) {
                System.out.println(name + " is bankrupt!");
                return true;
            }
        }
        return false;
    }
    public boolean buyProperty(IndividualProperty property) {
        if (property == null || property.getOwner() != null) {
            return false;
        }

        int propertyPrice = property.calculatePrice();

        if (money >= propertyPrice) {
            pay(propertyPrice);
            property.setOwner(this);
            addPlayerProperty(property);
            System.out.println(name + " bought " + property.getName() + " for $" + propertyPrice);
            return true;
        } else {
            System.out.println(name + " doesn't have enough money to buy " + property.getName());
            return false;
        }
    }
    public void resetJailCount() {
        jailCount = 0;
    }

    public void incrementJailCount() {
        jailCount++;
    }

    public int getJailCount() {
        return jailCount;
    }

}

