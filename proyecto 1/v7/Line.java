import java.awt.*;

/**
 * Una línea que se puede dibujar en un Canvas con el problema en el problema de Maxwell Demon 
 * Puede ser horizontal o vertical.
 * @version 1.8 (Juan Pablo Nieto y Tomas Ramirez)
 */
public class Line {
    private int xStart;
    private int yStart;
    private int length;
    private boolean isHorizontal;
    private String color;
    private boolean isVisible;

    /**
     * Crea una nueva línea con valores por defecto.
     */
    public Line() {
        this.xStart = 50;
        this.yStart = 50;
        this.length = 100;
        this.isHorizontal = true;
        this.color = "black";
        this.isVisible = false;
    }

    /**
     * Hace visible la línea.
     */
    public void makeVisible() {
        isVisible = true;
        draw();
    }

    /**
     * Hace invisible la línea.
     */
    public void makeInvisible() {
        erase();
        isVisible = false;
    }

    /**
     * Cambia la longitud de la línea.
     * @param newLength la nueva longitud en píxeles.
     */
    public void changeLength(int newLength) {
        erase();
        this.length = newLength;
        draw();
    }

    /**
     * Cambia la orientación de la línea (horizontal o vertical).
     * @param horizontal "true" para horizontal, "false" para vertical.
     */
    public void setOrientation(boolean horizontal) {
        erase();
        this.isHorizontal = horizontal;
        draw();
    }

    /**
     * Cambia el color de la línea.
     * @param newColor el nuevo color en formato de texto.
     */
    public void changeColor(String newColor) {
        this.color = newColor;
        draw();
    }

    /**
     * Mueve la línea a una nueva posición.
     * @param newX nueva coordenada X.
     * @param newY nueva coordenada Y.
     */
    public void moveTo(int newX, int newY) {
        erase();
        this.xStart = newX;
        this.yStart = newY;
        draw();
    }

    /**
     * Dibuja la línea en el canvas.
     */
    private void draw() {
        if (isVisible) {
            Canvas canvas = Canvas.getCanvas();
            int thickness = 1;
            Shape lineShape;
            if (isHorizontal) {
                lineShape = new java.awt.Rectangle(xStart, yStart - thickness / 2, length, thickness);
            } else {
                lineShape = new java.awt.Rectangle(xStart - thickness / 2, yStart, thickness, length);
            }
            canvas.draw(this, color, lineShape);
            canvas.wait(10);
        }
    }

    /**
     * Borra la línea del canvas.
     */
    private void erase() {
        if (isVisible) {
            Canvas canvas = Canvas.getCanvas();
            canvas.erase(this);
        }
    }
    
        /**
     * Obtiene la coordenada X del inicio de la línea.
     * @return la coordenada X inicial
     */
    public int getXStart() {
        return xStart;
    }
    
    /**
     * Obtiene la coordenada Y del inicio de la línea.
     * @return la coordenada Y inicial
     */
    public int getYStart() {
        return yStart;
    }
    
    /**
     * Obtiene la longitud de la línea.
     * @return la longitud en píxeles
     */
    public int getLength() {
        return length;
    }
    
    /**
     * Verifica si la línea es horizontal.
     * @return true si es horizontal, false si es vertical
     */
    public boolean isHorizontal() {
        return isHorizontal;
    }
    
    /**
     * Obtiene la coordenada X del final de la línea.
     * @return la coordenada X final
     */
    public int getXEnd() {
        if (isHorizontal) {
            return xStart + length;
        } else {
            return xStart;
        }
    }
    
    /**
     * Obtiene la coordenada Y del final de la línea.
     * @return la coordenada Y final
     */
    public int getYEnd() {
        if (isHorizontal) {
            return yStart;
        } else {
            return yStart + length;
        }
    }
}
