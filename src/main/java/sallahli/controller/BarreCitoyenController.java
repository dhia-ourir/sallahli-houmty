package sallahli.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import sallahli.Main;
import sallahli.model.Citoyen;
import sallahli.service.Session;

/** Barre de navigation commune aux trois écrans du citoyen. */
public class BarreCitoyenController {
    @FXML private Label utilisateur;

    @FXML
    private void initialize() {
        Citoyen c = (Citoyen) Session.getUtilisateur();
        utilisateur.setText(c.getNomComplet() + " · " + c.getQuartier());
    }

    @FXML
    private void allerFil() {
        Main.changerEcran("fil_quartier.fxml");
    }

    @FXML
    private void allerNouveau() {
        Main.changerEcran("nouveau_signalement.fxml");
    }

    @FXML
    private void allerMesSignalements() {
        Main.changerEcran("mes_signalements.fxml");
    }

    @FXML
    private void deconnexion() {
        Ui.deconnexion();
    }
}
