package Property;

import java.util.ArrayList;
import java.util.List;

public class GroupProperty implements MonopolyProperty {
    private String groupName;
    private List<IndividualProperty> properties = new ArrayList<>();

    public GroupProperty(String groupName) {
        this.groupName = groupName;
    }

    public void addProperty(IndividualProperty property) {
        properties.add(property);
    }

    @Override
    public void displayInfo() {
        System.out.println("Property Group: " + groupName);
        for (IndividualProperty property : properties) {
            property.displayInfo();
        }
    }

    @Override
    public int calculateRent() {
        int totalRent = 0;
        for (MonopolyProperty property : properties) {
            if (property instanceof MonopolyProperty) {
                totalRent += ((MonopolyProperty) property).calculateRent();
            }
        }
        return totalRent;
    }

    @Override
    public int calculatePrice() {
        int totalPrice = 0;
        for (MonopolyProperty property : properties) {
            if (property instanceof MonopolyProperty) {
                totalPrice += ((MonopolyProperty) property).calculatePrice();
            }
        }
        return totalPrice;
    }

}