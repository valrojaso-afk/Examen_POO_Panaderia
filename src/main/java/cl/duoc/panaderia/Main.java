package cl.duoc.panaderia;


import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.Scene;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Label mensaje = new Label("Bienvenidos a Panadería J & V");
        Scene escena = new Scene(mensaje,400, 200 );
        stage.setTitle("Panadería J & V");
        stage.setScene(escena);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}