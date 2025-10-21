/**
 * Clase que representa una partida del juego Conecta4.
 * Gestiona la lógica del juego, incluyendo los turnos de los jugadores,
 * la colocación de fichas en el tablero y la detección del fin de la partida.
 * 
 * @author Juan Carlos Dorado Lopez
 * @version 1.0
 */
public class Partida {
    
    private Tablero tablero;
    private char[] fichas;
    private byte turno;
    private boolean esFinPartida;
    private static final byte NUM_JUGADORES = 2;
    private static final char FICHA_JUGADOR1 = 'X';
    private static final char FICHA_JUGADOR2 = 'O';

    /**
     * Constructor de la clase Partida.
     * Inicializa el tablero, las fichas de los jugadores y establece el primer turno.
     */
    public Partida() {
        tablero = new Tablero();
        fichas = new char[NUM_JUGADORES];
        fichas[0] = FICHA_JUGADOR1;
        fichas[1] = FICHA_JUGADOR2;
        turno = 0;
        esFinPartida = false;
    }

    /**
     * Obtiene el turno actual.
     * 
     * @return El turno actual (0 para jugador 1, 1 para jugador 2)
     */
    public byte getTurno() {
        return turno;
    }

    /**
     * Comprueba si la partida ha finalizado.
     * 
     * @return true si la partida ha finalizado, false en caso contrario
     */
    public boolean esFinPartida() {
        return esFinPartida;
    }

    /**
     * Realiza una tirada en la columna especificada.
     * Coloca la ficha del jugador actual en la columna indicada si es posible.
     * Comprueba si el jugador ha ganado o si hay empate tras la tirada.
     * Cambia el turno al siguiente jugador si la partida continúa.
     * 
     * @param col Columna donde se quiere colocar la ficha (1-7)
     * @return true si la tirada se realizó correctamente, false si la columna es inválida o está llena
     */
    public boolean tirada(byte col) {
        byte columnaAjustada = (byte)(col - 1);
        byte fila = tablero.buscaVacio(columnaAjustada);
        
        if (fila == -1) {
            return false;
        }
        
        if (!tablero.colocaFicha(fichas[turno], fila, columnaAjustada)) {
            return false;
        }
        
        tablero.pintaTablero();
        
        if (tablero.haGanado(fichas[turno])) {
            System.out.println("\n¡ENHORABUENA JUGADOR " + (turno + 1) + "!");
            esFinPartida = true;
            return true;
        }
        
        if (tablero.estaLleno()) {
            System.out.println("\n¡EMPATE! El tablero está lleno.");
            esFinPartida = true;
            return true;
        }

        turno = (byte)((turno + 1) % NUM_JUGADORES);
        return true;
    }

    /**
     * Obtiene el número del jugador ganador.
     * 
     * @return El número del jugador ganador (1 o 2), o 0 si hay empate o la partida no ha terminado
     */
    public byte getGanador() {
        if (esFinPartida && !tablero.estaLleno()) {
            return (byte)(turno + 1);
        }
        return 0;
    }

    /**
     * Inicia el juego mostrando la información inicial y el tablero vacío.
     */
    public void iniciarJuego() {
        System.out.println("\n--- CONECTA 4 ---");
        System.out.println("Jugador 1: " + FICHA_JUGADOR1);
        System.out.println("Jugador 2: " + FICHA_JUGADOR2);
        System.out.println("Coloca 4 fichas en línea (horizontal, vertical o diagonal) para ganar.");
        
        tablero.pintaTablero();
    }
}