import java.awt.*;
import java.lang.Math;

/**
 * A triangle that can be manipulated and that draws itself on a canvas.
 * 
 * @author  Michael Kolling and David J. Barnes
 * @version 1.0  (15 July 2000) (Juan Pablo Nieto y Tomas Ramirez)
 */

public class Triangle{
    
    public static final int VERTICES=3;
    
    private int height;
    private int width;
    private int xPosition;
    private int yPosition;
    private String color;
    private boolean isVisible;
    private int a;

    /**
     * Crea un nuevo triángulo en la posición predeterminada con el 
     * color predeterminado.
     */
    public Triangle(){
        height = 30;
        width = 40;
        xPosition = 140;
        yPosition = 15;
        color = "green";
        isVisible = false;
    }
    
    /**
     * @parameter le ingresa los parametros basicos para nosotros les demos los valores
     * crea un triangulo con posiciones especificas
     */
    public Triangle(int altura,int ancho,int x,int y, String color){
        this.height = altura;
        this.width = ancho;
        this.xPosition = x;
        this.yPosition = y;
        this.color = color;
        this.isVisible = false;
    }
    
    /**
     * optiene el area del triangulo
     * @return el area del triangulo que esta en pantalla
     */
    public int area(){
        a=(width * height) /2;
        return a;
    }
    
    /**
     * Tranforma el triangulo dado en uno equilatero.
     */
    public void equilateral(){
        int area = area();
        double equi = Math.sqrt((4 *(area))/ Math.sqrt(3));
        erase();
        width = (int) Math.round(equi);
        height = (int) Math.round(equi * Math.sqrt(3)/2);
        draw();
    }
    
    /**
     * @parameter se le pasa un tiempo y una altura con el fin de que se hagan los calculos necesarios
     * reduce el tamaño del triangulo hasta un numero especifico hasta la altura minima
     */
    public void shrink(int times, int height){
        while (times-- > 0 && height > 10){
            erase();
            height = height/2;
            width = width / 2;
            draw();
        }
    }
    
    /**
     * invierte el triangulo verticalmente
     */
    public void invertir(){
        erase();
        yPosition = yPosition + height;
        height = -height;
        draw();
    }
    
    /**
     * hace que la figura sea visible.
     */
    public void makeVisible(){
        isVisible = true;
        draw();
    }
    
    /**
     * hace que la figura sea invisible
     */
    public void makeInvisible(){
        erase();
        isVisible = false;
    }
    
    /**
     * Mueva el triángulo 20 píxeles hacia la derecha.
     */
    public void moveRight(){
        moveHorizontal(20);
    }

    /**
     * Mueva el triángulo -20 píxeles hacia la izquierda.
     */
    public void moveLeft(){
        moveHorizontal(-20);
    }

    /**
     * Mueva el triángulo -20 píxeles hacia arriba.
     */
    public void moveUp(){
        moveVertical(-20);
    }

    /**
     * Mueva el triángulo 20 píxeles hacia abajo
     */
    public void moveDown(){
        moveVertical(20);
    }

    /**
     * mueve el triangulo horizontalmente
     * @parameter distancia deseada desplazada horizontalmente
     */
    public void moveHorizontal(int distance){
        erase();
        xPosition += distance;
        draw();
    }

    /**
     * mueve el triangulo verticalmente
     * @parameter mueve la distancia deseada verticalmente
     */
    public void moveVertical(int distance){
        erase();
        yPosition += distance;
        draw();
    }

    /**
     * mueve lentamente la figura horizontalmente
     * @paramer la distancia deseada
     */
    public void slowMoveHorizontal(int distance){
        int delta;
        if(distance < 0) {
            delta = -1;
            distance = -distance;
        } else {
            delta = 1;
        }
        for(int i = 0; i < distance; i++){
            xPosition += delta;
            draw();
        }
    }

    /**
     * mueve lentamente la figura verticalmente
     * @paramer la distancia deseada
     */
    public void slowMoveVertical(int distance){
        int delta;

        if(distance < 0) {
            delta = -1;
            distance = -distance;
        } else {
            delta = 1;
        }
        for(int i = 0; i < distance; i++){
            yPosition += delta;
            draw();
        }
    }

    /**
     * cambia el tamaño de la figura a uno nuevo
     * @param newHeight la nueva altura en pixeles >=0.
     * @param newWidht el nuevo anchor de la figura en pixeles >=0.
     */
    public void changeSize(int newHeight, int newWidth) {
        if(newHeight >=0 &&  newWidth >=0){
            erase();
            height = newHeight;
            width = newWidth;
            draw();
        }
    }
    
    /**
     * Cambiar el color de la figura
     * @param color the new color. Valid colors are "red", "yellow", "blue", "green",
     * "magenta" and "black".
     */
    public void changeColor(String newColor){
        color = newColor;
        draw();
    }

    /**
     * dibuje el triangulo con las especificaciones actuales
     */
    private void draw(){
        if(isVisible) {
            Canvas canvas = Canvas.getCanvas();
            int[] xpoints = { xPosition, xPosition + (width/2), xPosition - (width/2) };
            int[] ypoints = { yPosition, yPosition + height, yPosition + height };
            canvas.draw(this, color, new Polygon(xpoints, ypoints, 3));
            canvas.wait(10);
        }
    }

    /**
     * borra el triangulo de la pantalla
     */
    private void erase(){
        if(isVisible) {
            Canvas canvas = Canvas.getCanvas();
            canvas.erase(this);
        }
    }
}
