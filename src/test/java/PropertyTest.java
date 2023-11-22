import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PropertyTest {
    @Test
    void testIndividualProperty() {
        // Create an individual property
        IndividualProperty individualProperty = new IndividualProperty("Test Property", 200, 15);

        // Verify the displayInfo method
        individualProperty.displayInfo();

        // Verify the calculateRent method
        assert individualProperty.calculateRent() == 15;
        assert individualProperty.calculatePrice() == 200;
    }

    @Test
    void testPropertyGroup() {
        // Create mock individual properties
        MonopolyProperty mockProperty1 = mock(MonopolyProperty.class);
        MonopolyProperty mockProperty2 = mock(MonopolyProperty.class);

        // Set up behavior for the mock properties
        when(mockProperty1.calculateRent()).thenReturn(20);
        when(mockProperty2.calculateRent()).thenReturn(25);

        when(mockProperty1.calculatePrice()).thenReturn(100);
        when(mockProperty2.calculatePrice()).thenReturn(150);

        // Create a property group and add mock properties
        GroupProperty propertyGroup = new GroupProperty("Test Group");
        propertyGroup.addProperty(mockProperty1);
        propertyGroup.addProperty(mockProperty2);

        // Verify the displayInfo method
        propertyGroup.displayInfo();

        // Verify the calculateRent method
        assert propertyGroup.calculateRent() == 45;
        assert propertyGroup.calculatePrice() == 250;


    }
}
