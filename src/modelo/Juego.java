package modelo;

public class Juego {
    private Tablero tablero;

    public Juego() {
        tablero = new Tablero();
    }

    public Tablero getTablero() {
        return tablero;
    }

    public boolean descubrir(int fila, int columna) {
        return tablero.descubrirCasilla(fila, columna);
    }

    public void marcar(int fila, int columna) {
        tablero.marcarCasilla(fila, columna);
    }

    public boolean verificarVictoria() {
        return tablero.verificarVictoria();
    }
}