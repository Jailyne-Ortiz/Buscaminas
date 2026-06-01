package Buscaminas;

import controlador.ControladorJuego;
import modelo.Jugable;

public class Buscaminas {
    public static void main(String[] args) {

        Jugable juego = new ControladorJuego();
        juego.iniciar();
    }
}