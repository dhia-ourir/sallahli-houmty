package sallahli.controller;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import sallahli.Main;
import sallahli.model.Intervention;
import sallahli.model.Notification;
import sallahli.model.Signalement;
import sallahli.model.StatutSignalement;
import sallahli.model.Utilisateur;
import sallahli.service.DataStore;
import sallahli.service.Session;

import java.io.UncheckedIOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.function.Function;

/** Petits outils partagés par les contrôleurs. */
public final class Ui {
    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private Ui() {
    }

    public static void info(String message) {
        new Alert(Alert.AlertType.INFORMATION, message).showAndWait();
    }

    public static void erreur(String message) {
        Alert a = new Alert(Alert.AlertType.ERROR, message);
        a.setHeaderText("Action impossible");
        a.showAndWait();
    }

    /** Sauvegarde après chaque action ; avertit l'utilisateur si le disque refuse. */
    public static boolean sauvegarder() {
        try {
            DataStore.sauvegarder();
            return true;
        } catch (UncheckedIOException e) {
            erreur(e.getMessage() + "\n" + e.getCause().getMessage());
            return false;
        }
    }

    public static void deconnexion() {
        Session.fermer();
        Main.changerEcran("connexion.fxml");
    }

    public static <T> void colonne(TableColumn<T, String> colonne, Function<T, Object> valeur) {
        colonne.setCellValueFactory(c -> {
            Object v = valeur.apply(c.getValue());
            return new SimpleStringProperty(v == null ? "—" : v.toString());
        });
    }

    public static String date(LocalDateTime d) {
        return d == null ? "—" : FORMAT_DATE.format(d);
    }

    /** Fiche texte d'un signalement, affichée sous les tableaux. */
    public static String details(Signalement s) {
        StringBuilder b = new StringBuilder()
                .append(s.getType()).append(" · ").append(s.getDetails()).append(" · priorité ")
                .append(s.calculerPriorite()).append(" · ").append(s.getNbVotes()).append(" vote(s)\n")
                .append(s.getAdresse()).append(" (").append(s.getQuartier()).append(") · signalé par ")
                .append(s.getAuteur().getNomComplet()).append(" le ").append(date(s.getDateCreation()))
                .append(" · échéance ").append(date(s.getEcheance())).append("\n")
                .append(s.getDescription());
        if (s.getMotifRejet() != null) {
            b.append("\nMotif du rejet : ").append(s.getMotifRejet());
        }
        Intervention i = s.getInterventionCourante();
        if (i != null && i.getCompteRendu() != null) {
            b.append("\nCompte rendu : ").append(i.getCompteRendu());
        }
        return b.toString();
    }

    /** Compte à rebours jusqu'à l'échéance, ou l'état final du signalement. */
    public static String tempsRestant(Signalement s) {
        StatutSignalement st = s.getStatut();
        if (st == StatutSignalement.RESOLU || st == StatutSignalement.REJETE) {
            return "—";
        }
        Duration reste = Duration.between(LocalDateTime.now(), s.getEcheance());
        if (reste.isNegative()) {
            return s.aEteEscalade() ? "Escaladé" : "Échéance dépassée";
        }
        long secondes = reste.getSeconds();
        String hms = String.format("%02d h %02d min %02d s", secondes / 3600 % 24, secondes / 60 % 60, secondes % 60);
        return secondes >= 86400 ? secondes / 86400 + " j " + hms : hms;
    }

    /** Lance une action chaque seconde tant que le nœud est affiché (compte à rebours). */
    public static void chaqueSeconde(Node noeud, Runnable action) {
        Timeline t = new Timeline(new KeyFrame(javafx.util.Duration.seconds(1), e -> action.run()));
        t.setCycleCount(Animation.INDEFINITE);
        t.play();
        noeud.sceneProperty().addListener((obs, avant, apres) -> {
            if (apres == null) {
                t.stop();
            }
        });
    }

    /** Affiche les notifications d'un utilisateur, les non lues marquées d'un point. */
    public static void afficherNotifications(ListView<Notification> liste, Utilisateur u) {
        liste.setCellFactory(l -> new ListCell<>() {
            @Override
            protected void updateItem(Notification n, boolean vide) {
                super.updateItem(n, vide);
                setText(vide || n == null ? null
                        : (n.isLue() ? "   " : "●  ") + date(n.getDate()) + " — " + n.getMessage());
            }
        });
        liste.getItems().setAll(u.getNotifications());
        Collections.reverse(liste.getItems());
    }
}
