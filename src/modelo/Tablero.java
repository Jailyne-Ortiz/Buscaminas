package modelo;

import java.io.Serializable;
import java.util.Random;

public class Tablero implements Serializable {
    private static final long serialVersionUID = 1L;
    private Casilla[][] tablero;
    private final int FILAS = 10;
    private final int COLUMNAS = 10;
    private final int MINAS = 10;

    public Tablero() {
        tablero = new Casilla[FILAS][COLUMNAS];
        inicializarTablero();
        colocarMinas();
        calcularMinasAlrededor();
    }

    private void inicializarTablero() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                tablero[i][j] = new Casilla();
            }
        }
    }

    private void colocarMinas() {
        Random random = new Random();
        int minasColocadas = 0;
        while (minasColocadas < MINAS) {
            int fila = random.nextInt(FILAS);
            int columna = random.nextInt(COLUMNAS);
            if (!tablero[fila][columna].tieneMina()) {
                tablero[fila][columna].setMina(true);
                minasColocadas++;
            }
        }
    }

    private boolean esValida(int fila, int columna) {
        return fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS;
    }

    private void calcularMinasAlrededor() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                int contador = 0;
                for (int x = -1; x <= 1; x++) {
                    for (int y = -1; y <= 1; y++) {
                        int nuevaFila = i + x;
                        int nuevaColumna = j + y;
                        if (esValida(nuevaFila, nuevaColumna)) {
                            if (tablero[nuevaFila][nuevaColumna].tieneMina()) {
                                contador++;
                            }
                        }
                    }
                }
                if (tablero[i][j].tieneMina()) {
                    contador--;
                }
                tablero[i][j].setMinasAlrededor(contador);
            }
        }
    }

    public boolean descubrirCasilla(int fila, int columna) throws CasillaYaDescubiertaException {
        Casilla casilla = tablero[fila][columna];
        if (casilla.isDescubierta()) {
            throw new CasillaYaDescubiertaException("La casilla ya fue descubierta.");
        }

        casilla.descubrir();
        if (casilla.tieneMina()) {
            return false;
        }

        if (casilla.getMinasAlrededor() == 0) {
            descubrirAutomaticamente(fila, columna);
        }
        return true;
    }

    private void descubrirAutomaticamente(int fila, int columna) {
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                int nuevaFila = fila + x;
                int nuevaColumna = columna + y;
                if (esValida(nuevaFila, nuevaColumna)) {
                    Casilla casilla = tablero[nuevaFila][nuevaColumna];
                    if (!casilla.isDescubierta() && !casilla.tieneMina()) {
                        casilla.descubrir();
                        if (casilla.getMinasAlrededor() == 0) {
                            descubrirAutomaticamente(nuevaFila, nuevaColumna);
                        }
                    }
                }
            }
        }
    }

    public void marcarCasilla(int fila, int columna) {
        tablero[fila][columna].marcar();
    }

    public boolean verificarVictoria() {
        int casillasDescubiertas = 0;
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                Casilla casilla = tablero[i][j];
                if (casilla.isDescubierta() && !casilla.tieneMina()) {
                    casillasDescubiertas++;
                }
            }
        }
        return casillasDescubiertas == (FILAS * COLUMNAS) - MINAS;
    }

    public int contarMinas() {
        int total = 0;
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (tablero[i][j].tieneMina()) {
                    total++;
                }
            }
        }
        return total;
    }

    public Casilla getCasilla(int fila, int columna) {
        return tablero[fila][columna];
    }

    public int getFilas() {
        return FILAS;
    }

    public int getColumnas() {
        return COLUMNAS;
    }
}