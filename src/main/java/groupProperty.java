import java.util.ArrayList;
import java.util.List;

class groupProperty implements MonopolyProperty {
    private String groupName;
    private List<MonopolyProperty> properties = new ArrayList<>();

    public groupProperty(String groupName) {
        this.groupName = groupName;
    }

    public void addProperty(MonopolyProperty property) {
        properties.add(property);
    }

    @Override
    public void displayInfo() {
        System.out.println("Property Group: " + groupName);
        for (MonopolyProperty property : properties) {
            property.displayInfo();
        }
    }

    @Override
    public int calculateRent() {
        int totalRent = 0;
        for (MonopolyProperty property : properties) {
            totalRent += property.calculateRent();
        }
        return totalRent;
    }
}