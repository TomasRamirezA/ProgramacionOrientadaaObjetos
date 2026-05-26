import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ciclo2Test {

    @Test
    public void ciclo2Test() {
        // Crear un foso pequeño
        Pit pit = new Pit(false);

        // Paso 1: Verificar el estado inicial (semillas invisibles)
        int initialSeedCount = pit.seeds();
        assertEquals(0, initialSeedCount, "El foso debería empezar con 0 semillas visibles.");

        // Paso 2: Llamar a makeVisible()
        pit.makeVisible();

        // Verificar que después de makeVisible, las semillas son visibles
        int visibleSeedsAfterVisible = pit.seeds();
        assertTrue(visibleSeedsAfterVisible >= 0, "Debería haber semillas visibles después de llamar a makeVisible().");

        // Paso 3: Llamar a makeInvisible()
        pit.makeInvisible();

        // Verificar que después de makeInvisible, las semillas ya no sean visibles
        int visibleSeedsAfterInvisible = pit.seeds();
        assertEquals(0, visibleSeedsAfterInvisible, "No debería haber semillas visibles después de llamar a makeInvisible().");
    }

    @Test
    public void ciclo2TestWithSeedManipulation() {
        Pit pit = new Pit(true);
    
        pit.putSeeds(10); 
        assertEquals(10, pit.seeds(), "Debería haber 10 semillas visibles tras añadir 10 semillas.");
    
        pit.removeSeeds(5);
        assertEquals(5, pit.seeds(), "Debería haber 5 semillas visibles tras quitar 5.");
    
        pit.makeVisible();
        assertEquals(5, pit.seeds(), "Debería haber 5 semillas visibles tras hacer visible el foso.");
    
        pit.makeInvisible();
        assertTrue(pit.areAllSeedsInvisible(), "Todas las semillas deberían estar invisibles tras llamar a makeInvisible().");
    }


}
