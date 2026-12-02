package ClaseHija;

import ClasePadre.VehiculoEmergencia;

public class PatrullaPolicial extends VehiculoEmergencia {
    private int cantidadEfectivos;
    private boolean blindada;

    public PatrullaPolicial(String patente, String estacionBase, int cantidadEfectivos, boolean blindada) {
        super(patente, estacionBase);
        this.cantidadEfectivos = cantidadEfectivos;
        this.blindada = blindada;
    }

    public int getCantidadEfectivos() { return cantidadEfectivos; }
    public boolean isBlindada() { return blindada; }

    @Override
    public String getTipo() { return "PATRULLA POLICIAL"; }

    @Override
    public void activarAlerta() {
        super.activarAlerta();
        System.out.println("   Patrulla: " + cantidadEfectivos + " efectivos | " +
                (blindada ? "Blindada: protocolo de intervención de alto riesgo habilitado."
                        : "Sin blindaje: protocolo de prevención y control."));
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Efectivos: " + cantidadEfectivos +
                " | Blindada: " + (blindada ? "Sí" : "No");
    }
}