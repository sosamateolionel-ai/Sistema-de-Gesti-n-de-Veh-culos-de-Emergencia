import ClaseHija.Ambulancia;
import ClaseHija.CamionBomberos;
import ClaseHija.PatrullaPolicial;
import ClasePadre.VehiculoEmergencia;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Ambulancia ambulancia = new Ambulancia("AE123AB", "Hospital Central", 1500, 2);
    CamionBomberos bomberos = new CamionBomberos("AF456CD", "Cuartel Norte", 8000, 30);
    PatrullaPolicial patrulla = new PatrullaPolicial("AG789EF", "Comisaría 3ra", 4, true);

    System.out.println("=== DESPACHOS ===");

    // ClaseHija.Ambulancia
    ambulancia.despachar("Paro cardíaco en Calle Falsa 123");
    ambulancia.despachar("Accidente de tránsito en Av. Central");   // ya está ocupada
    ambulancia.usarOxigeno(1200);
    ambulancia.finalizarOperativo();
    ambulancia.despachar("Dificultad respiratoria en Av. Central 450"); // con poco oxígeno

    // Bomberos
    bomberos.despachar("Incendio en depósito industrial");
    bomberos.descargarAgua(5000);
    bomberos.finalizarOperativo();

    // Policía
    patrulla.despachar("Robo en comercio, Calle Norte 55");
    patrulla.finalizarOperativo();

    System.out.println("\n=== ESTADO DE LA FLOTA ===");
    VehiculoEmergencia[] flota = {ambulancia, bomberos, patrulla};
    for (VehiculoEmergencia v : flota) {
        System.out.println(v);
    }
}

