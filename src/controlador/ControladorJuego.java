package controlador;

import modelo.CoordenadaInvalidaException;
import modelo.Juego;
import vista.VistaConsola;
import modelo.Jugable;

public class ControladorJuego implements Jugable {
    private Juego juego;
    private VistaConsola vista;

    public ControladorJuego() {
        juego = new Juego();
        vista = new VistaConsola();
    }

    @Override
    public void iniciar() {
        boolean continuar = true;
        while (continuar) {
        	vista.mostrarTablero( juego.getTablero(), false);
            try {
                vista.mostrarMenu();
                int opcion = vista.leerOpcion();
                if (opcion == 3) {
                    vista.mostrarMensaje("Juego terminado.");
                    break;
                }

                String filaTexto = vista.leerFila();
                int fila = filaTexto.charAt(0) - 'A';
                int columna = vista.leerColumna() - 1;
                if (fila < 0 || fila >= 10 || columna < 0 || columna >= 10) {
                    throw new CoordenadaInvalidaException("Coordenadas invalidas.");
                }

                switch (opcion) {
                    case 1:
                        continuar = juego.descubrir(fila, columna);
                        if (!continuar) {
                        	vista.mostrarTablero(juego.getTablero(), true);
                            vista.mostrarMensaje("GAME OVER");
                        }
                        break;
                    case 2:
                        juego.marcar(fila, columna);
                        break;
                    default: vista.mostrarMensaje("Opcion invalida.");
                }
                if (juego.verificarVictoria()) {
                	vista.mostrarTablero( juego.getTablero(), true);
                    vista.mostrarMensaje("HAS GANADO");
                    break;
                }
            } catch (Exception e) {
                vista.mostrarMensaje("Error: " + e.getMessage());
            }
        }
    }
}