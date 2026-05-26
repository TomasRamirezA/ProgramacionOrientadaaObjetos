import java.util.ArrayList;

/**
 * Clase destinada a representar un agujero en el problema de Maxwell Demon, representado con un circulo.
 * El agujero tiene una posición, un límite de absorción y puede absorber partículas.
 * @version 2.9 (Juan Pablo Nieto y Tomas Ramirez)
 */
public class Hole {
    private int absorptionLimit;
    private int absorbedCount;
    private double positionX;
    private double positionY;
    private Circle circle;
    private boolean isActive;
    
    /**
     * Constructor de la clase Hole.
     * @param posX Posición X inicial del agujero.
     * @param posY Posición Y inicial del agujero.
     * @param absorptionLimit Límite máximo de partículas que el agujero absorber.
     */
    public Hole(double posX, double posY, int absorptionLimit) {
        this.positionX = posX;
        this.positionY = posY;
        this.absorptionLimit = absorptionLimit;
        this.absorbedCount = 0;
        this.isActive = true;
        this.circle = new Circle();
        this.circle.changeSize(20);
        this.circle.changeColor("black");
        this.circle.moveTo((int) positionX, (int) positionY);
    }
    
    /**
     * Hace visible el agujero en el tablero.
     */
    public void makeVisible() {
        if (isActive) {
            this.circle.makeVisible();
        }
    }
    
    /**
     * Hace visible el agujero en el tablero.
     */
    public void makeInvisible() {
        this.circle.makeInvisible();
        this.isActive = false;
    }
    
    /**
     * Mueve el agujero a una nueva posición.
     * @param newX Nueva posición X del agujero.
     * @param newY Nueva posición Y del agujero.
     */
    public void moveTo(double newX, double newY) {
        if (isActive) {
            this.positionX = newX;
            this.positionY = newY;
            this.circle.moveTo((int) newX, (int) newY);
        }
    }
    
    /**
     * Intenta absorber una partícula.
     * @param particle Partícula a intentar absorber.
     * @return true si la partícula fue absorbida, false si no.
     */
    public boolean absorb(Particle particle) {
        if (isActive && absorbedCount < absorptionLimit) {
            double distance = Math.sqrt(Math.pow(this.positionX - particle.getPositionX(), 2) +
                                        Math.pow(this.positionY - particle.getPositionY(), 2));
            if (distance <= this.circle.getDiameter() / 2) {
                absorbedCount++;
                particle.makeInvisible();
                if (absorbedCount >= absorptionLimit) {
                    makeInvisible();
                }
                return true;
            }
        }
        return false;
    }
    
    /**
     * Intenta absorber todas las partículas de una lista.
     * @param particles Lista de partículas a intentar absorber.
     */
    public void absorbParticles(ArrayList<Particle> particles) {
        if (isActive) {
            particles.removeIf(this::absorb);
        }
    }
    
    /**
     * Obtiene la cantidad de partículas absorbidas por el agujero.
     * @return Cantidad de partículas absorbidas.
     */
    public int getAbsorbedCount() {
        return absorbedCount;
    }
    
    /**
     * Obtiene el límite máximo de partículas que puede absorber.
     * @return Límite de absorción.
     */
    public int getAbsorptionLimit() {
        return absorptionLimit;
    }
    
    /**
     * Obtiene la cantidad de partículas que aún puede absorber.
     * @return Cantidad de partículas restantes que puede absorber.
     */
    public int getRemainingParticles() {
        return absorptionLimit - absorbedCount;
    }
    
    /**
     * Obtiene la posición X del agujero.
     * @return Posición X.
     */
    public double getPositionX() {
        return positionX;
    }
    
    /**
     * Obtiene la posición Y del agujero.
     * @return Posición Y.
     */
    public double getPositionY() {
        return positionY;
    }
}
