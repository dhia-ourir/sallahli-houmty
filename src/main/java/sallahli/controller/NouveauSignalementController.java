package sallahli.controller;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import sallahli.Main;
import sallahli.model.Citoyen;
import sallahli.model.DepotDechets;
import sallahli.model.FuiteEau;
import sallahli.model.NidDePoule;
import sallahli.model.PanneEclairage;
import sallahli.model.Signalement;
import sallahli.service.DataStore;
import sallahli.service.Session;

import java.util.Map;

public class NouveauSignalementController {
    @FXML private ComboBox<String> type;
    @FXML private TextField titre;
    @FXML private TextArea description;
    @FXML private TextField adresse;
    @FXML private Node boxProfondeur;
    @FXML private Node boxLampadaires;
    @FXML private Node boxFuite;
    @FXML private Node boxDechets;
    @FXML private TextField profondeur;
    @FXML private Spinner<Integer> nbLampadaires;
    @FXML private CheckBox fuiteImportante;
    @FXML private CheckBox dechetsDangereux;
    @FXML private CheckBox sms;

    private Citoyen citoyen;
    private Map<String, Node> champsParType;

    @FXML
    private void initialize() {
        citoyen = (Citoyen) Session.getUtilisateur();
        champsParType = Map.of("Nid-de-poule", boxProfondeur, "Panne d'éclairage", boxLampadaires,
                "Fuite d'eau", boxFuite, "Dépôt de déchets", boxDechets);
        type.getItems().setAll("Nid-de-poule", "Panne d'éclairage", "Fuite d'eau", "Dépôt de déchets");
        type.valueProperty().addListener((o, avant, t) -> afficherChampDuType(t));
        nbLampadaires.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 50, 1));
        sms.setSelected(citoyen.isSmsActive());
        afficherChampDuType(null);
    }

    private void afficherChampDuType(String t) {
        champsParType.forEach((nomType, champ) -> {
            champ.setVisible(nomType.equals(t));
            champ.setManaged(nomType.equals(t));
        });
    }

    @FXML
    private void envoyer() {
        if (type.getValue() == null) {
            Ui.erreur("Choisissez le type de problème.");
            return;
        }
        Signalement s;
        try {
            s = creer(type.getValue());
        } catch (IllegalArgumentException e) {
            Ui.erreur(e.getMessage());
            return;
        }
        citoyen.setSmsActive(sms.isSelected());
        DataStore.get().getGestionnaire().ajouter(s);
        Ui.sauvegarder();
        Ui.info("Signalement enregistré. Échéance : " + Ui.date(s.getEcheance()) + ".");
        Main.changerEcran("mes_signalements.fxml");
    }

    private Signalement creer(String t) {
        String ti = titre.getText();
        String de = description.getText();
        String ad = adresse.getText();
        return switch (t) {
            case "Nid-de-poule" -> new NidDePoule(citoyen, ti, de, ad, lireProfondeur());
            case "Panne d'éclairage" -> new PanneEclairage(citoyen, ti, de, ad, nbLampadaires.getValue());
            case "Fuite d'eau" -> new FuiteEau(citoyen, ti, de, ad, fuiteImportante.isSelected());
            case "Dépôt de déchets" -> new DepotDechets(citoyen, ti, de, ad, dechetsDangereux.isSelected());
            default -> throw new IllegalArgumentException("Type inconnu : " + t);
        };
    }

    private double lireProfondeur() {
        try {
            return Double.parseDouble(profondeur.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("La profondeur du trou doit être un nombre (en cm).");
        }
    }

    @FXML
    private void annuler() {
        Main.changerEcran("fil_quartier.fxml");
    }
}
