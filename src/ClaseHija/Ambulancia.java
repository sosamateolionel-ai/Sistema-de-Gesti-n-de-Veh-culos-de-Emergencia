package ClaseHija;

import ClasePadre.VehiculoEmergencia;

public class Ambulancia extends VehiculoEmergencia {
    private static final int OXIGENO_MINIMO_LITROS = 500;

    private int stockOxigenoLitros;
    private int medicosABordo;

    public Ambulancia(String patente, String estacionBase, int stockOxigenoLitros, int medicosABordo) {
        super(patente, estacionBase);
        this.stockOxigenoLitros = stockOxigenoLitros;
        this.medicosABordo = medicosABordo;
    }

    public int getStockOxigenoLitros() { return stockOxigenoLitros; }
    public int getMedicosABordo() { return medicosABordo; }

    @Override
    public String getTipo() { return "AMBULANCIA"; }

    @Override
    public void activarAlerta() {
        super.activarAlerta();
        System.out.println("   Soporte vital: " + medicosABordo + " médico(s) a bordo | Oxígeno: " +
                stockOxigenoLitros + " L.");
        if (stockOxigenoLitros < OXIGENO_MINIMO_LITROS) {
            System.out.println("   ATENCIÓN: stock de oxígeno por debajo del mínimo (" +
                    OXIGENO_MINIMO_LITROS + " L). Reponer en base.");
        }
    }

    // Método particular de la ambulancia
    public void usarOxigeno(int litros) {
        if (litros > stockOxigenoLitros) {
            System.out.println(patente + ": oxígeno insuficiente (disponible " + stockOxigenoLitros + " L).");
            return;
        }
        stockOxigenoLitros -= litros;
        System.out.println(patente + ": oxígeno utilizado: " + litros + " L. Stock restante: " +
                stockOxigenoLitros + " L.");
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Oxígeno: " + stockOxigenoLitros + " L" +
                " | Médicos: " + medicosABordo;
    }
}