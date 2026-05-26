package Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.Color;
import domain.Person;
import domain.City;
import domain.Item;

public class PersonTest{
    private City city;
    private Person person;

    @BeforeEach
    public void setUp(){
        city = new City();
        person = new Person(city,2,3);
    }

    @Test
    public void testGetRow(){
        assertEquals(2,person.getRow());
    }

    @Test
    public void testGetColumn(){
        assertEquals(3,person.getColumn());
    }

    @Test
    public void testGetColor(){
        assertEquals(Color.BLUE,person.getColor());
    }

    @Test
    public void testDecide(){
        person.decide();
        assertTrue(person.getSteps() % 3 == 0 || person.getSteps() % 3 == 1 || person.getSteps() % 3 == 2);
    }

    @Test
    public void testChange(){
        int initialSteps = person.getSteps();
        person.change();
        assertEquals(initialSteps + 1, person.getSteps());
    }

    @Test
    public void testIsActive(){
        assertTrue(person.isActive());
    }
}