import org.junit.Test;
import static org.junit.Assert.*;

public class ciclo1Test {

    @Test
    public void testCrearFosoPequeno() {
        Pit smallPit = new Pit();
        assertEquals(5, smallPit.getRows()); // Corrección: getRows en lugar de getRowss
        assertEquals(5, smallPit.getCols()); // Necesitas el getter getCols()
    }

    @Test
    public void testCrearFosoGrande() {
        Pit bigPit = new Pit(true);
        assertEquals(10, bigPit.getRows()); // Corrección: getRows en lugar de getRowss
        assertEquals(5, bigPit.getCols()); // Necesitas el getter getCols()
    }

    @Test
    public void testPutSeedsAñadirSemillas() {
        Pit pit = new Pit();

        pit.putSeeds(10);
        assertEquals(10, pit.seeds());

        pit.putSeeds(20);
        assertEquals(25, pit.seeds());

        pit.putSeeds(0);
        assertEquals(25, pit.seeds());
    }

    @Test
    public void testRemoveSeedsEliminarSemillas() {
        Pit pit = new Pit();
        pit.putSeeds(20);

        pit.removeSeeds(5);
        assertEquals(15, pit.seeds());

        pit.removeSeeds(20);
        assertEquals(0, pit.seeds());

        pit.removeSeeds(0);
        assertEquals(0, pit.seeds());
    }

    @Test
    public void testSeedsContarSemillas() {
        Pit pit = new Pit();
        assertEquals(0, pit.seeds());

        pit.putSeeds(7);
        assertEquals(7, pit.seeds());

        pit.removeSeeds(3);
        assertEquals(4, pit.seeds());
    }
}