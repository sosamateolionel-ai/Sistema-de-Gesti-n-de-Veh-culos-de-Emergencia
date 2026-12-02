package ClaseHija;

import ClasePadre.VehiculoEmergencia;

public class CamionBomberos extends VehiculoEmergencia {
    private int capacidadAguaLitros;
    private int aguaActualLitros;
    private int longitudEscalaMetros;

    public CamionBomberos(String patente, String estacionBase,
                          int capacidadAguaLitros, int longitudEscalaMetros) {
        super(patente, estacionBase);
        this.capacidadAguaLitros = capacidadAguaLitros;
        this.aguaActualLitros = capacidadAguaLitros; // sale con el tanque lleno
        this.longitudEscalaMetros = longitudEscalaMetros;
    }

    public int getCapacidadAguaLitros() { return capacidadAguaLitros; }
    public int getAguaActualLitros() { return aguaActualLitros; }
    public int getLongitudEscalaMetros() { return longitudEscalaMetros; }

    @Override
    public String getTipo() { return "CAMIÓN DE BOMBEROS"; }

    @Override
    public void activarAlerta() {
        super.activarAlerta();
        System.out.println("   Autobomba: tanque con " + aguaActualLitros + " L de agua | Escala de " +
                longitudEscalaMetros + " m lista para desplegar.");
    }

    // Método particular del camión
    public void descargarAgua(int litros) {
        int descargado = Math.min(litros, aguaActualLitros);
        aguaActualLitros -= descargado;
        System.out.println(patente + ": agua descargada: " + descargado + " L. Restante: " +
                aguaActualLitros + " L.");
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Agua: " + aguaActualLitros + "/" + capacidadAguaLitros + " L" +
                " | Escala: " + longitudEscalaMetros + " m";
    }
}