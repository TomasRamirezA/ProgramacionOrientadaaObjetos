package Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import domain.City;
import domain.Schelling;

class SchellingTest {
    private City city;
    private Schelling person;

    @BeforeEach
    public void setUp() {
        city = new City();
        person = new Schelling(city, 2, 2);
        city.setItem(2, 2, person);
    }

    @Test
    void testCountNeighbors() {
        city.setItem(1, 1, new Schelling(city, 1, 1));
        city.setItem(1, 2, new Schelling(city, 1, 2));
        assertEquals(3, person.countNeighbors());
    }
    
    @Test
    void testNoMoveIfHappy() {
        city.setItem(1, 1, new Schelling(city, 1, 1));
        city.setItem(1, 2, new Schelling(city, 1, 2));
        city.setItem(2, 1, new Schelling(city, 2, 1));
        person.decide();
        int originalRow = person.getRow();
        int originalCol = person.getColumn();
        person.moveIfNeeded();
        assertEquals(originalRow, person.getRow());
        assertEquals(originalCol, person.getColumn());
    }
    
    @Test
    public void testMoveIfNeeded() {
        city.setItem(1, 1, new Schelling(city, 1, 1));
        city.setItem(1, 2, new Schelling(city, 1, 2));
        person.decide();
        person.moveIfNeeded();
    }
}
