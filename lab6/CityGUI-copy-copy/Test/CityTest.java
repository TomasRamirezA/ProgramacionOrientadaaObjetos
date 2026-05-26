package Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import domain.City;
import domain.Person;
import domain.Walker;
import domain.Assassin;
import domain.Item;

public class CityTest{
    private City city;

    @BeforeEach
    public void setUp(){
        city = new City();
    }

    @Test
    public void testCityInitialization(){
        assertNotNull(city);
        assertEquals(25, city.getSize());
    }

    @Test
    public void testSetAndGetItem(){
        Person person = new Person(city,5,5);
        city.setItem(5,5,person);
        assertEquals(person, city.getItem(5,5));
    }

    @Test
    public void testRemoveItem(){
        Person person = new Person(city,10,10);
        city.setItem(10,10,person);
        city.removeItem(10,10);
        assertNull(city.getItem(10,10));
    }

    @Test
    public void testIsEmpty(){
        assertFalse(city.isEmpty(3,3));
        Person person = new Person(city,3,3);
        city.setItem(3,3,person);
        assertFalse(city.isEmpty(3,3));
    }

    @Test
    public void testNeighborsEquals(){
        Walker walker1 = new Walker(city,8,8);
        Walker walker2 = new Walker(city,8,9);
        city.setItem(8,8,walker1);
        city.setItem(8,9,walker2);
        assertEquals(1,city.neighborsEquals(8,8));
    }
}