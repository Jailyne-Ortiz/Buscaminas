# Buscaminas - Programación Orientada a Objetos

## Integrantes
- Jose Carrion
- Jailyne Ortiz

## Descripción
Proyecto desarrollado en Java aplicando los principios de la **Programación Orientada a Objetos (POO)**. El juego permite descubrir casillas, marcar posibles minas, guardar partidas y cargarlas posteriormente desde un archivo.

## Estructura del Proyecto
```text
src/
├── controlador/          # Lógica de control del juego
├── modelo/               # Clases del modelo (Tablero, Casilla, Juego, etc.)
├── vista/                # Interfaz por consola
└── com/mycompany/
    └── buscaminas/
        └── Buscaminas.java

partida.dat               # Archivo de guardado de partidas
Cómo ejecutar en Eclipse

Abrir Eclipse.
Importar el proyecto como Existing Java Project.
Localizar la clase Buscaminas.java.
Ejecutar con Run As → Java Application.

Funcionalidades

Descubrir casillas.
Marcar y desmarcar posibles minas.
Generación aleatoria de minas.
Descubrimiento automático de zonas vacías.
Guardar partida.
Cargar partida.
Verificación de victoria y derrota.

Conceptos aplicados

Programación Orientada a Objetos.
Encapsulamiento.
Herencia.
Interfaces.
Manejo de excepciones personalizadas.
Serialización de objetos.
Arquitectura MVC (Modelo - Vista - Controlador).

Estado del proyecto
✅ Juego funcional
✅ Guardado y carga de partidas
✅ Manejo de excepciones
✅ Interfaz de consola
