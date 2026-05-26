package domain;
import java.awt.Color;

/**
 * La interfaz Item define los métodos que deben implementar los elementos.
 * @version 1.1
 * @actores Tomas Ramirez y Juan Pablo.
 */
public interface Item {
    public static final int ROUND = 1;
    public static final int SQUARE = 2;

    /**
     * El elemento tome decisiones.
     */
    public abstract void decide();
  
    /**
    * Cambie su estado.
    */
    public default void change(){
    };
  
    /**
     * Devuelve la forma del elemento.
     * @return La forma cuadrada.
     */
    public default int shape(){
        return ROUND;
    }
  
    /**
     * Devuelve el color del elemento.
     * @return El color negro.
     */
    public default Color getColor(){
        return Color.black;
    };
  
    /**
     * Indica si el elemento está activo.
     * @return "true" siempre es activo.
     */
    public default boolean isActive(){
        return true;
    }
  
    /**
     * Indica si el elemento es un agente.
     *@return "true" siempre es un agente.
     */
    public default boolean isAgent(){
        return false;
    }    
}
