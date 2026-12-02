# Sistema de Gestión de Vehículos de Emergencia

## Descripción

Este proyecto consiste en un sistema de gestión de una flota de vehículos de emergencia desarrollado en Java. Permite administrar ambulancias, camiones de bomberos y patrullas policiales, controlar su disponibilidad, registrar operativos atendidos y ejecutar acciones específicas según el tipo de vehículo.

El programa utiliza herencia y polimorfismo para representar diferentes unidades de emergencia y sus funcionalidades particulares.

## Funcionamiento del programa

El sistema contempla tres tipos de vehículos:

- **Ambulancia:** administra el stock de oxígeno, la cantidad de médicos a bordo y alerta cuando el oxígeno está por debajo del mínimo establecido.
- **Camión de bomberos:** controla la capacidad de agua, permite descargar agua y muestra la longitud de su escala.
- **Patrulla policial:** informa la cantidad de efectivos y si cuenta con blindaje para intervenciones de alto riesgo.

### Flujo de ejecución

1. Se crean tres vehículos de emergencia con sus respectivos datos.
2. Se despacha la ambulancia hacia una emergencia médica.
3. Se intenta realizar un segundo despacho mientras la ambulancia sigue ocupada, que es rechazado.
4. Se utilizan 1.200 litros de oxígeno y se finaliza el operativo.
5. Se despacha nuevamente la ambulancia, mostrando una alerta por el bajo nivel de oxígeno.
6. Se despacha el camión de bomberos, se descargan 5.000 litros de agua y se finaliza el operativo.
7. Se despacha la patrulla policial y se finaliza su intervención.
8. Se recorre la flota para mostrar el estado final de cada vehículo.

## Clases principales

| Clase | Responsabilidad |
|---|---|
| `VehiculoEmergencia` | Define los atributos y comportamientos generales de los vehículos de emergencia. |
| `Ambulancia` | Gestiona el oxígeno disponible y la información del personal médico. |
| `CamionBomberos` | Controla el agua disponible y la longitud de la escala. |
| `PatrullaPolicial` | Gestiona los efectivos y las características de blindaje. |
| `Main` | Crea los vehículos, ejecuta los operativos y muestra el estado de la flota. |

## Reglas de funcionamiento

### Vehículo de emergencia
- Inicialmente se encuentra disponible.
- No puede ser despachado si ya está atendiendo un operativo.
- Cada despacho aprobado incrementa el contador de operativos atendidos.
- Al finalizar un operativo, vuelve a estar disponible.

### Ambulancia
- Stock inicial de oxígeno: 1.500 litros.
- Cantidad de médicos: 2.
- Nivel mínimo de oxígeno: 500 litros.
- Si el stock está por debajo del mínimo, se muestra una advertencia.

### Camión de bomberos
- Capacidad inicial de agua: 8.000 litros.
- Longitud de escala: 30 metros.
- Permite descargar agua hasta agotar el stock disponible.

### Patrulla policial
- Cantidad de efectivos: 4.
- Cuenta con blindaje.
- Muestra un mensaje correspondiente al protocolo de intervención de alto riesgo.

## Datos de prueba

| Vehículo | Patente | Estación base | Características |
|---|---|---|---|
| Ambulancia | AE123AB | Hospital Central | 1.500 L de oxígeno, 2 médicos |
| Camión de bomberos | AF456CD | Cuartel Norte | 8.000 L de agua, escala de 30 m |
| Patrulla policial | AG789EF | Comisaría 3ra | 4 efectivos, blindada |

## Resultados esperados

Al ejecutar el programa se observa:

- El primer despacho de la ambulancia es aprobado.
- El segundo despacho es rechazado porque la unidad ya está ocupada.
- Después de utilizar 1.200 litros, la ambulancia queda con 300 litros de oxígeno.
- Al realizar un nuevo despacho, se muestra una advertencia porque el stock está por debajo de los 500 litros mínimos.
- El camión de bomberos descarga 5.000 litros y queda con 3.000 litros de agua.
- La patrulla policial completa su operativo.
- Finalmente, se muestra el estado de los tres vehículos.

<text weight="semibold">Estado final de la flota</text>

| Vehículo | Estado | Operativos atendidos |
|---|---|---:|
| Ambulancia | En operativo | 2 |
| Camión de bomberos | Disponible | 1 |
| Patrulla policial | Disponible | 1 |

## Conceptos de programación aplicados

- **Herencia:** las clases `Ambulancia`, `CamionBomberos` y `PatrullaPolicial` heredan de `VehiculoEmergencia`.
- **Encapsulamiento:** se utilizan atributos protegidos y privados, junto con métodos de acceso.
- **Polimorfismo:** los diferentes vehículos se almacenan en un arreglo de tipo `VehiculoEmergencia`.
- **Sobrescritura (`@Override`):** cada subclase redefine métodos como `getTipo()`, `activarAlerta()` y `toString()`.
- **Reutilización de código:** se utiliza `super` para aprovechar el comportamiento de la clase padre.
- **Métodos específicos:** cada vehículo implementa funcionalidades propias, como `usarOxigeno()` y `descargarAgua()`.
- **Condicionales:** permiten controlar la disponibilidad y las condiciones de cada vehículo.
- **Arreglos:** almacenan los vehículos de la flota.
- **Ciclos:** permiten recorrer la flota y mostrar su información.
- **Contadores:** registran la cantidad de operativos atendidos.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Programación orientada a objetos.
- Arreglos y estructuras de control.

## Ejecución

1. Abrir el proyecto en IntelliJ IDEA.
2. Verificar que las cinco clases estén dentro del proyecto.
3. Ejecutar el método `main()` de la clase `Main`.
4. Observar los despachos, alertas y acciones de cada vehículo.
5. Revisar el estado final de la flota en la consola.

## Objetivo del ejercicio

Aplicar los conceptos de programación orientada a objetos mediante un sistema que utiliza herencia y polimorfismo para gestionar diferentes vehículos de emergencia, controlar su disponibilidad y ejecutar operaciones específicas según sus características.

## Estructura del proyecto

```text
SistemaVehiculosEmergencia/
├── src/
│   ├── VehiculoEmergencia.java
│   ├── Ambulancia.java
│   ├── CamionBomberos.java
│   ├── PatrullaPolicial.java
│   └── Main.java
└── README.md
```

## Capturas de pantalla

<img width="1089" height="648" alt="image" src="https://github.com/user-attachments/assets/e82a5751-140a-44e3-8b5e-b93a61e9dd96" />
