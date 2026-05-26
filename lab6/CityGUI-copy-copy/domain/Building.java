package domain;

import java.awt.Color;
import java.io.Serializable;

/**
 * La clase Building representa un edificio en una ciudad, implementa la interfaz Item.
 * @version 1.8
 * @actores Tomas Ramirez y Juan Pablo
 */
public class Building implements Item, Serializable {
    private static final long serialVersionUID = 1L;
    private Color color;
    private int row;
    private int column;

    /**
     * Constructor del edificio.
     * @param city   La ciudad donde se colocará el edificio.
     * @param row    Fila inicial del edificio.
     * @param column Columna inicial del edificio.
     */
    public Building(City city, int row, int column) {
        this.color = new Color(70, 70, 70);
        this.row = row;
        this.column = column;
        placeBuilding(city);
    }

    /**
     * Coloca el edificio en la ciudad, ocupando un área de 3x3 celdas.
     * @param city La ciudad donde se colocará el edificio.
     */
    private void placeBuilding(City city) {
        for (int r = row; r < row + 3; r++) {
            for (int c = column; c < column + 3; c++) {
                if (city.inLocations(r, c) && city.isEmpty(r, c)) {
                    city.setItem(r, c, this);
                } else {
                    throw new IllegalArgumentException("No se puede poner el edificio en (" + r + ", " + c + "). La celda está ocupada o fuera de los límites.");
                }
            }
        }
    }

    /**
     * Método para tomar decisiones.
     */
    @Override
    public void decide() {
    }

    /**
     * Método para realizar cambios.
     */
    @Override
    public void change() {
    }

    /**
     * Devuelve el color del edificio.
     * @return El color del edificio.
     */
    @Override
    public Color getColor() {
        return color;
    }

    /**
     * Devuelve la forma del edificio.
     * @return La que es cuadrada (Item.SQUARE).
     */
    @Override
    public int shape() {
        return Item.SQUARE;
    }

    /**
     * Indica si el edificio está activo.
     * @return Siempre true debido a que es activo.
     */
    @Override
    public boolean isActive() {
        return true;
    }

    /**
     * Indica si el edificio es un agente.
     * @return Siempre false no es un agente.
     */
    @Override
    public boolean isAgent() {
        return false;
    }

    /**
     * Verifica si una posición está dentro del área del edificio.
     * @param row Fila de la posición a verificar.
     * @param column Columna de la posición a verificar.
     * @return "true" si esta dentro del edificio, "false" si no.
     */
    public boolean isInsideBuilding(int row, int column) {
        return row >= this.row && row < this.row + 3 &&
               column >= this.column && column < this.column + 3;
    }
}