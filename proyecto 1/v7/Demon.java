/**
 * Clase destinada a presentar un demonio en el problema de Maxwell Demon es representado con un triangulo.
 * @version 1.6 (Juan Pablo Nieto y Tomas Ramirez)
 */
public class Demon {
    private Triangle shape;
    private int xPosition;
    private int yPosition;
    private Line baseLine;
    private final int width = 25;
    private final int height;
    private boolean isVisible;
    private int relativePosition;

    /**
     * Constructor del Demonio, un triángulo equilátero sobre una línea vertical.
     * @param baseLine Línea vertical para coloca el demonio.
     * @param d Posición relativa desde la base de la línea (0 = abajo, 100 = arriba).
     */
    public Demon(Line baseLine, int d) {
        this.baseLine = baseLine;
        this.isVisible = false;
        this.baseLine = baseLine;
        this.relativePosition = d;
        this.isVisible = false;
        if (baseLine.isHorizontal()) {
            throw new IllegalArgumentException("La línea debe ser vertical.");
        }
        this.height = (int) ((Math.sqrt(3) / 2) * width);
        this.xPosition = baseLine.getXStart();
        setPosition(d);
        shape = new Triangle(height, width, xPosition, yPosition, "darkred");
        shape.invertir();
    }

    /**
     * Hace visible al demonio en el tablero.
     */
    public void makeVisible() {
        if (!isVisible) {
            shape.makeVisible();
            isVisible = true;
        }
    }

    /**
     * Hace invisible al demonio en el tablero.
     */
    public void makeInvisible() {
        if (isVisible) {
            shape.makeInvisible();
            isVisible = false;
        }
    }

    /**
     * Mueve al demonio a una nueva posición en la línea vertical.
     * @param d Nueva posición relativa en la línea (0 = abajo, 100 = arriba).
     */
    public void moveTo(int d) {
        int prevY = yPosition;
        setPosition(d);
        shape.moveVertical(yPosition - prevY);
    }

    /**
     * Calcula y establece la posición del demonio.
     * @param d Posición relativa desde la base de la línea (0 = abajo, 100 = arriba).
     */
    private void setPosition(int d) {
        int yBase = baseLine.getYEnd();
        int maxD = Math.max(0, Math.min(d, 100));
        int newY = yBase - maxD * baseLine.getLength() / 100 - height;
        if (newY < baseLine.getYStart()) {
            newY = baseLine.getYStart();
        }
        this.yPosition = newY;
    }
    
    /**
     * Devuelve la posición actual del demonio en la línea central.
     * @return La coordenada del demonio.
     */
    public int getYPosition() {
        return yPosition;
    }

    /**
     * Retorna la posición relativa en la línea (0 = abajo, 100 = arriba).
     * @return La posición relativa usada al crear el demonio.
     */
    public int getRelativePosition() {
        return relativePosition;
    }
}
