package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Creo una etiqueta con un texto inicial
        Label etiqueta = new Label("Texto inicial de la etiqueta");

        // Creo un botón para cambiar el texto de la etiqueta
        Button boton = new Button("Cambiar texto");

        // Evento que se ejecuta cuando el usuario pulsa el botón
        boton.setOnAction(event -> {
            etiqueta.setText("El texto de la etiqueta ha cambiado");
        });

        // VBox coloca la etiqueta y el botón en vertical
        VBox root = new VBox(15);
        root.getChildren().addAll(etiqueta, boton);

        // Estilo para centrar los elementos y añadir espacio interior
        root.setStyle("-fx-alignment: center; -fx-padding: 20;");

        // Creo la escena principal
        Scene scene = new Scene(root, 450, 250);

        // Configuro y muestro la ventana
        stage.setTitle("Ejercicio 17 - JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}