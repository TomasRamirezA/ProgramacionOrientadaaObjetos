/**
 * La clase Pit representa un foso rectangular que puede contener semillas. 
 * Proporciona funcionalidades para inicializar el foso, agregar/eliminar semillas, 
 * cambiar colores y mover su posición en una interfaz gráfica.
 */
public class Pit {
    private boolean big; // Indica si el foso es grande (true) o pequeño (false)
    private Seed[][] seeds; // Arreglo bidimensional para almacenar objetos Seed
    private Rectangle pit; // Rectángulo de fondo que representa el foso
    private static final int SMALL_ROWS = 5; // Filas en un foso pequeño
    private static final int SMALL_COLS = 5; // Columnas en un foso pequeño
    private static final int BIG_ROWS = 10; // Filas en un foso grande
    private static final int BIG_COLS = 5; // Columnas en un foso grande
    private static final int SEED_SIZE = 20; // Tamaño de cada semilla
    private static final int SPACING = 25; // Espaciado entre semillas
    private static final int INITIAL_X = 50; // Coordenada inicial en x del foso
    private static final int INITIAL_Y = 50; // Coordenada inicial en y del foso
    private int rows; // Número de filas del foso
    private int cols; // Número de columnas del foso
    private int seedCount; // Número total de semillas visibles en el foso
    
    /**
     * Constructor que inicializa el foso con un tamaño específico.
     * @param big Si es true, crea un foso grande (10x5); si es false, crea un foso pequeño (5x5).
     */
    public Pit(boolean big) {
        this.big = big;
        seedCount = 0;
        // Establecer dimensiones según el tamaño
        if (big) {
            rows = BIG_ROWS;
            cols = BIG_COLS;
        } else {
            rows = SMALL_ROWS;
            cols = SMALL_COLS;
        }
        seeds = new Seed[rows][cols];
        initializePit();
        initializeSeeds();
    }
    
    /**
     * Constructor por defecto que crea un foso pequeño (5x5).
     */
    public Pit() {
        this(false);
    }
    
    /**
     * Inicializa el rectángulo de fondo del foso.
     */
    private void initializePit() {
        pit = new Rectangle();
        if (big) {
            // Si el foso es grande, intercambiamos las dimensiones.
            pit.changeSize(rows * SPACING + 10, cols * SPACING + 10);
        } else {
            // Si el foso es pequeño, mantenemos las dimensiones normales.
            pit.changeSize(cols * SPACING + 10, rows * SPACING + 10);
        }
        pit.changeColor("black");
        pit.moveTo(INITIAL_X - 5, INITIAL_Y - 5);
    }

    
    /**
     * Inicializa el arreglo de semillas con nuevos objetos Seed, estableciendo sus posiciones y tamaño.
     */
    private void initializeSeeds() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                seeds[row][col] = new Seed();
                int x = INITIAL_X + (col * SPACING);
                int y = INITIAL_Y + (row * SPACING);
                seeds[row][col].moveTo(x, y);
                seeds[row][col].changeSeedSize(SEED_SIZE);
            }
        }
    }
    
    /**
     * Agrega semillas al foso en posiciones específicas.
     * @param numSeeds Número de semillas a agregar.
     */
    public void putSeeds(int numSeeds) {
        int toAdd = Math.min(numSeeds, rows * cols - seedCount);
        int count = 0;
        for (int row = 0; row < rows && count < toAdd; row++) {
            for (int col = 0; col < cols && count < toAdd; col++) {
                if (!seeds[row][col].isVisible()) {
                    seeds[row][col].makeVisible();
                    count++;
                    seedCount++;
                }
            }
        }
    }
    
    /**
     * Elimina un número específico de semillas del foso.
     * @param numSeeds Número de semillas a eliminar.
     */
    public void removeSeeds(int numSeeds) {
        int toRemove = Math.min(numSeeds, seedCount);
        int count = 0;
        for (int row = rows - 1; row >= 0 && count < toRemove; row--) {
            for (int col = cols - 1; col >= 0 && count < toRemove; col--) {
                if (seeds[row][col].isVisible()) {
                    seeds[row][col].makeInvisible();
                    count++;
                    seedCount--;
                }
            }
        }
    }
    
    /**
     * Devuelve el número actual de semillas visibles en el foso.
     * @return Número de semillas visibles.
     */
    public int seeds() {
        return seedCount;
    }
    
    /**
     * Cambia los colores del foso y las semillas.
     * @param pitColor Color del foso.
     * @param seedsColor Color de las semillas.
     */
    public void changeColors(String pitColor, String seedsColor) {
        pit.changeColor(pitColor);
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                seeds[row][col].changeSeedColor(seedsColor);
            }
        }
    }
    
    /**
     * Mueve el foso a una nueva posición, ajustando el fondo y todas las semillas.
     * @param x Nueva coordenada x.
     * @param y Nueva coordenada y.
     */
    public void moveTo(int x, int y) {
        pit.moveTo(x - 5, y - 5);
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int newX = x + (col * SPACING);
                int newY = y + (row * SPACING);
                seeds[row][col].moveTo(newX, newY);
            }
        }
    }
    
    /**
     * Hace visible el foso (pero solo muestra las semillas existentes).
     */
    public void makeVisible() {
        pit.makeVisible();
        // Solo mostrar las semillas que han sido añadidas
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (row * cols + col < seedCount) {
                    seeds[row][col].makeVisible();
                }
            }
        }
    }
    
    /**
     * Hace invisible el foso y todas las semillas.
     */
    public void makeInvisible() {
        pit.makeInvisible();
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                seeds[row][col].makeInvisible();
            }
        }
    }
    
    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }
    
        public boolean areAllSeedsInvisible() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (seeds[row][col].isVisible()) {
                    return false; // Alguna semilla es visible
                }
            }
        }
        return true; // Todas las semillas son invisibles
    }

 
}
