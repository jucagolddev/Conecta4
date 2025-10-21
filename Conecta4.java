import java.util.Scanner;

/**
 * Clase principal que implementa el juego Conecta4.
 * Esta clase contiene el método main que inicia el juego y controla el flujo principal
 * de la aplicación, gestionando las entradas del usuario y la lógica del juego.
 * 
 * @author Juan Carlos Dorado Lopez
 * @version 1.0
 */
public class Conecta4 {
    
    /**
     * Método principal que inicia la ejecución del juego.
     * Crea una instancia de la clase Partida y controla el bucle principal del juego
     * hasta que termine la partida, ya sea por victoria de un jugador o por empate.
     * 
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Partida partida = new Partida();
        partida.iniciarJuego();
        
        while (!partida.esFinPartida()) {
            System.out.println("\nJUGADOR " + (partida.getTurno() + 1) + ":");
            System.out.print("Introduzca columna (1-7): ");
            byte columna;
            
            try {
                columna = (byte) scanner.nextInt();
                if (columna < 1 || columna > 7) {
                    System.out.println("Por favor, introduce un número entre 1 y 7.");
                    continue;
                }
            } catch (Exception e) {
                System.out.println("Error en la entrada. Por favor, introduce un número entre 1 y 7.");
                scanner.nextLine();
                continue;
            }
            
            if (!partida.tirada(columna)) {
                System.out.println("Columna inválida o llena. Inténtelo de nuevo.");
            }
        }
        
        System.out.println("--- FIN DEL JUEGO ---");
        byte ganador = partida.getGanador();
        if (ganador > 0) {
            System.out.println("¡El jugador " + ganador + " ha ganado!");
        } else {
            System.out.println("¡Empate!");
        }
        
        scanner.close();
    }
}