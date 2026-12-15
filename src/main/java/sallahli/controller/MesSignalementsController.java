package sallahli.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import sallahli.model.Citoyen;
import sallahli.model.Notification;
import sallahli.model.Signalement;
import sallahli.service.DataStore;
import sallahli.service.Session;

import java.util.Comparator;

public class MesSignalementsController {
    @FXML private TableView<Signalement> table;
    @FXML private TableColumn<Signalement, String> colTitre;
    @FXML private TableColumn<Signalement, String> colType;
    @FXML private TableColumn<Signalement, String> colStatut;
    @FXML private TableColumn<Signalement, String> colTechnicien;
    @FXML private TableColumn<Signalement, String> colVotes;
    @FXML private TableColumn<Signalement, String> colEcheance;
    @FXML private TableColumn<Signalement, String> colTemps;
    @FXML private Label details;
    @FXML private ListView<Notification> notifications;

    private Citoyen citoyen;

    @FXML
    private void initialize() {
        citoyen = (Citoyen) Session.getUtilisateur();
        Ui.colonne(colTitre, Signalement::getTitre);
        Ui.colonne(colType, Signalement::getType);
        Ui.colonne(colStatut, Signalement::getStatut);
        Ui.colonne(colTechnicien, s -> s.getTechnicienAssigne() == null ? null : s.getTechnicienAssigne().getNomComplet());
        Ui.colonne(colVotes, Signalement::getNbVotes);
        Ui.colonne(colEcheance, s -> Ui.date(s.getEcheance()));
        Ui.colonne(colTemps, Ui::tempsRestant);
        table.getSelectionModel().selectedItemProperty().addListener((o, avant, s) ->
                details.setText(s == null ? "" : Ui.details(s)));
        table.getItems().setAll(DataStore.get().getGestionnaire().getSignalements().stream()
                .filter(s -> s.getAuteur() == citoyen)
                .sorted(Comparator.comparing(Signalement::getDateCreation).reversed())
                .toList());
        Ui.afficherNotifications(notifications, citoyen);
        // Le compte à rebours avance chaque seconde ; une escalade peut arriver pendant l'affichage.
        Ui.chaqueSeconde(table, () -> {
            table.refresh();
            if (notifications.getItems().size() != citoyen.getNotifications().size()) {
                Ui.afficherNotifications(notifications, citoyen);
            }
        });
    }

    @FXML
    private void toutMarquerLu() {
        citoyen.getNotifications().forEach(Notification::marquerLue);
        Ui.sauvegarder();
        Ui.afficherNotifications(notifications, citoyen);
    }
}
