package test;

import org.junit.Test;

import modelo.Casilla;

import static org.junit.Assert.*;

public class CasillaTest {
    @Test
    public void marcarDebeCambiarEstado() {
        Casilla casilla = new Casilla();
        casilla.marcar();
        assertTrue(casilla.isMarcada());
    }
}