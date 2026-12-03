package casas;

import java.io.Serializable;

public class Casa implements Serializable {

    private static final long serialVersionUID = 1L;

    private int numHab;
    private int numBan;
    private boolean tieneTrastero;
    private boolean tieneGaraje;

    public Casa(int numHab, int numBan, boolean tieneTrastero, boolean tieneGaraje) {
        this.numHab = numHab;
        this.numBan = numBan;
        this.tieneTrastero = tieneTrastero;
        this.tieneGaraje = tieneGaraje;
    }

    public int getNumHab() { return numHab; }
    public void setNumHab(int numHab) { this.numHab = numHab; }

    public int getNumBan() { return numBan; }
    public void setNumBan(int numBan) { this.numBan = numBan; }

    public boolean isTieneTrastero() { return tieneTrastero; }
    public void setTieneTrastero(boolean tieneTrastero) { this.tieneTrastero = tieneTrastero; }

    public boolean isTieneGaraje() { return tieneGaraje; }
    public void setTieneGaraje(boolean tieneGaraje) { this.tieneGaraje = tieneGaraje; }

    @Override
    public String toString() {
        return "Casa [numHab=" + numHab + ", numBan=" + numBan + ", tieneTrastero=" + tieneTrastero + ", tieneGaraje="
                + tieneGaraje + "]";
    }   
}