package sallahli;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Duration;
import sallahli.controller.Ui;
import sallahli.service.DataStore;

import java.io.IOException;
import java.io.UncheckedIOException;

public class Main extends Application {
    private static Stage fenetre;

    @Override
    public void start(Stage stage) {
        fenetre = stage;
        String avertissement = DataStore.charger();
        stage.setTitle("Sallahli Houmti");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        changerEcran("connexion.fxml");
        stage.show();
        if (avertissement != null) {
            Ui.info(avertissement);
        }
        // Vérification régulière des échéances (RG3), assez fréquente pour le mode démo à 2 minutes.
        Timeline verification = new Timeline(new KeyFrame(Duration.seconds(10), e -> {
            if (!DataStore.get().verifierDelais().isEmpty()) {
                Ui.sauvegarder();
            }
        }));
        verification.setCycleCount(Animation.INDEFINITE);
        verification.play();
    }

    /** Remplace l'écran affiché par celui du fichier FXML donné (dossier sallahli/view). */
    public static void changerEcran(String fxml) {
        try {
            Parent racine = FXMLLoader.load(Main.class.getResource("view/" + fxml));
            if (fenetre.getScene() == null) {
                Scene scene = new Scene(racine, 1100, 700);
                scene.getStylesheets().add(Main.class.getResource("view/style.css").toExternalForm());
                fenetre.setScene(scene);
            } else {
                fenetre.getScene().setRoot(racine);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Écran introuvable : " + fxml, e);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
