package sallahli.controller;

import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import sallahli.Main;
import sallahli.model.GestionnaireSignalements;
import sallahli.model.Notification;
import sallahli.model.Responsable;
import sallahli.model.Signalement;
import sallahli.model.StatutSignalement;
import sallahli.model.Technicien;
import sallahli.service.DataStore;
import sallahli.service.Session;

import java.util.Map;

public class EspaceResponsableController {
    @FXML private Label utilisateur;
    @FXML private TableView<Signalement> tableEscalades;
    @FXML private TableColumn<Signalement, String> colPriorite;
    @FXML private TableColumn<Signalement, String> colType;
    @FXML private TableColumn<Signalement, String> colTitre;
    @FXML private TableColumn<Signalement, String> colQuartier;
    @FXML private TableColumn<Signalement, String> colTechnicien;
    @FXML private TableColumn<Signalement, String> colEcheance;
    @FXML private Label details;
    @FXML private ComboBox<Technicien> techniciens;
    @FXML private ComboBox<String> quartier;
    @FXML private PieChart graphique;
    @FXML private Label resume;
    @FXML private ListView<Notification> notifications;

    private Responsable responsable;

    @FXML
    private void initialize() {
        responsable = (Responsable) Session.getUtilisateur();
        utilisateur.setText(responsable.getNomComplet() + " · Responsable · zone " + responsable.getZone());
        Ui.colonne(colPriorite, Signalement::calculerPriorite);
        Ui.colonne(colType, Signalement::getType);
        Ui.colonne(colTitre, Signalement::getTitre);
        Ui.colonne(colQuartier, Signalement::getQuartier);
        Ui.colonne(colTechnicien, s -> s.getTechnicienAssigne() == null ? null : s.getTechnicienAssigne().getNomComplet());
        Ui.colonne(colEcheance, s -> Ui.date(s.getEcheance()));
        tableEscalades.getSelectionModel().selectedItemProperty().addListener((o, avant, s) -> {
            details.setText(s == null ? "" : Ui.details(s));
            techniciens.getItems().setAll(s == null ? java.util.List.of()
                    : DataStore.get().getTechniciens(s.getSpecialiteRequise()));
        });
        quartier.getItems().setAll(DataStore.QUARTIERS);
        quartier.setValue(DataStore.QUARTIERS.get(0));
        quartier.valueProperty().addListener((o, avant, q) -> afficherStatistiques());
        rafraichir();
    }

    @FXML
    private void rafraichir() {
        tableEscalades.getItems().setAll(DataStore.get().getGestionnaire().trierParPriorite().stream()
                .filter(s -> s.getStatut() == StatutSignalement.ESCALADE).toList());
        Ui.afficherNotifications(notifications, responsable);
        afficherStatistiques();
    }

    private void afficherStatistiques() {
        GestionnaireSignalements g = DataStore.get().getGestionnaire();
        Map<StatutSignalement, Integer> stats = responsable.calculerStatistiques(g, quartier.getValue());
        graphique.getData().clear();
        int total = 0;
        for (Map.Entry<StatutSignalement, Integer> e : stats.entrySet()) {
            if (e.getValue() > 0) {
                graphique.getData().add(new PieChart.Data(e.getKey() + " (" + e.getValue() + ")", e.getValue()));
                total += e.getValue();
            }
        }
        resume.setText(total == 0 ? "Aucun signalement dans ce quartier."
                : total + " signalement(s) · " + responsable.calculerRetards(g, quartier.getValue())
                  + " en retard (échéance dépassée)");
    }

    @FXML
    private void reassigner() {
        Signalement s = tableEscalades.getSelectionModel().getSelectedItem();
        Technicien t = techniciens.getValue();
        if (s == null) {
            Ui.erreur("Sélectionnez un signalement escaladé.");
            return;
        }
        try {
            responsable.traiterEscalade(s, t);
        } catch (RuntimeException e) {
            Ui.erreur(e.getMessage());
            return;
        }
        Ui.sauvegarder();
        Ui.info("Signalement réassigné à " + t.getNomComplet() + ".");
        rafraichir();
    }

    @FXML
    private void toutMarquerLu() {
        responsable.getNotifications().forEach(Notification::marquerLue);
        Ui.sauvegarder();
        Ui.afficherNotifications(notifications, responsable);
    }

    @FXML
    private void allerAgent() {
        Main.changerEcran("espace_agent.fxml");
    }

    @FXML
    private void deconnexion() {
        Ui.deconnexion();
    }
}
