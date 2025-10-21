/**
 * Clase que representa el tablero del juego Conecta4.
 * Gestiona la representación del tablero, la colocación de fichas
 * y la detección de victoria.
 * 
 * @author Juan Carlos Dorado Lopez
 * @version 1.0
 */
public class Tablero {
    
    private char[][] matriz;
    private byte numeroFichasIntroducidas;
    private byte ultimaColumna;
    private byte ultimaFila;
    private static final byte FILAS = 6;
    private static final byte COLUMNAS = 7;
    
    /**
     * Constructor de la clase Tablero.
     * Inicializa la matriz que representa el tablero con espacios en blanco.
     */
    public Tablero() {
        matriz = new char[FILAS][COLUMNAS];
        numeroFichasIntroducidas = 0;
        ultimaColumna = 0;
        ultimaFila = 0;
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                matriz[i][j] = ' ';
            }
        }
    }

    /**
     * Comprueba si el tablero está completamente lleno.
     * 
     * @return true si el tablero está lleno, false en caso contrario
     */
    public boolean estaLleno() {
        return numeroFichasIntroducidas == FILAS * COLUMNAS;
    }

    /**
     * Busca la primera posición vacía en una columna.
     * 
     * @param col Columna a comprobar (0-6)
     * @return La fila donde se puede colocar una ficha, o -1 si la columna está llena o es inválida
     */
    public byte buscaVacio(byte col) {
        if (col < 0 || col >= COLUMNAS) {
            return -1;
        }
        for (byte i = (byte)(FILAS - 1); i >= 0; i--) {
            if (matriz[i][col] == ' ') {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Coloca una ficha en la posición especificada del tablero.
     * 
     * @param ficha Carácter que representa la ficha a colocar
     * @param fila Fila donde colocar la ficha (0-5)
     * @param columna Columna donde colocar la ficha (0-6)
     * @return true si la ficha se colocó correctamente, false si la posición es inválida o ya está ocupada
     */
    public boolean colocaFicha(char ficha, byte fila, byte columna) {
        if (fila < 0 || fila >= FILAS || columna < 0 || columna >= COLUMNAS) {
            return false;
        }
        if (matriz[fila][columna] != ' ') {
            return false;
        }
        matriz[fila][columna] = ficha;
        numeroFichasIntroducidas++;
        ultimaFila = fila;
        ultimaColumna = columna;
        
        return true;
    }

    /**
     * Comprueba si un jugador ha ganado la partida.
     * Verifica si hay cuatro fichas del mismo tipo en línea (horizontal, vertical o diagonal).
     * 
     * @param ficha Ficha del jugador a comprobar
     * @return true si el jugador ha ganado, false en caso contrario
     */
    public boolean haGanado(char ficha) {
        return compruebaFila(ficha) || 
               compruebaColumna(ficha) || 
               compruebaDiagonalPrincipal(ficha) || 
               compruebaDiagonalSecundaria(ficha);
    }

    /**
     * Comprueba si hay cuatro fichas iguales en la fila donde se colocó la última ficha.
     * 
     * @param ficha Ficha del jugador a comprobar
     * @return true si hay cuatro fichas iguales en línea, false en caso contrario
     */
    private boolean compruebaFila(char ficha) {
        byte fila = ultimaFila;
        byte contador = 0;
        
        for (byte j = 0; j < COLUMNAS; j++) {
            if (matriz[fila][j] == ficha) {
                contador++;
                if (contador >= 4) {
                    return true;
                }
            } else {
                contador = 0;
            }
        }
        
        return false;
    }

    /**
     * Comprueba si hay cuatro fichas iguales en la columna donde se colocó la última ficha.
     * 
     * @param ficha Ficha del jugador a comprobar
     * @return true si hay cuatro fichas iguales en línea, false en caso contrario
     */
    private boolean compruebaColumna(char ficha) {
        byte columna = ultimaColumna;
        byte contador = 0;
        
        for (byte i = 0; i < FILAS; i++) {
            if (matriz[i][columna] == ficha) {
                contador++;
                if (contador >= 4) {
                    return true;
                }
            } else {
                contador = 0;
            }
        }
        
        return false;
    }

    /**
     * Comprueba si hay cuatro fichas iguales en la diagonal principal que pasa por la última ficha colocada.
     * 
     * @param ficha Ficha del jugador a comprobar
     * @return true si hay cuatro fichas iguales en línea, false en caso contrario
     */
    private boolean compruebaDiagonalPrincipal(char ficha) {
        byte fila = ultimaFila;
        byte columna = ultimaColumna;
        
        while (fila > 0 && columna > 0) {
            fila--;
            columna--;
        }
        byte contador = 0;
        while (fila < FILAS && columna < COLUMNAS) {
            if (matriz[fila][columna] == ficha) {
                contador++;
                if (contador >= 4) {
                    return true;
                }
            } else {
                contador = 0;
            }
            fila++;
            columna++;
        }
        
        return false;
    }
    
    /**
     * Comprueba si hay cuatro fichas iguales en la diagonal secundaria que pasa por la última ficha colocada.
     * 
     * @param ficha Ficha del jugador a comprobar
     * @return true si hay cuatro fichas iguales en línea, false en caso contrario
     */
    private boolean compruebaDiagonalSecundaria(char ficha) {
        byte fila = ultimaFila;
        byte columna = ultimaColumna;
        
        while (fila > 0 && columna < COLUMNAS - 1) {
            fila--;
            columna++;
        }
        byte contador = 0;
        while (fila < FILAS && columna >= 0) {
            if (matriz[fila][columna] == ficha) {
                contador++;
                if (contador >= 4) {
                    return true;
                }
            } else {
                contador = 0;
            }
            fila++;
            columna--;
        }
        
        return false;
    }

    /**
     * Muestra el estado actual del tablero por consola.
     * Imprime los números de columna en la parte superior y las fichas de los jugadores en la matriz.
     */
    public void pintaTablero() {
        System.out.println("1 2 3 4 5 6 7");
        System.out.println(" ---------------");
        
        for (byte i = 0; i < FILAS; i++) {
            System.out.print("|");
            for (byte j = 0; j < COLUMNAS; j++) {
                System.out.print(matriz[i][j] + "|");
            }
            System.out.println();
        }
        System.out.println(" ---------------");
    }
}