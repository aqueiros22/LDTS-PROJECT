import Positions.Position;
import Property.GroupProperty;
import Property.IndividualProperty;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

class PropertyTest {

    @Test
    void testDisplayInfo() {
        GroupProperty groupProperty = new GroupProperty("Test Group");

        IndividualProperty mockProperty1 = mock(IndividualProperty.class);
        IndividualProperty mockProperty2 = mock(IndividualProperty.class);

        groupProperty.addProperty(mockProperty1);
        groupProperty.addProperty(mockProperty2);

        groupProperty.displayInfo();

        verify(mockProperty1, times(1)).displayInfo();
        verify(mockProperty2, times(1)).displayInfo();
    }

    @Test
    void testCalculateRent() {
        GroupProperty groupProperty = new GroupProperty("Test Group");

        IndividualProperty mockProperty1 = mock(IndividualProperty.class);
        IndividualProperty mockProperty2 = mock(IndividualProperty.class);

        when(mockProperty1.calculateRent()).thenReturn(50);
        when(mockProperty2.calculateRent()).thenReturn(75);

        groupProperty.addProperty(mockProperty1);
        groupProperty.addProperty(mockProperty2);

        int totalRent = groupProperty.calculateRent();

        verify(mockProperty1, times(1)).calculateRent();
        verify(mockProperty2, times(1)).calculateRent();

        assert totalRent == 125;
    }

    @Test
    void testCalculatePrice() {
        GroupProperty groupProperty = new GroupProperty("Test Group");

        IndividualProperty mockProperty1 = mock(IndividualProperty.class);
        IndividualProperty mockProperty2 = mock(IndividualProperty.class);

        when(mockProperty1.calculatePrice()).thenReturn(100);
        when(mockProperty2.calculatePrice()).thenReturn(150);

        groupProperty.addProperty(mockProperty1);
        groupProperty.addProperty(mockProperty2);

        int totalPrice = groupProperty.calculatePrice();

        verify(mockProperty1, times(1)).calculatePrice();
        verify(mockProperty2, times(1)).calculatePrice();

        assert totalPrice == 250;
    }
    @Test
    void testAddProperty() {
        GroupProperty groupProperty = new GroupProperty("Test Group");

        IndividualProperty realProperty1 = new IndividualProperty("Real Property 1", 1, new Position(0, 0), 200, 50, "Test Group");
        IndividualProperty realProperty2 = new IndividualProperty("Real Property 2", 2, new Position(0, 0), 100, 20, "Test Group");

        groupProperty.addProperty(realProperty1);
        groupProperty.addProperty(realProperty2);

        groupProperty.displayInfo();
    }
}

