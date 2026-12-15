package sallahli.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import sallahli.Main;
import sallahli.model.Agent;
import sallahli.model.Responsable;
import sallahli.model.Signalement;
import sallahli.model.StatutSignalement;
import sallahli.model.Technicien;
import sallahli.service.DataStore;
import sallahli.service.Session;

import java.util.List;

public class EspaceAgentController {
    @FXML private Label utilisateur;
    @FXML private Button boutonResponsable;
    @FXML private TableView<Signalement> tableNouveaux;
    @FXML private TableColumn<Signalement, String> colNType;
    @FXML private TableColumn<Signalement, String> colNTitre;
    @FXML private TableColumn<Signalement, String> colNQuartier;
    @FXML private TableColumn<Signalement, String> colNAuteur;
    @FXML private TableColumn<Signalement, String> colNDate;
    @FXML private Label detailsNouveau;
    @FXML private TextField motif;
    @FXML private TableView<Signalement> tableValides;
    @FXML private TableColumn<Signalement, String> colVPriorite;
    @FXML private TableColumn<Signalement, String> colVType;
    @FXML private TableColumn<Signalement, String> colVTitre;
    @FXML private TableColumn<Signalement, String> colVQuartier;
    @FXML private TableColumn<Signalement, String> colVSpecialite;
    @FXML private TableColumn<Signalement, String> colVTemps;
    @FXML private Label detailsValide;
    @FXML private ComboBox<Technicien> techniciens;
    @FXML private Label messageTechniciens;

    private Agent agent;

    @FXML
    private void initialize() {
        agent = (Agent) Session.getUtilisateur();
        utilisateur.setText(agent.getNomComplet() + " · " + (agent instanceof Responsable ? "Responsable" : "Agent municipal")
                + " · zone " + agent.getZone());
        boutonResponsable.setVisible(agent instanceof Responsable);
        boutonResponsable.setManaged(agent instanceof Responsable);
        Ui.colonne(colNType, Signalement::getType);
        Ui.colonne(colNTitre, Signalement::getTitre);
        Ui.colonne(colNQuartier, Signalement::getQuartier);
        Ui.colonne(colNAuteur, s -> s.getAuteur().getNomComplet());
        Ui.colonne(colNDate, s -> Ui.date(s.getDateCreation()));
        Ui.colonne(colVPriorite, Signalement::calculerPriorite);
        Ui.colonne(colVType, Signalement::getType);
        Ui.colonne(colVTitre, Signalement::getTitre);
        Ui.colonne(colVQuartier, Signalement::getQuartier);
        Ui.colonne(colVSpecialite, Signalement::getSpecialiteRequise);
        Ui.colonne(colVTemps, Ui::tempsRestant);
        tableNouveaux.getSelectionModel().selectedItemProperty().addListener((o, avant, s) ->
                detailsNouveau.setText(s == null ? "" : Ui.details(s)));
        tableValides.getSelectionModel().selectedItemProperty().addListener((o, avant, s) -> afficherTechniciens(s));
        Ui.chaqueSeconde(tableValides, tableValides::refresh);
        rafraichir();
    }

    @FXML
    private void rafraichir() {
        List<Signalement> parPriorite = DataStore.get().getGestionnaire().trierParPriorite();
        tableNouveaux.getItems().setAll(parPriorite.stream()
                .filter(s -> s.getStatut() == StatutSignalement.NOUVEAU).toList());
        tableValides.getItems().setAll(parPriorite.stream()
                .filter(s -> s.getStatut() == StatutSignalement.VALIDE).toList());
        afficherTechniciens(null);
    }

    /** Techniciens de la spécialité requise (appel polymorphe de getSpecialiteRequise). */
    private void afficherTechniciens(Signalement s) {
        detailsValide.setText(s == null ? "" : Ui.details(s));
        if (s == null) {
            techniciens.getItems().clear();
            messageTechniciens.setText("Sélectionnez un signalement validé.");
            return;
        }
        List<Technicien> liste = DataStore.get().getTechniciens(s.getSpecialiteRequise());
        techniciens.getItems().setAll(liste);
        boolean aucunDisponible = liste.stream().noneMatch(Technicien::estDisponible);
        messageTechniciens.setText(aucunDisponible
                ? "Aucun technicien en " + s.getSpecialiteRequise() + " n'est disponible : le signalement reste en"
                  + " attente et sera escaladé à son échéance s'il n'est pas traité."
                : "Spécialité requise : " + s.getSpecialiteRequise() + ".");
    }

    @FXML
    private void valider() {
        Signalement s = tableNouveaux.getSelectionModel().getSelectedItem();
        if (s == null) {
            Ui.erreur("Sélectionnez un nouveau signalement.");
            return;
        }
        try {
            agent.validerSignalement(s);
        } catch (RuntimeException e) {
            Ui.erreur(e.getMessage());
            return;
        }
        Ui.sauvegarder();
        rafraichir();
    }

    @FXML
    private void rejeter() {
        Signalement s = tableNouveaux.getSelectionModel().getSelectedItem();
        if (s == null) {
            Ui.erreur("Sélectionnez un nouveau signalement.");
            return;
        }
        try {
            agent.rejeterSignalement(s, motif.getText());
        } catch (RuntimeException e) {
            Ui.erreur(e.getMessage());
            return;
        }
        motif.clear();
        Ui.sauvegarder();
        rafraichir();
    }

    @FXML
    private void assigner() {
        Signalement s = tableValides.getSelectionModel().getSelectedItem();
        Technicien t = techniciens.getValue();
        if (s == null) {
            Ui.erreur("Sélectionnez un signalement validé.");
            return;
        }
        try {
            agent.assignerTechnicien(s, t);
        } catch (RuntimeException e) {
            Ui.erreur(e.getMessage());
            return;
        }
        Ui.sauvegarder();
        Ui.info("Intervention créée : " + t.getNomComplet() + " et l'auteur du signalement ont été notifiés.");
        rafraichir();
    }

    @FXML
    private void allerResponsable() {
        Main.changerEcran("espace_responsable.fxml");
    }

    @FXML
    private void deconnexion() {
        Ui.deconnexion();
    }
}
