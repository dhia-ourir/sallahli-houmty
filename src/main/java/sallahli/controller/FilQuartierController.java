package sallahli.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import sallahli.model.Citoyen;
import sallahli.model.Signalement;
import sallahli.model.StatutSignalement;
import sallahli.service.DataStore;
import sallahli.service.Session;

public class FilQuartierController {
    private static final String TOUS = "Tous les types";

    @FXML private Label titre;
    @FXML private ComboBox<String> filtreType;
    @FXML private TableView<Signalement> table;
    @FXML private TableColumn<Signalement, String> colPriorite;
    @FXML private TableColumn<Signalement, String> colType;
    @FXML private TableColumn<Signalement, String> colTitre;
    @FXML private TableColumn<Signalement, String> colAdresse;
    @FXML private TableColumn<Signalement, String> colStatut;
    @FXML private TableColumn<Signalement, String> colVotes;
    @FXML private TableColumn<Signalement, String> colTemps;
    @FXML private Label details;

    private Citoyen citoyen;

    @FXML
    private void initialize() {
        citoyen = (Citoyen) Session.getUtilisateur();
        titre.setText("Fil du quartier " + citoyen.getQuartier());
        filtreType.getItems().setAll(TOUS, "Nid-de-poule", "Panne d'éclairage", "Fuite d'eau", "Dépôt de déchets");
        filtreType.setValue(TOUS);
        Ui.colonne(colPriorite, Signalement::calculerPriorite);
        Ui.colonne(colType, Signalement::getType);
        Ui.colonne(colTitre, Signalement::getTitre);
        Ui.colonne(colAdresse, Signalement::getAdresse);
        Ui.colonne(colStatut, Signalement::getStatut);
        Ui.colonne(colVotes, s -> s.getNbVotes() + (s.aVote(citoyen) ? " (dont vous)" : ""));
        Ui.colonne(colTemps, Ui::tempsRestant);
        table.getSelectionModel().selectedItemProperty().addListener((o, avant, s) ->
                details.setText(s == null ? "" : Ui.details(s)));
        Ui.chaqueSeconde(table, table::refresh);
        rafraichir();
    }

    @FXML
    private void rafraichir() {
        String type = filtreType.getValue();
        table.getItems().setAll(DataStore.get().getGestionnaire().trierParPriorite().stream()
                .filter(s -> s.getQuartier().equals(citoyen.getQuartier()))
                .filter(s -> s.getStatut() != StatutSignalement.REJETE)
                .filter(s -> TOUS.equals(type) || s.getType().equals(type))
                .toList());
    }

    @FXML
    private void voter() {
        Signalement s = table.getSelectionModel().getSelectedItem();
        if (s == null) {
            Ui.erreur("Sélectionnez un signalement.");
        } else if (s.getAuteur() == citoyen) {
            Ui.erreur("Vous ne pouvez pas voter pour votre propre signalement.");
        } else if (s.aVote(citoyen)) {
            Ui.erreur("Vous avez déjà voté pour ce signalement.");
        } else if (!s.voter(citoyen)) {
            Ui.erreur("Ce signalement est clos : le vote n'est plus possible.");
        } else {
            Ui.sauvegarder();
            rafraichir();
            table.getSelectionModel().select(s);
        }
    }
}
