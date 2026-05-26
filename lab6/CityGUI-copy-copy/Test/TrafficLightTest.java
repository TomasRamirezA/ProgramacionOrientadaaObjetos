package Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.Color;
import domain.TrafficLight;
import domain.Item;

public class TrafficLightTest {
    private TrafficLight trafficLight;
    @BeforeEach
    public void setUp(){
        trafficLight = new TrafficLight();
    }

    @Test
    public void testInitialState(){
        assertEquals(Color.RED, trafficLight.getColor());
    }

    @Test
    public void testChangeState(){
        trafficLight.change();
        assertEquals(Color.YELLOW,trafficLight.getColor());
        trafficLight.change();
        assertEquals(Color.GREEN,trafficLight.getColor());
        trafficLight.change();
        assertEquals(Color.YELLOW,trafficLight.getColor());
        trafficLight.change();
        assertEquals(Color.RED,trafficLight.getColor());
    }

    @Test
    public void testShape(){
        assertEquals(Item.ROUND,trafficLight.shape());
    }

    @Test
    public void testIsActive(){
        assertTrue(trafficLight.isActive());
    }

    @Test
    public void testIsAgent(){
        assertFalse(trafficLight.isAgent());
    }
}
