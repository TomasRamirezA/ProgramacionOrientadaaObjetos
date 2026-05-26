import java.awt.*;
import java.util.ArrayList;

/**
 * Clase destina a crear una particula que se puede mover de forma automatica en el problema de Maxwell
 * representado como un pequeño circulo.
 * @version 2.5 (Juan Pablo Nieto y Tomas Ramirez)
 */
public class Particle {
    private static final int DEFAULT_DIAMETER = 10;
    private double positionX;
    private double positionY;
    private double velocityX;
    private double velocityY;
    private String color;
    private String baseColor;
    private int diameter;
    private boolean isVisible;
    private Circle circle;
    private ArrayList<Line> lines;
    
    /**
     * Constructor de la clase particula
     * @param posX La posición inicial en el eje X.
     * @param posY La posición inicial en el eje Y.
     * @param velX La velocidad inicial en el eje X.
     * @param velY La velocidad inicial en el eje Y.
     * @param color El color inicial de la partícula.
     * @param baseColor El color base de la partícula.
     */
    public Particle(double posX, double posY, double velX, double velY, String color, String baseColor) {
        this.positionX = posX;
        this.positionY = posY;
        this.velocityX = velX;
        this.velocityY = velY;
        this.color = color;
        this.baseColor = baseColor;
        this.diameter = DEFAULT_DIAMETER;
        this.isVisible = false;
        this.lines = new ArrayList<>();
        this.circle = new Circle();
        this.circle.changeSize(diameter);
        this.circle.changeColor(color);
        this.circle.moveTo((int) positionX, (int) positionY);
    }
    
    /**
     * Hace visible la partícula.
     */
    public void makeVisible() {
        this.isVisible = true;
        this.circle.makeVisible();
    }
    
    /**
     * Hace invisible la partícula.
     */
    public void makeInvisible() {
        this.isVisible = false;
        this.circle.makeInvisible();
    }
    
    /**
     * Agrega un límite para que la particula no salga.
     * @param line El límite a agregar.
     */
    public void addLimit(Line line) {
        lines.add(line);
    }
    
    /**
     * Verifica si la partícula colisiona con otra partícula.
     * @param other La otra partícula.
     * @return true si hay colisión, false en caso contrario.
     */
    private boolean collidesWith(Particle other) {
        double distance = Math.sqrt(Math.pow(this.positionX - other.positionX, 2) + 
                                    Math.pow(this.positionY - other.positionY, 2));
        return distance <= this.diameter / 2 + other.diameter / 2;
    }
    
    /**
     * Maneja la colisión con otra partícula intercambiando velocidades.
     * @param other La otra partícula.
     */
    private void handleCollisionWith(Particle other) {
        double tempVelX = this.velocityX;
        double tempVelY = this.velocityY;
        this.velocityX = other.velocityX;
        this.velocityY = other.velocityY;
        other.velocityX = tempVelX;
        other.velocityY = tempVelY;
    }
    
    /**
     * Maneja las colisiones con los límites.
     */
    private void handleCollisions() {
        for (Line line : lines) {
            if (Math.abs(positionY - line.getYStart()) < diameter / 2 + 5) {
                velocityY = -velocityY;
            }
            if (Math.abs(positionX - line.getXStart()) < diameter / 2 + 5) {
                velocityX = -velocityX;
            }
        }
    }
    
    /**
     * Hace que la partícula y maneja las colisiones con otras partículas y límites.
     * @param particles La lista de partículas en la simulación.
     */
    public void move(ArrayList<Particle> particles) {
        for (Particle other : particles) {
            if (this != other && collidesWith(other)) {
                handleCollisionWith(other);
            }
        }
        handleCollisions();
        positionX += velocityX;
        positionY += velocityY;
        if (isVisible) {
            circle.moveTo((int) positionX, (int) positionY);
        }
    }
    
    /**
     * Mueve la partícula un número determinado de pasos.
     * @param steps El número de pasos a mover.
     * @param particles La lista de partículas en la simulación.
     */
    public void moveSteps(int steps, ArrayList<Particle> particles) {
        for (int i = 0; i < steps; i++) {
            move(particles);
            Canvas.getCanvas().wait(10);
        }
    }
    
    /**
     * Cambia el color de la partícula.
     * @param newColor El nuevo color de la partícula.
     */
    public void changeColor(String newColor) {
        this.color = newColor;
        if (isVisible) {
            circle.changeColor(newColor);
        }
    }
    
    /**
     * Cambia la velocidad de la partícula.
     * @param newVelX La nueva velocidad en el eje X.
     * @param newVelY La nueva velocidad en el eje Y.
     */
    public void changeSpeed(double newVelX, double newVelY) {
        this.velocityX = newVelX;
        this.velocityY = newVelY;
    }
    
    /**
     * Obtiene la posición X de la partícula.
     * @return La posición X.
     */
    public double getPositionX(){
        return positionX;
    }
    
    /**
     * Obtiene la posición Y de la partícula.
     * @return La posición Y.
     */
    public double getPositionY(){
        return positionY;
    }
    
    /**
     * Obtiene la velocidad en el eje X de la partícula.
     * @return La velocidad en el eje X.
     */
    public double getVelocityX(){
        return velocityX;
    }
    
    /**
     * Obtiene la velocidad en el eje Y de la partícula.
     * @return La velocidad en el eje Y.
     */
    public double getVelocityY(){
        return velocityY;
    }
    
    /**
     * Obtiene el color de la partícula.
     * @return El color de la partícula.
     */
    public String getColor(){
        return color;
    }
    
    /**
     * Obtiene el color base de la partícula.
     * @return El color base de la partícula.
     */
    public String getBaseColor(){
        return baseColor;
    }
    
    /**
     * Establece la nueva posición de la partícula.
     * @param x La nueva posición en el eje X.
     * @param y La nueva posición en el eje Y.
     */
    public void setPosition(double x, double y) {
        this.positionX = x;
        this.positionY = y;
        if (isVisible) {
            circle.moveTo((int) x, (int) y);
        }
    }
    
    /**
     * Verifica si la partícula está en una cámara específica.
     * @param isLeftCamera Indica si es la cámara izquierda.
     * @param centerX La posición central de la cámara.
     * @return true si la partícula está en la cámara, false en caso contrario.
     */
    public boolean isInCamera(boolean isLeftCamera, double centerX) {
        return isLeftCamera ? positionX < centerX : positionX > centerX;
    }
}
