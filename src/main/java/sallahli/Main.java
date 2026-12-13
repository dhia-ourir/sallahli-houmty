package sallahli;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Label label = new Label("Bienvenue dans Sallahli Houmti");
        stage.setTitle("Sallahli Houmti");
        stage.setScene(new Scene(new StackPane(label), 640, 480));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
