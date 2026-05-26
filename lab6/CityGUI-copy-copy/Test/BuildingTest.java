package Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.Color;
import domain.Building;
import domain.City;
import domain.Item;

public class BuildingTest{
    private City city;
    private Building building;
    
    @BeforeEach
    public void setUp(){
        city = new City();
    }

    @Test
    public void testBuildingConstructor_Success(){
        building = new Building(city,22,22);
        assertNotNull(building);
    }

    @Test
    public void testGetColor(){
        building = new Building(city,18,11);
        assertEquals(new Color(70,70,70), building.getColor());
    }

    @Test
    public void testShape(){
        building = new Building(city,22,22);
        assertEquals(Item.SQUARE,building.shape());
    }

    @Test
    public void testIsActive(){
        building = new Building(city,22,22);
        assertTrue(building.isActive());
    }

    @Test
    public void testIsAgent(){
        building = new Building(city,22,22);
        assertFalse(building.isAgent());
    }

    @Test
    public void testIsInsideBuilding(){
        building = new Building(city,18,11);
        assertTrue(building.isInsideBuilding(18,11));
        assertFalse(building.isInsideBuilding(5,6));
    }
}