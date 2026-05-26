package domain;

import java.awt.Color;
import java.io.Serializable;

/**
 * La clase Walker representa a un caminante en la ciudad.
 * @version 2.1
 * @actores Tomas Ramirez y Juan Pablo.
 */
public class Walker extends Person implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * Constructor del caminante.
     * @param city La ciudad.
     * @param row Fila inicial.
     * @param column Columna inicial.
     */
    public Walker(City city, int row, int column) {
        super(city, row, column);
        this.color = Color.GREEN;
        this.state = Agent.INDIFFERENT;
    }

    /**
     * Método de decisión del caminante.
     */
    @Override
    public void decide() {
        if (moveNorth()) {
            if (hasNeighborItem()) {
                state = Agent.HAPPY;
            } else {
                state = Agent.DISSATISFIED;
            }
        } else {
            state = Agent.DISSATISFIED;
        }
    }

    /**
     * Verifica si hay al menos un item diagonal
     * @return "true" si hay un ítem diagonal,"false" si no.
     */
    private boolean hasNeighborItem() {
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if ((dr != 0 || dc != 0) && city.inLocations(row + dr, column + dc)) {
                    if (city.getItem(row + dr, column + dc) != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Intenta moverse al norte. 
     * @return "true" si se mueve y false si no.
     */
    private boolean moveNorth() {
        int newRow = row - 1;
        if (city.inLocations(newRow, column) && city.isEmpty(newRow, column)) {
            city.setItem(newRow, column, this);
            city.setItem(row, column, null);
            row = newRow;
            return true;
        }
        return false;
    }

    /**
     * Devuelve la forma del caminante.
     * @return La forma es cuadrada.
     */
    @Override
    public int shape() {
        return Item.SQUARE;
    }
    
}