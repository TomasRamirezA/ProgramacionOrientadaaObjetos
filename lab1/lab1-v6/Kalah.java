import java.util.Scanner;
import javax.swing.JOptionPane;
import java.util.Stack;

public class Kalah {
    private Pit bigPit1;
    private Pit bigPit2;
    private Pit[] smallPitsPlayer1;
    private Pit[] smallPitsPlayer2;
    private int moveCount;
    private Stack<GameState> moveHistory;
    private boolean player1Turn;
    private Scanner scanner;
    
    private static final int BIG_PIT_X = 10;
    private static final int BIG_PIT_Y = 10;
    private static final int SMALL_PIT_SPACING = 150;
    private static final int SMALL_PIT_Y_OFFSET = 300;
    private static final int SMALL_PIT_SIZE = 125;
    private static final int BIG_PIT_HEIGHT = 260;

    public Kalah() {
        initializePits();
        player1Turn = true;
        scanner = new Scanner(System.in);
        moveCount = 0;
        moveHistory = new Stack<>();
    }

    private void initializePits() {
        bigPit1 = new Pit(true);
        bigPit1.moveTo(BIG_PIT_X, BIG_PIT_Y);
        bigPit1.changeColors("red", "black");
        bigPit1.putSeeds(0);
        bigPit1.makeVisible();

        bigPit2 = new Pit(true);
        int bigPit2X = BIG_PIT_X + (7 * SMALL_PIT_SPACING);
        int bigPit2Y = 445 - BIG_PIT_HEIGHT;
        bigPit2.moveTo(bigPit2X, bigPit2Y);
        bigPit2.changeColors("blue", "black");
        bigPit2.putSeeds(0);
        bigPit2.makeVisible();

        smallPitsPlayer1 = new Pit[6];
        for (int i = 0; i < 6; i++) {
            smallPitsPlayer1[i] = new Pit(false);
            int x = BIG_PIT_X + ((6 - i) * SMALL_PIT_SPACING);
            smallPitsPlayer1[i].moveTo(x, BIG_PIT_Y);
            smallPitsPlayer1[i].changeColors("red", "black");
            smallPitsPlayer1[i].putSeeds(4);
            smallPitsPlayer1[i].makeVisible();
        }

        smallPitsPlayer2 = new Pit[6];
        for (int i = 0; i < 6; i++) {
            smallPitsPlayer2[i] = new Pit(false);
            int x = BIG_PIT_X + ((i + 1) * SMALL_PIT_SPACING);
            smallPitsPlayer2[i].moveTo(x, BIG_PIT_Y + SMALL_PIT_Y_OFFSET);
            smallPitsPlayer2[i].changeColors("blue", "black");
            smallPitsPlayer2[i].putSeeds(4);
            smallPitsPlayer2[i].makeVisible();
        }
    }

    public void makeVisible() {
        bigPit1.makeVisible();
        bigPit2.makeVisible();
        for (Pit pit : smallPitsPlayer1) {
            pit.makeVisible();
        }
        for (Pit pit : smallPitsPlayer2) {
            pit.makeVisible();
        }
    }

    public void makeInvisible() {
        bigPit1.makeInvisible();
        bigPit2.makeInvisible();
        for (Pit pit : smallPitsPlayer1) {
            pit.makeInvisible();
        }
        for (Pit pit : smallPitsPlayer2) {
            pit.makeInvisible();
        }
    }

    public void playTurn() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("           JUEGO DE KALAH");
            System.out.println("========================================");
            System.out.println("Turno del jugador " + (player1Turn ? "ROJO" : "AZUL"));
            System.out.println("Movimientos realizados: " + moveCount);
            System.out.println("----------------------------------------");
            displayBoard();
            System.out.println("----------------------------------------");
            System.out.println("Comandos disponibles:");
            System.out.println("- Números 1-6: Seleccionar hueco");
            System.out.println("- exit: Salir del juego");
            System.out.println("- reboot: Reiniciar partida");
            System.out.println("- undo: Deshacer último movimiento");
            System.out.println("----------------------------------------");
            
            System.out.print("Tu acción > ");
            String input = scanner.nextLine().trim().toLowerCase();
            
            if (input.equals("exit")) {
                JOptionPane.showMessageDialog(null,
                    "¡Gracias por jugar!",
                    "Fin del juego",
                    JOptionPane.INFORMATION_MESSAGE);
                System.exit(0);
            } else if (input.equals("reboot")) {
                int option = JOptionPane.showConfirmDialog(null,
                    "¿Estás seguro de que quieres reiniciar el juego?",
                    "Reiniciar juego",
                    JOptionPane.YES_NO_OPTION);
                
                if (option == JOptionPane.YES_OPTION) {
                    initializePits();
                    moveCount = 0;
                    moveHistory.clear();
                    player1Turn = true;
                    JOptionPane.showMessageDialog(null,
                        "¡Juego reiniciado!",
                        "Reinicio",
                        JOptionPane.INFORMATION_MESSAGE);
                }
                continue;
            } else if (input.equals("undo")) {
                if (moveHistory.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "No hay movimientos para deshacer.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    continue;
                }
                moveHistory.pop().restore();
                moveCount--;
                JOptionPane.showMessageDialog(null,
                    "Movimiento deshecho.",
                    "Deshacer",
                    JOptionPane.INFORMATION_MESSAGE);
                continue;
            }
            
            try {
                int selectedPit = Integer.parseInt(input) - 1;
                
                if (selectedPit < 0 || selectedPit > 5) {
                    JOptionPane.showMessageDialog(null,
                        "Selección inválida. Elige un número entre 1 y 6.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    continue;
                }
                
                Pit currentPit = player1Turn ? smallPitsPlayer1[5 - selectedPit] : smallPitsPlayer2[selectedPit];
                
                if (currentPit.seeds() == 0) {
                    JOptionPane.showMessageDialog(null,
                        "Este hueco está vacío. Elige otro.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    continue;
                }
                
                moveHistory.push(new GameState());
                makeMove(selectedPit);
                moveCount++;
                
                if (isGameOver()) {
                    collectRemainingSeeds();
                    displayFinalScore();
                    break;
                }
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                    "Entrada inválida. Por favor ingresa un número o comando válido.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void makeMove(int selectedPit) {
        Pit[] currentPlayerPits = player1Turn ? smallPitsPlayer1 : smallPitsPlayer2;
        Pit[] oppositePlayerPits = player1Turn ? smallPitsPlayer2 : smallPitsPlayer1;
        Pit currentStore = player1Turn ? bigPit1 : bigPit2;
        
        int seedsToMove = currentPlayerPits[selectedPit].seeds();
        currentPlayerPits[selectedPit].removeSeeds(seedsToMove);
        
        int currentPitIndex = selectedPit;
        boolean onCurrentPlayerSide = true;
        boolean lastInStore = false;
        
        while (seedsToMove > 0) {
            currentPitIndex++;
            
            if (onCurrentPlayerSide) {
                if (currentPitIndex >= 6) {
                    currentStore.putSeeds(1);
                    lastInStore = (seedsToMove == 1);
                    seedsToMove--;
                    
                    if (seedsToMove > 0) {
                        currentPitIndex = -1;
                        onCurrentPlayerSide = false;
                    }
                    continue;
                }
                
                currentPlayerPits[currentPitIndex].putSeeds(1);
                seedsToMove--;
            } else {
                if (currentPitIndex >= 6) {
                    currentPitIndex = -1;
                    onCurrentPlayerSide = true;
                    continue;
                }
                
                oppositePlayerPits[currentPitIndex].putSeeds(1);
                seedsToMove--;
            }
        }
        
        if (onCurrentPlayerSide && !lastInStore) {
            int finalPitIndex = currentPitIndex;
            if (currentPlayerPits[finalPitIndex].seeds() == 1) {
                int oppositeIndex = 5 - finalPitIndex;
                if (oppositePlayerPits[oppositeIndex].seeds() > 0) {
                    int capturedSeeds = oppositePlayerPits[oppositeIndex].seeds();
                    oppositePlayerPits[oppositeIndex].removeSeeds(capturedSeeds);
                    currentPlayerPits[finalPitIndex].removeSeeds(1);
                    currentStore.putSeeds(capturedSeeds + 1);
                }
            }
        }
        
        if (!lastInStore) {
            player1Turn = !player1Turn;
        }
    }

    private void displayBoard() {
        System.out.println("\nEstado actual del tablero:");
        System.out.println("       1    2    3    4    5    6");
        System.out.println("    +----+----+----+----+----+----+");
        System.out.print("R" + String.format("%2d", bigPit1.seeds()) + " |");
        for (int i = 5; i >= 0; i--) {
            System.out.print(String.format(" %2d |", smallPitsPlayer1[i].seeds()));
        }
        System.out.println();
        System.out.print("    |");
        for (int i = 0; i < 6; i++) {
            System.out.print(String.format(" %2d |", smallPitsPlayer2[i].seeds()));
        }
        System.out.println(String.format(" %2d", bigPit2.seeds()) + "A");
        System.out.println("    +----+----+----+----+----+----+");
        System.out.println("       6    5    4    3    2    1");
    }

    private boolean isGameOver() {
        boolean player1Empty = true;
        boolean player2Empty = true;
        
        for (Pit pit : smallPitsPlayer1) {
            if (pit.seeds() > 0) {
                player1Empty = false;
                break;
            }
        }
        
        for (Pit pit : smallPitsPlayer2) {
            if (pit.seeds() > 0) {
                player2Empty = false;
                break;
            }
        }
        
        return player1Empty || player2Empty;
    }

    private void collectRemainingSeeds() {
        for (Pit pit : smallPitsPlayer1) {
            int remainingSeeds = pit.seeds();
            if (remainingSeeds > 0) {
                pit.removeSeeds(remainingSeeds);
                bigPit1.putSeeds(remainingSeeds);
            }
        }
        
        for (Pit pit : smallPitsPlayer2) {
            int remainingSeeds = pit.seeds();
            if (remainingSeeds > 0) {
                pit.removeSeeds(remainingSeeds);
                bigPit2.putSeeds(remainingSeeds);
            }
        }
    }

    private void displayFinalScore() {
        String message = "¡Juego terminado!\n\n" +
                        "Puntuación final:\n" +
                        "Jugador ROJO: " + bigPit1.seeds() + "\n" +
                        "Jugador AZUL: " + bigPit2.seeds() + "\n\n";
        
        if (bigPit1.seeds() > bigPit2.seeds()) {
            message += "¡Gana el jugador ROJO!";
            JOptionPane.showMessageDialog(null, 
                message,
                "¡Victoria!",
                JOptionPane.INFORMATION_MESSAGE);
        } else if (bigPit2.seeds() > bigPit1.seeds()) {
            message += "¡Gana el jugador AZUL!";
            JOptionPane.showMessageDialog(null, 
                message,
                "¡Victoria!",
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            message += "¡Empate!";
            JOptionPane.showMessageDialog(null, 
                message,
                "Fin del juego",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private class GameState {
        int[] smallPits1Seeds;
        int[] smallPits2Seeds;
        int bigPit1Seeds;
        int bigPit2Seeds;
        boolean isPlayer1Turn;
        
        GameState() {
            smallPits1Seeds = new int[6];
            smallPits2Seeds = new int[6];
            
            for (int i = 0; i < 6; i++) {
                smallPits1Seeds[i] = smallPitsPlayer1[i].seeds();
                smallPits2Seeds[i] = smallPitsPlayer2[i].seeds();
            }
            
            bigPit1Seeds = bigPit1.seeds();
            bigPit2Seeds = bigPit2.seeds();
            isPlayer1Turn = player1Turn;
        }
        
        void restore() {
            for (int i = 0; i < 6; i++) {
                smallPitsPlayer1[i].removeSeeds(smallPitsPlayer1[i].seeds());
                smallPitsPlayer1[i].putSeeds(smallPits1Seeds[i]);
                smallPitsPlayer2[i].removeSeeds(smallPitsPlayer2[i].seeds());
                smallPitsPlayer2[i].putSeeds(smallPits2Seeds[i]);
            }
            
            bigPit1.removeSeeds(bigPit1.seeds());
            bigPit1.putSeeds(bigPit1Seeds);
            bigPit2.removeSeeds(bigPit2.seeds());
            bigPit2.putSeeds(bigPit2Seeds);
            player1Turn = isPlayer1Turn;
        }
    }
    
        public int getMoveCount() {
        return moveCount;
    }

    
}