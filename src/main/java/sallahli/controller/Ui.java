package sallahli.controller;

import javafx.scene.Node;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import sallahli.model.Notification;
import sallahli.model.Signalement;
import sallahli.model.Utilisateur;

import java.time.LocalDateTime;
import java.util.function.Function;

// Squelette — à compléter par Dhia (outils partagés par tous les contrôleurs)
public final class Ui {

    private Ui() {
    }

    public static void info(String message) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static void erreur(String message) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static boolean sauvegarder() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static void deconnexion() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static <T> void colonne(TableColumn<T, String> colonne, Function<T, Object> valeur) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static String date(LocalDateTime d) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static String details(Signalement s) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static String tempsRestant(Signalement s) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static void chaqueSeconde(Node noeud, Runnable action) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static void afficherNotifications(ListView<Notification> liste, Utilisateur u) {
        throw new UnsupportedOperationException("À implémenter");
    }
}
