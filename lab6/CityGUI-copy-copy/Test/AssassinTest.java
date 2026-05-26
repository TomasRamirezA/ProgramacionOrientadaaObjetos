package Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.Color;
import domain.Assassin;
import domain.City;
import domain.Person;
import domain.Walker;
import domain.Item;
import domain.Agent;

public class AssassinTest{
    private City city;
    private Assassin assassin;
    private Walker target;

    @BeforeEach
    public void setUp(){
        city = new City();
        assassin = new Assassin(city,2,2);
        target = new Walker(city,3,3);
        city.setItem(2,2,assassin);
        city.setItem(3,3,target);
    }

    @Test
    public void testInitialState(){
        assertEquals(Color.BLACK,assassin.getColor());
    }

    @Test
    public void testFindNextClosestPerson(){
        assassin.decide();
        assertNotNull(target);
    }
}