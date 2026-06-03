package test;

import org.junit.Test;

import modelo.Tablero;

import static org.junit.Assert.*;

public class TableroTest {
    @Test
    public void tableroInicialNoDebeSerVictoria() {
        Tablero tablero = new Tablero();
        assertFalse(tablero.verificarVictoria());
    }

    @Test
    public void tableroDebeContener10Minas() {
        Tablero tablero = new Tablero();
        assertEquals(10, tablero.contarMinas());
    }
}