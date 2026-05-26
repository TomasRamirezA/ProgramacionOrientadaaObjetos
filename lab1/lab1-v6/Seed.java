
/**
 * Write a description of class Seed here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Seed
{
    private Circle semilla;
    private String color; // color de las semillas
    private int xPosition;
    private int yPosition;
    private boolean isVisible;

    /**
     * Constructor for objects of class Seed
     */
    public Seed()
    {
        semilla = new Circle();
        color = "green"; // Puedes cambiar el color por defecto
        xPosition = 50; // Posición inicial en x
        yPosition = 50; // Posición inicial en y
        isVisible = false; // Inicialmente no visible
    }
    
    /**
     * Cambia el tamaño de la semilla.
     * @param newSize el nuevo tamaño de la semilla en píxeles.
     */
    public void changeSeedSize(int newSize)
    {
        semilla.changeSize(newSize);
    }
    
    /**
     * Mueve la semilla a una nueva posición.
     * @param newX la nueva posición en x.
     * @param newY la nueva posición en y.
     */
    public void moveTo(int newX, int newY)
    {
        xPosition = newX;
        yPosition = newY;
        semilla.moveTo(newX, newY);
    }
    
    /**
     * Cambia el color de la semilla.
     * @param newColor el nuevo color de la semilla.
     */
    public void changeSeedColor(String newColor)
    {
        color = newColor;
        semilla.changeColor(newColor);
    }
    
    /**
     * Hace visible la semilla.
     */
    public void makeVisible()
    {
        isVisible = true;
        semilla.makeVisible();
    }
    
    /**
     * Hace invisible la semilla.
     */
    public void makeInvisible()
    {
        isVisible = false;
        semilla.makeInvisible();
    }
       
        /**
     * Verifica si la semilla está visible
     * @return true si la semilla está visible, false si no
     */
    public boolean isVisible() {
        return isVisible;
    }
    
}

