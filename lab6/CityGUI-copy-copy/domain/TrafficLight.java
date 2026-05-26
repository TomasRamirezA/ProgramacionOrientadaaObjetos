package domain;
import java.awt.Color;
import java.io.Serializable;

/**
 * La clase TrafficLight simula el funcionamiento de un semáforo dentro de una aplicacion.
 * @version 1.8
 * @actores Tomas Ramirez y Juan Pablo.
 */
public class TrafficLight implements Item, Serializable {
    private static final long serialVersionUID = 1L;
    private Color color;
    private int state;

    /**
     * Constructor de la clase TrafficLight
     */
    public TrafficLight() {
        this.color = Color.RED;
        this.state = 0;
    }

    /**
     * Método para tomar decisiones.
     */
    @Override
    public void decide(){
    }

    /**
     * Cambia el estado del semáforo al siguiente en la secuencia:
     * ROJO,AMARILLO,VERDE.
     */
    @Override
    public void change() {
        state = (state + 1) % 4;
        switch (state) {
            case 0:
                color = Color.RED;
                break;
            case 1:
                color = Color.YELLOW;
                break;
            case 2:
                color = Color.GREEN;
                break;
            case 3:
                color = Color.YELLOW;
                break;
        }
    }

    /**
     * Devuelve el color del semáforo.
     * @return El color del semáforo.
     */
    @Override
    public Color getColor() {
        return color;
    }

    /**
     * Devuelve la forma del semáforo.
     * @return La forma del semáforo.
     */
    @Override
    public int shape() {
        return Item.ROUND;
    }

    /**
     * Indica si el semáforo está activo.
     * @return true ya que siempre esta activo
     */
    @Override
    public boolean isActive() {
        return true;
    }

    /**
     * Indica si el semáforo es un agente.
     * @return false ya que no es un agente.
     */
    @Override
    public boolean isAgent() {
        return false;
    }
}