import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JOptionPane;
import java.util.Collections;
import java.util.Comparator;

/**
 * MaxwellContainer Clase centrada en manejar los objetos en conjunto para representar un problema de la maraton denominado el Maxwell Demon
 * También maneja la adición y eliminación de objetos para su participacion en la simulacion del problema.
 * @version 3.5 (Juan Pablo Nieto y Tomas Ramirez)
 */
public class MaxwellContainer {
    private int width;
    private int height;
    private Canvas canvas;
    private List<Line> lines;
    private List<Particle> particles;
    private List<Demon> demons;
    private List<Hole> holes;

    /**
     * Constructor que inicializa el MaxwellContainer con un tamaño personalizado.
     * @param width  Ancho del tablero.
     * @param height Alto del tablero.
     */
    public MaxwellContainer(int width, int height) {
        this.width = width;
        this.height = height;
        this.canvas = Canvas.getCanvas();
        this.lines = new ArrayList<>();
        this.particles = new ArrayList<>();
        this.demons = new ArrayList<>();
        this.holes = new ArrayList<>();
        canvas.resizeCanvas(width + 20, height + 20);
        draw();
    }

    /**
     * Constructor alternativo para inicializar el MaxwellContainer con configuración personalizada.
     * @param h Alto del contenedor.
     * @param w Ancho del contenedor.
     * @param d Número de demonios a agregar.
     * @param b Número de agujeros negros a agregar.
     * @param r Límite de absorción para los agujeros negros.
     * @param particles Número de partículas a agregar.
     */
    public MaxwellContainer(int h, int w, int d, int b, int r, int particles) {
        this.width = w;
        this.height = h;
        this.canvas = Canvas.getCanvas();
        this.lines = new ArrayList<>();
        this.particles = new ArrayList<>();
        this.demons = new ArrayList<>();
        this.holes = new ArrayList<>();
        canvas.resizeCanvas(width + 20, height + 20);
        draw();
        addParticles(particles);
        Random random = new Random();
        for (int i = 0; i < d; i++) {
            int position = random.nextInt(101);
            addDemon(position);
        }
        for (int i = 0; i < b; i++) {
            addHole(r);
        }
    }

    /**
     * Dibuja el tablero con bordes y una línea central vertical.
     */
    private void draw() {
        int centerX = (width / 2) + 10;
        int startX = 10;
        int startY = 10;
        int offset = 5;
        for (int i = 0; i < 2; i++) {
            Line centerLine = new Line();
            centerLine.moveTo(centerX + (i * offset), startY);
            centerLine.changeLength(height);
            centerLine.setOrientation(false);
            centerLine.makeVisible();
            lines.add(centerLine);
        }
        for (int i = 0; i < 2; i++) {
            Line topBorder = new Line();
            topBorder.moveTo(startX, startY + (i * offset));
            topBorder.changeLength(width);
            topBorder.setOrientation(true);
            topBorder.makeVisible();
            lines.add(topBorder);
        }
        for (int i = 0; i < 2; i++) {
            Line bottomBorder = new Line();
            bottomBorder.moveTo(startX, height + startY + (i * offset));
            bottomBorder.changeLength(width);
            bottomBorder.setOrientation(true);
            bottomBorder.makeVisible();
            lines.add(bottomBorder);
        }
        for (int i = 0; i < 2; i++) {
            Line leftBorder = new Line();
            leftBorder.moveTo(startX + (i * offset), startY);
            leftBorder.changeLength(height);
            leftBorder.setOrientation(false);
            leftBorder.makeVisible();
            lines.add(leftBorder);
        }
        for (int i = 0; i < 2; i++) {
            Line rightBorder = new Line();
            rightBorder.moveTo(width + startX + (i * offset), startY);
            rightBorder.changeLength(height);
            rightBorder.setOrientation(false);
            rightBorder.makeVisible();
            lines.add(rightBorder);
        }
    }

    /**
     * Añade una cantidad específica de partículas en posiciones aleatorias.
     * @param count Número de partículas a agregar.
     */
    public void addParticles(int count) {
        Random random = new Random();
        int margin = 10;
        int particleSize = 10;
        int maxX = width / 2 - margin - particleSize;
        int maxY = height - margin - particleSize;
        for (int i = 0; i < count; i++) {
            int x, y;
            boolean validPosition;
            do {
                boolean leftSide = random.nextBoolean();
                x = leftSide ? random.nextInt(maxX) + margin
                             : random.nextInt(maxX) + (width / 2) + margin;
                y = random.nextInt(maxY) + margin;
                validPosition = true;
                for (Particle other : particles) {
                    if (Math.abs(other.getPositionX() - x) < particleSize &&
                        Math.abs(other.getPositionY() - y) < particleSize) {
                        validPosition = false;
                        break;
                    }
                }
            } while (!validPosition);
            Particle p = new Particle(x, y, 0, 0, "red", "red");
            p.makeVisible();
            particles.add(p);
        }
    }

    /**
     * Elimina una cantidad específica de partículas al azar.
     * @param count Número de partículas a eliminar.
     */
    public void deleteParticles(int count) {
        if (particles.isEmpty()) {
            System.out.println("No hay partículas para eliminar.");
            return;
        }
        Random random = new Random();
        int removed = 0;
        while (removed < count && !particles.isEmpty()) {
            int index = random.nextInt(particles.size());
            Particle p = particles.remove(index);
            p.makeInvisible();
            removed++;
        }
    }

    /**
     * Devuelve la lista de partículas.
     * @return Lista de partículas.
     */
    public List<Particle> getParticles() {
        return particles;
    }
    
    /**
     * Añade un demonio en la línea central del contenedor en una posición específica.
     * @param d Posición relativa en la línea (0 = abajo, 100 = arriba).
     */
    public void addDemon(int d) {
        if (lines.isEmpty()) {
            return;
        }
        Line centerLine = lines.get(0);
        Demon newDemon = new Demon(centerLine, d);
        for (Demon demon : demons) {
            if (demon.getRelativePosition() == d) {
                return;
            }
        }
        demons.add(newDemon);
        newDemon.makeVisible();
    }
    
    /**
     * Elimina un demonio basado en su posición relativa d.
     * @param d Posición relativa (0 = abajo, 100 = arriba) en la que se quiere eliminar un demonio.
     */
    public void deleteDemon(int d) {
        if (demons.isEmpty()) {
            return;
        }
        Demon toRemove = null;
        for (Demon demon : demons) {
            if (demon.getRelativePosition() == d) {
                toRemove = demon;
                break;
            }
        }
        if (toRemove != null) {
            toRemove.makeInvisible();
            demons.remove(toRemove);
        } else {
            JOptionPane.showMessageDialog(null, "No hay demonios en la posición " + d);
        }
    }

    /**
     * Añade un agujero negro en una posición aleatoria dentro del contenedor,
     * asegurándose de que no se coloque encima de una partícula existente.
     * @param absorptionLimit Número máximo de partículas que el agujero puede absorber.
     */
    public void addHole(int absorptionLimit) {
        Random random = new Random();
        int margin = 10;
        int holeSize = 20;
        int maxX = width - margin - holeSize;
        int maxY = height - margin - holeSize;
        double x, y;
        boolean validPosition;
        do {
            x = random.nextInt(maxX) + margin;
            y = random.nextInt(maxY) + margin;
            validPosition = true;
            for (Particle p : particles) {
                double distance = Math.sqrt(Math.pow(p.getPositionX() - x, 2) + Math.pow(p.getPositionY() - y, 2));
                if (distance <= holeSize) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition);
        Hole h = new Hole(x, y, absorptionLimit);
        h.makeVisible();
        holes.add(h);
    }

    /**
     * Inicia la simulación del problema del Demonio de Maxwell.
     * Durante la operación, las partículas se mueven, interactúan con las paredes y son absorbidas por los agujeros negros.
     * @param timeRange El número de iteraciones que durará el programa.
     */
    public void start(int timeRange) {
        final double FIXED_VELOCITY_X = 6.0;
        final double FIXED_VELOCITY_Y = 6.0;
        for (Particle p : particles) {
            p.changeSpeed(FIXED_VELOCITY_X, FIXED_VELOCITY_Y);
            for (Line wall : lines) {
                p.addLimit(wall);
            }
        }
        long startTime = System.nanoTime();
        for (int i = 0; i < timeRange; i++) {
            long iterationStart = System.nanoTime();
            for (Particle p : particles) {
                p.moveSteps(1, new ArrayList<>(particles));
            }
            ArrayList<Particle> remainingParticles = new ArrayList<>(particles);
            for (Hole hole : holes) {
                hole.absorbParticles(remainingParticles);
            }
            particles = remainingParticles;
            long iterationEnd = System.nanoTime();
            long elapsedTime = (iterationEnd - iterationStart) / 1_000_000;
            long waitTime = Math.max(20 - elapsedTime, 5);
            Canvas.getCanvas().wait((int) waitTime);
        }
        long totalTime = (System.nanoTime() - startTime) / 1_000_000;
        System.out.println("Tiempo total de simulación: " + totalTime + "ms");
    }
    
    /**
     * Verifica si todas las partículas han sido eliminadas, es decir, si se alcanzó el objetivo.
     * @return true si no hay partículas restantes, false en caso contrario.
     */
    public boolean isGoal() {
        return particles.isEmpty();
    }
    
    /**
     * Retorna las posiciones de los demonios ordenadas de menor a mayor.
     */
    public List<Integer> demon() {
        List<Integer> positions = new ArrayList<>();
        for (Demon d : demons) {
            positions.add(d.getRelativePosition());
        }
        Collections.sort(positions);
        return positions;
    }
    
    /**
     * Obtiene información sobre las partículas presentes en el contenedor.
     * @return Una ArrayList ordenada de arreglo que contienen contiene la posición (x, y) 
     * y la velocidad (vx, vy) de una partícula.
     */
    public ArrayList<double[]> particle() {
        ArrayList<double[]> data = new ArrayList<>();
        for (Particle p : particles) {
            data.add(new double[]{p.getPositionX(), p.getPositionY(), p.getVelocityX(), p.getVelocityY()});
        }
        data.sort(Comparator.comparingDouble(arr -> arr[0]));
        return data;
    }

    /**
     * Obtiene información sobre los agujeros negros presentes en el contenedor.
     * @return Una List ordenada de arreglo que contiene la posición (x, y) 
     * y la capacidad de absorción restante de un agujero negro.
     */
    public List<double[]> hole() {
        List<double[]> data = new ArrayList<>();
        for (Hole h : holes) {
            data.add(new double[]{h.getPositionX(), h.getPositionY(), h.getAbsorptionLimit() - h.getAbsorbedCount()});
        }
        data.sort((a, b) -> Double.compare(a[0], b[0]));
        return data;
    }

    /**
     * Hace invisible los objetos del tablero.
     */
    public void makeVisible() {
        for (Line line : lines) {
            line.makeVisible();
        }
        for (Particle particle : particles) {
            particle.makeVisible();
        }
        for (Demon demon : demons) {
            demon.makeVisible();
        }
        for (Hole hole : holes) {
            hole.makeVisible();
        }
    }
    
    /**
     * Hace invisible los objetos del tablero.
     */
    public void makeInvisible() {
        for (Line line : lines) {
            line.makeInvisible();
        }
        for (Particle particle : particles) {
            particle.makeInvisible();
        }
        for (Demon demon : demons) {
            demon.makeInvisible();
        }
        for (Hole hole : holes) {
            hole.makeInvisible();
        }
    }
    
    /**
     * Termina la simulación eliminando todas las partículas, demonios y agujeros.
     */
    public void finish() {
        for (Particle p : particles) {
            p.makeInvisible();
        }
        particles.clear();
        for (Demon d : demons) {
            d.makeInvisible();
        }
        demons.clear();
        for (Hole h : holes) {
            h.makeInvisible();
        }
        holes.clear();
    }
    
    /**
     * Verifica si la simulación está en un estado válido.
     * El estado es válido si todas las partículas están dentro de los límites definidos.
     * @return true si todas las partículas están dentro del área válida, false si alguna está fuera.
     */
    public boolean ok() {
        for (Particle p : particles) {
            if (p.getPositionX() < 0 || p.getPositionY() < 0) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Consulta la información del contenedor.
     */
    public String consult() {
        return "Contenedor: " + width + "x" + height + ", Líneas: " + lines.size() +
               ", Partículas: " + particles.size() + ", Demonios: " + demons.size() +
               ", Agujeros Negros: " + holes.size();
    }
}