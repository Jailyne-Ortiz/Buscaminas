package controlador;

import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import modelo.CasillaYaDescubiertaException;
import modelo.CoordenadaInvalidaException;
import modelo.Juego;
import modelo.Jugable;
import vista.VistaConsola;

public class ControladorJuego implements Jugable {

    private Juego juego;
    private VistaConsola vista;
    private final String ARCHIVO_PARTIDA = "partida.dat";

    public ControladorJuego() {
        juego = new Juego();
        vista = new VistaConsola();
    }

    @Override
    public void iniciar() {
        boolean continuar = true;
        while (continuar) {
            vista.mostrarTablero(juego.getTablero(), false);
            try {
                vista.mostrarMenu();
                int opcion = vista.leerOpcion();
                if (opcion == 3) {
                    vista.mostrarMensaje("Juego terminado.");
                    break;
                }
                if (opcion == 4) {
                    juego.guardarPartida(ARCHIVO_PARTIDA);
                    vista.mostrarMensaje("Partida guardada correctamente.");
                    continue;
                }
                if (opcion == 5) {
                    juego = Juego.cargarPartida(ARCHIVO_PARTIDA);
                    vista.mostrarMensaje("Partida cargada correctamente.");
                    continue;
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
                    default:
                        vista.mostrarMensaje("Opcion invalida.");
                }
                if (juego.verificarVictoria()) {
                    vista.mostrarTablero(juego.getTablero(), true);
                    vista.mostrarMensaje("HAS GANADO");
                    break;
                }

            } catch (InputMismatchException e) {
                vista.mostrarMensaje("Error: debe ingresar un numero valido.");
                vista.limpiarEntrada();

            } catch (CoordenadaInvalidaException e) {
                vista.mostrarMensaje("Error: " + e.getMessage());

            } catch (CasillaYaDescubiertaException e) {
                vista.mostrarMensaje("Error: " + e.getMessage());

            } catch (ArrayIndexOutOfBoundsException e) {
                vista.mostrarMensaje("Error: la posicion ingresada esta fuera del tablero.");

            } catch (FileNotFoundException e) {
                vista.mostrarMensaje("Error: no existe una partida guardada.");

            } catch (Exception e) {
                vista.mostrarMensaje("Error: " + e.getMessage());
            }
        }
    }
}