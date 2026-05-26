package domain;
import java.awt.Color;

/**
 * La clase Agent representa un agente en la ciudad.
 * @version 1.6
 * @actores Tomas Ramirez y Juan Pablo.
 */
public abstract class Agent{
    
    public final static char HAPPY='h', INDIFFERENT='i', DISSATISFIED='d';
    protected char state;
    private int steps;

    /**
     * Constructor de la clase agent con estados predeterminados
     */
    public Agent(){
        state=DISSATISFIED;
        steps=0;
    }

    /**
     * Incrementa el contador de pasos del agente.
     */
    protected void step(){
        steps++;
    }    
    
    /**
     * Devuelve el número de pasos del agente.
     * @return El número de pasos.
     */
    public final int getSteps(){
        return steps;
    }    

    /**
     * Indica si el objeto es un agente.
     * @return Siempre es true.
     */
    public final boolean isAgent(){
        return true;
    }  
    
    /**
     * Indica si el agente está feliz.
     * @return "true" si está feliz,"false" si no.
     */
    public final boolean isHappy(){
        return (state == Agent.HAPPY) ;
    }
    
    /**
     * Indica si el agente está indiferente.
     * @return "true" si es indiferente,"false" si no.
     */
    public final boolean isIndifferent(){
        return (state == Agent.INDIFFERENT) ;
    }
    
    /**
     * Indica el estado del agente.
     * @return "true"si es insatisfecho,"false" si no.
     */
    public final boolean isDissatisfied(){
        return (state == Agent.DISSATISFIED) ;
    }
    /**
     * Devuelve el estado actual del agente.
     * @return El estado como carácter ('h', 'i', 'd').
     */
    public final char getState() {
        return state;
    }
}
