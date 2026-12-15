package sallahli.controller;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import sallahli.Main;
import sallahli.model.Citoyen;
import sallahli.model.GestionnaireSignalements;
import sallahli.model.Utilisateur;
import sallahli.service.DataStore;
import sallahli.service.Session;

public class ConnexionController {
    @FXML private TextField emailConnexion;
    @FXML private PasswordField mdpConnexion;
    @FXML private TextField nom;
    @FXML private TextField prenom;
    @FXML private TextField email;
    @FXML private TextField telephone;
    @FXML private ComboBox<String> quartier;
    @FXML private PasswordField mdp;
    @FXML private PasswordField mdpConfirmation;
    @FXML private CheckBox modeDemo;

    @FXML
    private void initialize() {
        quartier.getItems().setAll(DataStore.QUARTIERS);
        modeDemo.setSelected(GestionnaireSignalements.DELAI_DEMO.equals(DataStore.get().getGestionnaire().getDelai()));
    }

    @FXML
    private void seConnecter() {
        Utilisateur u = DataStore.get().trouverParEmail(emailConnexion.getText());
        if (u == null || !u.seConnecter(emailConnexion.getText(), mdpConnexion.getText())) {
            Ui.erreur("E-mail ou mot de passe incorrect.");
            return;
        }
        ouvrirEspace(u);
    }

    @FXML
    private void sInscrire() {
        String erreur = verifierInscription();
        if (erreur != null) {
            Ui.erreur(erreur);
            return;
        }
        Citoyen c = new Citoyen(nom.getText().trim(), prenom.getText().trim(), email.getText().trim(),
                mdp.getText(), telephone.getText().trim(), quartier.getValue());
        DataStore.get().ajouterUtilisateur(c);
        Ui.sauvegarder();
        ouvrirEspace(c);
    }

    private String verifierInscription() {
        for (TextField champ : new TextField[]{nom, prenom, email, telephone, mdp}) {
            if (champ.getText() == null || champ.getText().isBlank()) {
                return "Tous les champs sont obligatoires.";
            }
        }
        if (quartier.getValue() == null) {
            return "Choisissez votre quartier.";
        }
        if (!email.getText().trim().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            return "Adresse e-mail invalide.";
        }
        if (!telephone.getText().trim().matches("\\d{8}")) {
            return "Le téléphone doit contenir 8 chiffres.";
        }
        if (mdp.getText().length() < 4) {
            return "Le mot de passe doit contenir au moins 4 caractères.";
        }
        if (!mdp.getText().equals(mdpConfirmation.getText())) {
            return "Les deux mots de passe ne correspondent pas.";
        }
        if (DataStore.get().trouverParEmail(email.getText()) != null) {
            return "Un compte existe déjà avec cet e-mail.";
        }
        return null;
    }

    @FXML
    private void changerModeDemo() {
        DataStore.get().getGestionnaire().setDelai(modeDemo.isSelected()
                ? GestionnaireSignalements.DELAI_DEMO : GestionnaireSignalements.DELAI_NORMAL);
        Ui.sauvegarder();
    }

    /** getRole() oriente vers l'espace du rôle (polymorphisme). */
    private static void ouvrirEspace(Utilisateur u) {
        Session.ouvrir(u);
        Main.changerEcran(switch (u.getRole()) {
            case "CITOYEN" -> "fil_quartier.fxml";
            case "AGENT" -> "espace_agent.fxml";
            case "RESPONSABLE" -> "espace_responsable.fxml";
            case "TECHNICIEN" -> "espace_technicien.fxml";
            default -> throw new IllegalStateException("Rôle inconnu : " + u.getRole());
        });
    }
}
