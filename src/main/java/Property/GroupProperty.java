package Property;

import java.util.ArrayList;
import java.util.List;

class GroupProperty implements MonopolyProperty {
    private String groupName;
    private List<MonopolyProperty> properties = new ArrayList<>();

    public GroupProperty(String groupName) {
        this.groupName = groupName;
    }

    public void addProperty(MonopolyProperty property) {
        properties.add(property);
    }

    @Override
    public void displayInfo() {
        System.out.println("Property Group: " + groupName);
    }

    @Override
    public int calculateRent() {
        int totalRent = 0;
        for (MonopolyProperty property : properties) {
            totalRent += property.calculateRent();
        }
        return totalRent;
    }
    @Override
    public int calculatePrice() {
        int totalPrice = 0;
        for (MonopolyProperty property : properties) {
            totalPrice += property.calculatePrice();
        }
        return totalPrice;
    }
}