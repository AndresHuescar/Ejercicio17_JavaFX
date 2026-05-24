# Ejercicio 17 - JavaFX

## Descripción

Este proyecto corresponde al ejercicio 17 del bloque BC5 de JavaFX.

El objetivo del ejercicio es crear una interfaz con una etiqueta y un botón. Al pulsar el botón, el texto de la etiqueta cambia.

## Tecnologías utilizadas

- Java
- JavaFX
- Maven
- IntelliJ IDEA

## Funcionamiento

La aplicación muestra una ventana con una etiqueta y un botón.

Al iniciar el programa, la etiqueta muestra el siguiente texto:

```text
Texto inicial de la etiqueta
```

Cuando el usuario pulsa el botón, el texto cambia a:

```text
El texto de la etiqueta ha cambiado
```

## Conceptos utilizados

- `Application`: clase base para crear aplicaciones JavaFX.
- `Stage`: ventana principal de la aplicación.
- `Scene`: contenido visual de la ventana.
- `Label`: control utilizado para mostrar texto.
- `Button`: botón que ejecuta una acción.
- `setOnAction`: método utilizado para controlar el evento del botón.
- `setText`: método utilizado para cambiar el texto de la etiqueta.
- `VBox`: layout que organiza los elementos en vertical.

## Estructura del proyecto

```text
Ejercicio17_JavaFX
 ├── pom.xml
 └── src
     └── main
         └── java
             └── org
                 └── example
                     └── Main.java
```

## Cómo ejecutar el proyecto

Para ejecutar el proyecto desde IntelliJ IDEA:

1. Abrir el proyecto en IntelliJ.
2. Sincronizar el archivo `pom.xml` con Maven.
3. Abrir el panel Maven.
4. Ejecutar:

```bash
mvn javafx:run
```

## Autor

Andrés Huéscar Fernández
