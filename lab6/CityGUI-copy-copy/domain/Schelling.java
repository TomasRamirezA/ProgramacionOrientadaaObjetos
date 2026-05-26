package domain;
import java.awt.Color;
import java.io.Serializable;

/**
 * La clase Schelling representa a una persona que sigue las reglas de Schelling.
 * @version 1.0
 */
public class Schelling extends Person implements Serializable {
    private static final long serialVersionUID = 1L;
    public boolean shouldMove;
    
    /**
     * Constructor de la clase Schelling que crea una persona de Schelling.
     * @param city La ciudad.
     * @param row Fila inicial.
     * @param column Columna inicial.
     */
    public Schelling(City city, int row, int column) {
        super(city, row, column);
        color = Color.yellow;
        shouldMove = false;
    }
    
    /**
     * Evalúa la vecindad y decide el estado de ánimo y si debe moverse.
     * - Indiferente si todos los vecinos son como ellos o no tienen vecinos.
     * - Insatisfecho si menos de 1/3 de los vecinos son como ellos.
     * - Satisfecho si más de 1/3 de los vecinos son como ellos y no todos son como ellos.
     */
    @Override
    public void decide() {
        int totalNeighbors = countNeighbors();
        int similarNeighbors = city.neighborsEquals(row, column);
        if (totalNeighbors == 0 || similarNeighbors == totalNeighbors) {
            state = Agent.INDIFFERENT;
            shouldMove = false;
        }
        else if (similarNeighbors < totalNeighbors / 3.0) {
            state = Agent.DISSATISFIED;
            shouldMove = true;
        }
        else {
            state = Agent.HAPPY;
            shouldMove = false;
        }
    }
    
    /**
     * Cuenta el número total de vecinos (de cualquier tipo).
     * @return El número total de vecinos.
     */
    public int countNeighbors() {
        int count = 0;
        for (int dr = -1; dr < 2; dr++) {
            for (int dc = -1; dc < 2; dc++) {
                if ((dr != 0 || dc != 0) && 
                    city.inLocations(row + dr, column + dc) &&
                    city.getItem(row + dr, column + dc) != null) {
                    count++;
                }
            }
        }
        return count;
    }
    
    /**
     * Mueve la persona solo si está insatisfecha y solo un paso en la cuadrícula.
     * Se mueve a una celda adyacente vacía aleatoria.
     */
    public void moveIfNeeded() {
        if (shouldMove) {
            int[][] directions = {
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1},           {0, 1},
                {1, -1},  {1, 0},  {1, 1}
            };
            shuffleArray(directions);
            for (int[] dir : directions) {
                int newRow = row + dir[0];
                int newCol = column + dir[1];
                if (city.inLocations(newRow, newCol) && city.isEmpty(newRow, newCol)) {
                    city.removeItem(row, column);
                    row = newRow;
                    column = newCol;
                    city.setItem(row, column, this);
                    break;
                }
            }
        }
    }
    
    /**
     * Mezcla un arreglo usando el algoritmo Fisher-Yates
     * @param array El arreglo a mezclar
     */
    private void shuffleArray(int[][] array) {
        for (int i = array.length - 1; i > 0; i--) {
            int index = (int) (Math.random() * (i + 1));
            int[] temp = array[index];
            array[index] = array[i];
            array[i] = temp;
        }
    }
}