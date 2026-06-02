package modelo;

import java.io.Serializable;

public class Celda implements Serializable {

    private static final long serialVersionUID = 1L;

    protected boolean descubierta;
    protected boolean marcada;

    public Celda() {
        descubierta = false;
        marcada = false;
    }

    public boolean isDescubierta() {
        return descubierta;
    }

    public void descubrir() {
        descubierta = true;
    }

    public boolean isMarcada() {
        return marcada;
    }

    public void marcar() {
        marcada = !marcada;
    }

    public void mostrar() {
        System.out.print("* ");
    }
}