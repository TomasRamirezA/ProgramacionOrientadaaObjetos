package domain;
import java.util.*;
import java.io.Serializable;

/**
 * Clase que representa una ciudad en la aplicacion.
 * La ciudad es una cuadrícula fija de (25) donde se colocan diferentes ítems.
 * @version 1.8
 * @actores Tomas Ramirez y Juan Pablo.
 */
public class City implements Serializable {
    private static final long serialVersionUID = 1L;
    static private int SIZE = 25;
    protected Item[][] locations;
    
    /**
     * Constructor de la ciudad, Inicializa la matriz cuadrada.
     */
    public City() {
        locations = new Item[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                locations[r][c] = null;
            }
        }
        someItems();
    }

    /**
     * Devuelve el tamaño de la ciudad.
     * @return El tamaño de la ciudad (25).
     */
    public int getSize() {
        return SIZE;
    }

    /**
     * Devuelve el ítem en la posición especificada.
     * @param r Fila de la posición.
     * @param c Columna de la posición.
     * @return El ítem en la posición (r, c), o "null" si es vacía.
     */
    public Item getItem(int r, int c) {
        return locations[r][c];
    }

    /**
     * Coloca un ítem en la posición especificada.
     * @param r Fila de la posición.
     * @param c Columna de la posición.
     * @param e El ítem que colocar.
     */
    public void setItem(int r, int c, Item e) {
        locations[r][c] = e;
    }

     /**
     * Coloca algunos ítems iniciales en la ciudad en posiciones específicas.
     * Incluye personas Schelling en patrones que ilustran diferentes estados según las reglas.
     */
    public void someItems() {
        Person adan = new Person(this, 10, 10);
        Person eva = new Person(this, 15, 15);
        Walker messner = new Walker(this, 11, 7);
        Walker kukuczka = new Walker(this, 15, 20);
        TrafficLight alarm = new TrafficLight();
        TrafficLight alert = new TrafficLight();
        setItem(1, 1, alarm);
        setItem(1, 15, alert);
        Building building = new Building(this, 6, 5);
        Assassin juan = new Assassin(this, 20, 20);
        Assassin thomas = new Assassin(this, 24, 0);
        new Schelling(this, 3, 3);
        new Schelling(this, 3, 4);
        new Schelling(this, 4, 3);
        new Schelling(this, 4, 4);
        new Schelling(this, 8, 8);
        new Schelling(this, 8, 9);
        new Person(this, 9, 8);
        new Person(this, 9, 9);
        new Schelling(this, 18, 18);
        new Person(this, 17, 17);
        new Person(this, 17, 18);
        new Person(this, 17, 19);
        new Person(this, 18, 17);
        new Person(this, 18, 19);
        new Schelling(this, 22, 5);
    }

    /**
     * Cuenta cuántos vecinos del mismo tipo tiene un ítem en la posición especificada.
     * @param r Fila de la posición.
     * @param c Columna de la posición.
     * @return El número de vecinos del mismo tipo.
     */
    public int neighborsEquals(int r, int c) {
        int num = 0;
        if (inLocations(r, c) && locations[r][c] != null) {
            for (int dr = -1; dr < 2; dr++) {
                for (int dc = -1; dc < 2; dc++) {
                    if ((dr != 0 || dc != 0) && inLocations(r + dr, c + dc) &&
                        (locations[r + dr][c + dc] != null) &&
                        (locations[r][c].getClass() == locations[r + dr][c + dc].getClass())) {
                        num++;
                    }
                }
            }
        }
        return num;
    }

    /**
     * Verifica si la posición especificada está vacía.
     * @param r Fila de la posición.
     * @param c Columna de la posición.
     * @return "true" si está vacía,"false" si no.
     */
    public boolean isEmpty(int r, int c) {
        return (inLocations(r, c) && locations[r][c] == null);
    }

    /**
     * Verifica si la posición especificada está dentro de los límites de la ciudad.
     * @param r Fila de la posición.
     * @param c Columna de la posición.
     * @return "true" si esta dentro de los límites, "false" si no.
     */
    protected boolean inLocations(int r, int c) {
        return ((0 <= r) && (r < SIZE) && (0 <= c) && (c < SIZE));
    }

        /**
     * Simula un paso de tiempo en la ciudad, cambiando el estado de las personas y semáforos.
     * Implementa el comportamiento de Schelling: primero todos deciden, luego todos actúan.
     */
    public void ticTac() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (locations[r][c] != null && locations[r][c] instanceof Person) {
                    Person person = (Person) locations[r][c];
                    person.decide();
                }
            }
        }
        Item[][] currentState = new Item[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                currentState[r][c] = locations[r][c];
            }
        }
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (currentState[r][c] != null) {
                    if (currentState[r][c] instanceof Schelling) {
                        Schelling Schelling = (Schelling) currentState[r][c];
                        Schelling.change();
                        Schelling.moveIfNeeded();
                    } else if (currentState[r][c] instanceof Person) {
                        Person person = (Person) currentState[r][c];
                        person.change();
                    } else if (currentState[r][c] instanceof TrafficLight) {
                        TrafficLight trafficLight = (TrafficLight) currentState[r][c];
                        trafficLight.change();
                    }
                }
            }
        }
    }
    
    /**
     * Elimina el ítem en la posición especificada.
     * @param r Fila de la posición.
     * @param c Columna de la posición.
     */
    public void removeItem(int r, int c) {
        if (inLocations(r, c)) {
            locations[r][c] = null;
        }
    }
    
    /**
     * Devuelve una lista de todas las personas en la ciudad.
     * @return Una lista de personas.
     */
    public List<Person> getPersons() {
        List<Person> persons = new ArrayList<>();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (locations[r][c] instanceof Person) {
                    persons.add((Person) locations[r][c]);
                }
            }
        }
        return persons;
    }
}