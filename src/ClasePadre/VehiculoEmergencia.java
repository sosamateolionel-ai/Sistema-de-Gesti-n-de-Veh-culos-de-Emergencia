package ClasePadre;

public class VehiculoEmergencia {
    protected String patente;
    protected String estacionBase;
    protected boolean enServicio;      // true mientras la unidad atiende un operativo
    protected int operativosAtendidos;

    public VehiculoEmergencia(String patente, String estacionBase) {
        this.patente = patente;
        this.estacionBase = estacionBase;
        this.enServicio = false;
        this.operativosAtendidos = 0;
    }

    public String getPatente() { return patente; }
    public String getEstacionBase() { return estacionBase; }
    public boolean isEnServicio() { return enServicio; }
    public int getOperativosAtendidos() { return operativosAtendidos; }

    public String getTipo() { return "VEHÍCULO DE EMERGENCIA"; }

    public String getEstado() {
        return enServicio ? "En operativo" : "Disponible";
    }

    // Alerta general: sirenas y balizas. Las subclases la especializan.
    public void activarAlerta() {
        System.out.println(patente + ": sirenas y balizas activadas.");
    }

    // Flujo común de despacho: valida la disponibilidad y activa la alerta propia del tipo
    public boolean despachar(String emergencia) {
        if (enServicio) {
            System.out.println("[RECHAZADO] " + patente + ": ya está en un operativo.");
            return false;
        }
        enServicio = true;
        operativosAtendidos++;
        System.out.println("[DESPACHO] " + getTipo() + " " + patente +
                " desde " + estacionBase + " hacia: " + emergencia);
        activarAlerta();
        return true;
    }

    public void finalizarOperativo() {
        if (!enServicio) {
            System.out.println(patente + ": no tiene un operativo en curso.");
            return;
        }
        enServicio = false;
        System.out.println(patente + ": operativo finalizado, unidad disponible.");
    }

    @Override
    public String toString() {
        return "[" + getTipo() + "] " + patente +
                " | Base: " + estacionBase +
                " | Estado: " + getEstado() +
                " | Operativos atendidos: " + operativosAtendidos;
    }
}