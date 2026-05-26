package Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.Color;
import domain.Walker;
import domain.City;
import domain.Item;
import domain.Agent;
import domain.Person;

public class WalkerTest{
    private City city;
    private Walker walker;

    @BeforeEach
    public void setUp() {
        city = new City();
        walker = new Walker(city,2,3);
    }

    @Test
    public void testGetRow() {
        assertEquals(2,walker.getRow());
    }

    @Test
    public void testGetColumn() {
        assertEquals(3,walker.getColumn());
    }

    @Test
    public void testGetColor() {
        assertEquals(Color.GREEN,walker.getColor());
    }
    
    @Test
    void testWalkerMovesNorth() {
        Walker walker = new Walker(city, 2, 2);
        city.setItem(2, 2, walker);
        walker.decide();
        assertEquals(1, walker.getRow());
    }

    @Test
    public void testShape() {
        assertEquals(Item.SQUARE,walker.shape());
    }
}
