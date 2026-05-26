import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Pruebas unitarias para la clase Pit.
 */
public class PitTest {
    private Pit smallPit;
    private Pit bigPit;

    @Before
    public void setUp() {
        smallPit = new Pit(false); // Foso pequeño
        bigPit = new Pit(true);  // Foso grande
    }

    @Test
    public void testChangeColors() {
        smallPit.changeColors("red", "blue");
        // No hay métodos para obtener colores, asumimos que no lanza errores.
        assertTrue(true);
    }

    @Test
    public void testMoveTo() {
        smallPit.moveTo(100, 150);
        bigPit.moveTo(200, 250);
        // No hay getters para coordenadas, asumimos que no lanza errores.
        assertTrue(true);
    }
}
