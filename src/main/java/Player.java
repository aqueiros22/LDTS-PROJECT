import java.util.ArrayList;
import java.util.List;

public class Player{
    private String name;
    private int money;
    private List<IndividualProperty> ownedProperties;

    public Player(String name) {
        this.name = name;
        this.money = 999999999; // Initial balance for each player
        this.ownedProperties = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getMoney() {
        return money;
    }

    public void pay(int value) {
        money -= value;
    }

    public void receivePayment(int value) {
        money += value;
    }

    public List<IndividualProperty> getOwnedProperties() {
        return ownedProperties;
    }
    public void addPlayerProperty(IndividualProperty property){
        ownedProperties.add(property);
    }
}
