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
                return;
            }
        }
        money -= value;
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
            propertyToSell.setOwner(null);
        }
        return money >= amountNeeded;
    }

    public boolean isBankrupt(int amountNeeded) {
        if (money < amountNeeded) {
            boolean soldProperties = sellPropertiesUntilAffordable(amountNeeded);
            if (!soldProperties) {
                return true;
            }
        }
        return false;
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

    public void clearProperties(){
        while(!ownedProperties.isEmpty()){
            IndividualProperty property = ownedProperties.remove(0);
            money+=property.calculatePrice();
            property.setOwner(null);
        }
    }
    public void mortgageProperty(IndividualProperty property) {
        if (property.getOwner() == this && !property.isMortgaged()) {
            int mortgageValue = property.getMortgageValue();
            this.receivePayment(mortgageValue);
            property.setMortgaged(true);
        }
    }
    public void unmortgageProperty(IndividualProperty property) {
        if (property.getOwner() == this && property.isMortgaged()) {
            int unmortgageValue = property.getUnmortgageValue();
            this.pay(unmortgageValue);
            property.setMortgaged(false);
        }
    }
    public List<IndividualProperty> getMortgagedProperties() {
        List<IndividualProperty> mortgagedProperties = new ArrayList<>();
        for (IndividualProperty property : ownedProperties) {
            if (property.isMortgaged()) {
                mortgagedProperties.add(property);
            }
        }
        return mortgagedProperties;
    }
    public List<IndividualProperty> getUnmortgagedProperties() {
        List<IndividualProperty> unmortgagedProperties = new ArrayList<>();
        for (IndividualProperty property : ownedProperties) {
            if (!property.isMortgaged()) {
                unmortgagedProperties.add(property);
            }
        }
        return unmortgagedProperties;
    }
    public boolean mortgagePropertiesUntilAffordable(int amountNeeded) {
        List<IndividualProperty> unmortgagedProperties = getUnmortgagedProperties();

        while (money < amountNeeded && !unmortgagedProperties.isEmpty()) {
            IndividualProperty propertyToMortgage = unmortgagedProperties.remove(0);
            int mortgageValue = propertyToMortgage.getMortgageValue();
            money += mortgageValue;
            propertyToMortgage.setMortgaged(true);
        }

        return money >= amountNeeded;
    }
    public void setMoney(int money) {
        this.money = money;
    }
    public void addProperty(IndividualProperty property) {
        ownedProperties.add(property);
    }

    public void removeProperty(IndividualProperty property) {
        ownedProperties.remove(property);
    }
}