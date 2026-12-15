package sallahli.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import sallahli.model.Intervention;
import sallahli.model.Notification;
import sallahli.model.Technicien;
import sallahli.service.Session;

import java.util.Comparator;

public class EspaceTechnicienController {
    @FXML private Label utilisateur;
    @FXML private TableView<Intervention> table;
    @FXML private TableColumn<Intervention, String> colNumero;
    @FXML private TableColumn<Intervention, String> colTitre;
    @FXML private TableColumn<Intervention, String> colAdresse;
    @FXML private TableColumn<Intervention, String> colQuartier;
    @FXML private TableColumn<Intervention, String> colAssignee;
    @FXML private TableColumn<Intervention, String> colEtat;
    @FXML private TableColumn<Intervention, String> colTemps;
    @FXML private Label details;
    @FXML private TextArea compteRendu;
    @FXML private ListView<Notification> notifications;

    private Technicien technicien;

    @FXML
    private void initialize() {
        technicien = (Technicien) Session.getUtilisateur();
        Ui.colonne(colNumero, Intervention::getId);
        Ui.colonne(colTitre, i -> i.getSignalement().getTitre());
        Ui.colonne(colAdresse, i -> i.getSignalement().getAdresse());
        Ui.colonne(colQuartier, i -> i.getSignalement().getQuartier());
        Ui.colonne(colAssignee, i -> Ui.date(i.getDateAssignation()));
        Ui.colonne(colEtat, EspaceTechnicienController::etat);
        Ui.colonne(colTemps, i -> i.estTerminee() ? "—" : Ui.tempsRestant(i.getSignalement()));
        table.getSelectionModel().selectedItemProperty().addListener((o, avant, i) ->
                details.setText(i == null ? "" : Ui.details(i.getSignalement())));
        Ui.chaqueSeconde(table, table::refresh);
        rafraichir();
    }

    private static String etat(Intervention i) {
        if (i.estTerminee()) {
            return "Terminée";
        }
        return i.getDateDebut() == null ? "À démarrer" : "En cours";
    }

    @FXML
    private void rafraichir() {
        utilisateur.setText(technicien.getNomComplet() + " · Technicien " + technicien.getSpecialite()
                + (technicien.estDisponible() ? " · disponible" : " · en intervention"));
        table.getItems().setAll(technicien.getInterventions().stream()
                .sorted(Comparator.comparing(Intervention::estTerminee)
                        .thenComparing(Intervention::getDateAssignation, Comparator.reverseOrder()))
                .toList());
        Ui.afficherNotifications(notifications, technicien);
    }

    @FXML
    private void demarrer() {
        Intervention i = table.getSelectionModel().getSelectedItem();
        try {
            technicien.demarrer(i);
        } catch (RuntimeException e) {
            Ui.erreur(i == null ? "Sélectionnez une intervention." : e.getMessage());
            return;
        }
        Ui.sauvegarder();
        rafraichir();
    }

    @FXML
    private void cloturer() {
        Intervention i = table.getSelectionModel().getSelectedItem();
        try {
            technicien.terminer(i, compteRendu.getText());
        } catch (RuntimeException e) {
            Ui.erreur(i == null ? "Sélectionnez une intervention." : e.getMessage());
            return;
        }
        compteRendu.clear();
        Ui.sauvegarder();
        rafraichir();
    }

    @FXML
    private void toutMarquerLu() {
        technicien.getNotifications().forEach(Notification::marquerLue);
        Ui.sauvegarder();
        Ui.afficherNotifications(notifications, technicien);
    }

    @FXML
    private void deconnexion() {
        Ui.deconnexion();
    }
}
