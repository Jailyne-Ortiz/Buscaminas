package vista;

import java.util.InputMismatchException;
import java.util.Scanner;
import modelo.Casilla;
import modelo.Tablero;

public class VistaConsola {
    private Scanner leer = new Scanner(System.in);
    public void mostrarMenu() {
        System.out.println("===========================");
        System.out.println("        BUSCAMINAS");
        System.out.println("===========================");
        System.out.println("1. Descubrir Casilla");
        System.out.println("2. Marcar Casilla");
        System.out.println("3. Salir");
        System.out.println("4. Guardar Partida");
        System.out.println("5. Cargar Partida");
        System.out.println("===========================");
    }

    public int leerOpcion() throws InputMismatchException {
        System.out.print("Seleccione una opcion: ");
        return leer.nextInt();
    }

    public String leerFila() {
        System.out.print("Ingrese fila (A-J): ");
        return leer.next().toUpperCase();
    }

    public int leerColumna() throws InputMismatchException {
        System.out.print("Ingrese columna (1-10): ");
        return leer.nextInt();
    }

    public void limpiarEntrada() {
        leer.nextLine();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarTablero(Tablero tablero, boolean mostrarMinas) {
        System.out.println();
        System.out.print("   ");
        for (int i = 1; i <= tablero.getColumnas(); i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        for (int i = 0; i < tablero.getFilas(); i++) {
            char letra = (char) ('A' + i);
            System.out.print(letra + "  ");
            for (int j = 0; j < tablero.getColumnas(); j++) {
                Casilla casilla = tablero.getCasilla(i, j);
                if (casilla.isDescubierta()) {
                    System.out.print(casilla.getRepresentacion());
                } else if (casilla.isMarcada()) {
                    System.out.print("M ");
                } else {
                    if (mostrarMinas && casilla.tieneMina()) {
                        System.out.print("X ");
                    } else {
                        System.out.print("* ");
                    }
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}