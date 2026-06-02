package modelo;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Juego implements Serializable {

    private static final long serialVersionUID = 1L;

    private Tablero tablero;

    public Juego() {
        tablero = new Tablero();
    }

    public Tablero getTablero() {
        return tablero;
    }

    public boolean descubrir(int fila, int columna) throws CasillaYaDescubiertaException {
        return tablero.descubrirCasilla(fila, columna);
    }

    public void marcar(int fila, int columna) {
        tablero.marcarCasilla(fila, columna);
    }

    public boolean verificarVictoria() {
        return tablero.verificarVictoria();
    }

    public void guardarPartida(String archivo) throws IOException {
        ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(archivo));
        salida.writeObject(this);
        salida.close();
    }

    public static Juego cargarPartida(String archivo) throws IOException, ClassNotFoundException {
        ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo));
        Juego juego = (Juego) entrada.readObject();
        entrada.close();
        return juego;
    }
}