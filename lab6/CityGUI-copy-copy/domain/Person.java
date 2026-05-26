package domain;
import java.awt.Color;
import java.io.Serializable;

/**
 * La clase Person representa a una persona en la ciudad.
 * @version 2.5
 * @actores Tomas Ramirez y Juan Pablo.
 */
public class Person extends Agent implements Item, Serializable {
    private static final long serialVersionUID = 1L;
    protected City city;
    protected int row,column;    
    protected Color color;
    
    /**Constructor de la clase persona que crea una persona instanciandola.
     * @param city La ciudad.
     * @param row Fila inicial.
     * @param column Columna inicial.
     */
    public Person(City city,int row, int column){
        this.city=city;
        this.row=row;
        this.column=column;
        this.city.setItem(row,column,(Item)this);    
        color=Color.blue;
    }

    /**
     * Retorna la fila.
     * @return la fila.
     */
    public final int getRow(){
        return row;
    }

    /**
     * Retorna la columna.
     * @return la columna.
     */
    public final int getColumn(){
        return column;
    }

    /**
     * Retorna el color de la persona.
     * @return color actual.
     */
    public final Color getColor(){
        return color;
    }

    /**
     * Decisiones para el estado de animo de la persona.
     */
    public void decide(){
        state=(getSteps() % 3 == 0 ? Agent.HAPPY: (getSteps() % 3 == 1 ? Agent.INDIFFERENT: Agent.DISSATISFIED));
    }

    /**
     * Cambiar su estado actual.
     */
    public  void change(){
        step();
    }

    /**
     * Indica si la persona está activa.
     * @return Siempre devuelve "true".
     */
    @Override
    public boolean isActive() {
        return true;
    }

}