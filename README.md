# Buscaminas - Programación Orientada a Objetos

## Integrantes

- Jose Carrion
- Jailyne Ortiz

## Descripción

Este proyecto corresponde a una implementación del juego **Buscaminas** desarrollado en Java. El programa funciona mediante consola y permite al usuario descubrir casillas, marcar posibles minas, guardar una partida y cargarla posteriormente desde un archivo.

El proyecto fue desarrollado aplicando conceptos de **Programación Orientada a Objetos (POO)**, manejo de excepciones, persistencia de datos, pruebas unitarias y organización mediante paquetes.

## Características

- Tablero de 10 x 10.
- Colocación aleatoria de 10 minas.
- Descubrimiento de casillas.
- Marcado de posibles minas.
- Cálculo automático de minas alrededor.
- Descubrimiento automático de casillas vacías.
- Validación de coordenadas.
- Manejo de excepciones personalizadas.
- Guardado y carga de partidas mediante serialización.
- Pruebas unitarias con JUnit.

## Conceptos Aplicados

- Clases y objetos.
- Encapsulamiento.
- Herencia.
- Polimorfismo.
- Interfaces.
- Asociación y dependencias entre clases.
- Patrón Modelo-Vista-Controlador (MVC).
- Manejo de excepciones.
- Serialización de objetos.
- Código limpio.
- Pruebas unitarias.

## Estructura del Proyecto

```text
Buscaminas_original/
├── JRE System Library [JavaSE-21]
├── JUnit 4
└── src/
    ├── Buscaminas/
    │   └── Buscaminas.java
    ├── controlador/
    │   └── ControladorJuego.java
    ├── modelo/
    │   ├── Casilla.java
    │   ├── CasillaYaDescubiertaException.java
    │   ├── Celda.java
    │   ├── CoordenadaInvalidaException.java
    │   ├── Juego.java
    │   ├── Jugable.java
    │   └── Tablero.java
    ├── test/
    │   ├── CasillaTest.java
    │   └── TableroTest.java
    └── vista/
        └── VistaConsola.java
```

## Cómo Ejecutar el Proyecto

1. Abrir **Eclipse IDE**.
2. Seleccionar la opción `File`.
3. Seleccionar `Import`.
4. Elegir `Existing Projects into Workspace`.
5. Seleccionar la carpeta del proyecto `Buscaminas_original`.
6. Hacer clic en `Finish`.
7. Abrir la clase principal `Buscaminas.java`, ubicada en el paquete `Buscaminas`.
8. Ejecutar el programa con `Run As > Java Application`.

## Cómo Jugar

Al iniciar el programa se mostrará el tablero y un menú con las siguientes opciones:

    1. Descubrir Casilla
    2. Marcar Casilla
    3. Salir
    4. Guardar Partida
    5. Cargar Partida

Para jugar, debes seleccionar una opción del menú.

### Descubrir Casilla

Para descubrir una casilla, selecciona la opción `1`. Luego ingresa la fila y la columna de la casilla que deseas descubrir.

Ejemplo:

    Ingrese fila (A-J): A
    Ingrese columna (1-10): 3

Si la casilla contiene una mina, el juego termina y se muestra el mensaje `GAME OVER`. Si la casilla no contiene una mina, se mostrará la cantidad de minas cercanas.

### Marcar Casilla

Para marcar una posible mina, selecciona la opción `2`. Luego ingresa la fila y la columna de la casilla que deseaa marcar.

Ejemplo:

    Ingrese fila (A-J): B
    Ingrese columna (1-10): 5

La casilla marcada aparecerá con la letra `M`.

### Salir del Juego

Para salir del juego, selecciona la opción `3`.

### Guardar Partida

Para guardar el estado actual del juego, selecciona la opción `4`. La partida se guardará en un archivo llamado `partida.dat`.

### Cargar Partida

Para cargar una partida guardada anteriormente, selecciona la opción `5`. El juego recuperará el estado del tablero guardado en el archivo `partida.dat`.

### Objetivo del Juego

El objetivo es descubrir todas las casillas que no contienen minas. El jugador gana cuando descubre todas las casillas seguras sin seleccionar una mina.
