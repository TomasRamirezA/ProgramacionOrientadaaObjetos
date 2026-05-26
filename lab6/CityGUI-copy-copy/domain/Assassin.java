package domain;
import java.awt.Color;
import java.util.*;

/**
 * La clase Assassin representa un asesino en la ciudad.
 * @version 1.9
 * @actores Tomas Ramirez y Juan Pablo.
 */
public class Assassin extends Person {
    private boolean finishedHunting;
    private Person currentTarget;
    private Set<Person> checkedPersons;
    private boolean movedThisTurn;
    private List<int[]> currentPath;
    private int pathIndex;
    private int stuckCounter;
    
    /**
     * Constructor del asesino
     * @param city La ciudad para instanciarlo.
     * @param row Fila inicial del asesino.
     * @param column Columna inicial del asesino.
     */
    public Assassin(City city, int row, int column) {
        super(city, row, column);
        this.color = Color.BLACK;
        this.finishedHunting = false;
        this.currentTarget = null;
        this.checkedPersons = new HashSet<>();
        this.movedThisTurn = false;
        this.currentPath = null;
        this.pathIndex = 0;
        this.stuckCounter = 0;
    }
    
    /**
     * Método de decisión del asesino.
     */
    @Override
    public void decide() {
        if (finishedHunting) {
            state = Agent.HAPPY;
            return;
        }
        if (movedThisTurn) {
            movedThisTurn = false;
            return;
        }
        if (currentTarget == null || checkedPersons.contains(currentTarget)) {
            findNextClosestPerson();
            currentPath = null;
            pathIndex = 0;
            stuckCounter = 0;
        }
        if (currentTarget == null) {
            convertToNormalPerson();
            return;
        }
        if (isAdjacentTo(currentTarget)) {
            checkAndEliminatePerson(currentTarget);
        } else {
            if (stuckCounter >= 3) {
                currentPath = null;
                pathIndex = 0;
                stuckCounter = 0;
            }
            if (currentPath == null || pathIndex >= currentPath.size()) {
                calculatePathToTarget();
            }
            if (currentPath != null && !currentPath.isEmpty()) {
                boolean moved = followPath();
                if (!moved) {
                    stuckCounter++;
                    if (stuckCounter >= 2) {
                        moveRandomly();
                    }
                } else {
                    stuckCounter = 0;
                }
            } else {
                moveRandomly();
            }
        }
        movedThisTurn = true;
    }
    
    /**
     * Busca a la persona más cercana.
     */
    private void findNextClosestPerson() {
        List<Person> persons = city.getPersons();
        Person closestPerson = null;
        double minDistance = Double.MAX_VALUE;
        for (Person person : persons) {
            if (person != this && !checkedPersons.contains(person)) {
                double distance = calculateDistance(person);
                if (distance < minDistance) {
                    minDistance = distance;
                    closestPerson = person;
                }
            }
        }
        currentTarget = closestPerson;
    }
    
    /**
     * Calcula la distancia entre el asesino y una persona.
     * @param person La persona para su distancia.
     * @return La distancia entre el asesino y la persona.
     */
    private double calculateDistance(Person person) {
        int dx = person.getRow() - row;
        int dy = person.getColumn() - column;
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    /**
     * Verifica si el asesino está diagonal a una persona.
     * @param person La persona.
     * @return "true" si el asesino está diagonal a la persona,"false" si no.
     */
    private boolean isAdjacentTo(Person person) {
        int dx = Math.abs(person.getRow() - row);
        int dy = Math.abs(person.getColumn() - column);
        return dx <= 1 && dy <= 1 && !(dx == 0 && dy == 0);
    }
    
    /**
     * Verifica y elimina a la persona si está feliz.
     * @param person La persona a verificar y eliminar.
     */
    private void checkAndEliminatePerson(Person person) {
        checkedPersons.add(person);
        if ((person instanceof Walker && person.isHappy()) || (!(person instanceof Walker) && person.isHappy())) {
            city.removeItem(person.getRow(), person.getColumn());
        }
        currentTarget = null;
    }
    
    /**
     * Calcula un camino hacia el objetivo utilizando el algoritmo A*
     */
    private void calculatePathToTarget() {
        if (currentTarget == null) return;
        int targetRow = currentTarget.getRow();
        int targetColumn = currentTarget.getColumn();
        PriorityQueue<Node> openSet = new PriorityQueue<>();
        Set<String> closedSet = new HashSet<>();
        Map<String, Node> allNodes = new HashMap<>();
        Node startNode = new Node(row, column, 0, calculateManhattanDistance(row, column, targetRow, targetColumn));
        openSet.add(startNode);
        allNodes.put(row + "," + column, startNode);
        while (!openSet.isEmpty()) {
            Node current = openSet.poll();
            if (isAdjacent(current.row, current.col, targetRow, targetColumn)) {
                constructPath(current, allNodes);
                return;
            }
            String key = current.row + "," + current.col;
            closedSet.add(key);
            int[][] directions = {
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1}, {0, 1},
                {1, -1}, {1, 0}, {1, 1}
            };
            for (int[] dir : directions) {
                int newRow = current.row + dir[0];
                int newCol = current.col + dir[1];
                if (!city.inLocations(newRow, newCol) || 
                    (!city.isEmpty(newRow, newCol) && 
                     !(newRow == targetRow && newCol == targetColumn))) {
                    continue;
                }
                String newKey = newRow + "," + newCol;
                if (closedSet.contains(newKey)) {
                    continue;
                }
                double cost = current.g + (dir[0] != 0 && dir[1] != 0 ? 1.414 : 1.0);
                double heuristic = calculateManhattanDistance(newRow, newCol, targetRow, targetColumn);
                Node neighbor = allNodes.get(newKey);
                if (neighbor == null) {
                    neighbor = new Node(newRow, newCol, cost, heuristic);
                    neighbor.parent = current;
                    allNodes.put(newKey, neighbor);
                    openSet.add(neighbor);
                } else if (cost < neighbor.g) {
                    neighbor.g = cost;
                    neighbor.f = cost + neighbor.h;
                    neighbor.parent = current;
                    openSet.remove(neighbor);
                    openSet.add(neighbor);
                }
            }
        }
        currentPath = null;
    }
    
    /**
     * Construye el camino desde el nodo final hasta el inicial.
     */
    private void constructPath(Node endNode, Map<String, Node> allNodes) {
        List<int[]> path = new ArrayList<>();
        Node current = endNode;
        while (current != null && current.parent != null) {
            path.add(new int[]{current.row, current.col});
            current = current.parent;
        }
        Collections.reverse(path);
        currentPath = path;
        pathIndex = 0;
    }
    
    /**
     * Verifica si dos posiciones son adyacentes.
     */
    private boolean isAdjacent(int r1, int c1, int r2, int c2) {
        int dr = Math.abs(r1 - r2);
        int dc = Math.abs(c1 - c2);
        return dr <= 1 && dc <= 1 && !(dr == 0 && dc == 0);
    }
    
    /**
     * Calcula la distancia Manhattan entre dos puntos.
     */
    private double calculateManhattanDistance(int r1, int c1, int r2, int c2) {
        return Math.abs(r1 - r2) + Math.abs(c1 - c2);
    }
    
    /**
     * Sigue el camino calculado hacia el objetivo.
     * @return true si se movió, false si no pudo moverse
     */
    private boolean followPath() {
        if (currentPath == null || pathIndex >= currentPath.size()) {
            return false;
        }
        int[] nextPos = currentPath.get(pathIndex);
        int newRow = nextPos[0];
        int newColumn = nextPos[1];
        if (city.inLocations(newRow, newColumn) && city.isEmpty(newRow, newColumn)) {
            moveToPosition(newRow, newColumn);
            pathIndex++;
            return true;
        } else {
            currentPath = null;
            return false;
        }
    }
    
    /**
     * Intenta moverse en una dirección aleatoria para evitar bloqueos.
     */
    private boolean moveRandomly() {
        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1}, {0, 1},
            {1, -1}, {1, 0}, {1, 1}
        };
        List<int[]> shuffledDirections = new ArrayList<>(Arrays.asList(directions));
        Collections.shuffle(shuffledDirections);
        for (int[] dir : shuffledDirections) {
            int newRow = row + dir[0];
            int newColumn = column + dir[1];
            if (city.inLocations(newRow, newColumn) && city.isEmpty(newRow, newColumn)) {
                moveToPosition(newRow, newColumn);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Mueve al asesino a una nueva posición.
     * @param newRow Nueva fila.
     * @param newColumn Nueva columna.
     */
    private void moveToPosition(int newRow, int newColumn) {
        if (!city.inLocations(row, column)) return;
        city.removeItem(row, column);
        row = newRow;
        column = newColumn;
        city.setItem(row, column, this);
    }
    
    /**
     * Convierte al asesino una persona en estado happy.
     */
    private void convertToNormalPerson() {
        city.removeItem(row, column);
        city.setItem(row, column, new PersonHappy(city, row, column));
        finishedHunting = true;
    }
    
    /**
     * Clase interna para representar nodos en el algoritmo A*
     */
    private class Node implements Comparable<Node> {
        int row, col;
        double g;
        double h;
        double f;
        Node parent;
        
        public Node(int row, int col, double g, double h) {
            this.row = row;
            this.col = col;
            this.g = g;
            this.h = h;
            this.f = g + h;
            this.parent = null;
        }
        
        @Override
        public int compareTo(Node other) {
            return Double.compare(this.f, other.f);
        }
    }
    
    /**
     * Clase interna que representa a una persona feliz.
     * Se utiliza cuando el asesino se convierte en una persona normal.
     */
    private class PersonHappy extends Person {
        
        /**
         * Constructor de la clase personHappy
         */
        public PersonHappy (City city, int row, int column) {
            super(city, row, column);
            state = Agent.HAPPY;
        }
        
        /**
         * Se deja el agente en estado feliz
         */
        @Override
        public void decide() {
            state = Agent.HAPPY;
        }
    }
}