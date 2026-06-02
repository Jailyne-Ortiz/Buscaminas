package modelo;

public class Casilla extends Celda {

    private static final long serialVersionUID = 1L;

    private boolean mina;
    private int minasAlrededor;

    public Casilla() {
        super();
        mina = false;
        minasAlrededor = 0;
    }

    public boolean tieneMina() {
        return mina;
    }

    public void setMina(boolean mina) {
        this.mina = mina;
    }

    public int getMinasAlrededor() {
        return minasAlrededor;
    }

    public void setMinasAlrededor(int minasAlrededor) {
        this.minasAlrededor = minasAlrededor;
    }

    public String getRepresentacion() {
        if (tieneMina()) {
            return "X ";
        }

        return minasAlrededor + " ";
    }
}