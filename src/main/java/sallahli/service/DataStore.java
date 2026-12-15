package sallahli.service;

import sallahli.model.GestionnaireSignalements;
import sallahli.model.Responsable;
import sallahli.model.Signalement;
import sallahli.model.Specialite;
import sallahli.model.Technicien;
import sallahli.model.Utilisateur;

import java.io.Serializable;
import java.util.List;

// Squelette — à compléter par Ahmed Yassine
public class DataStore implements Serializable {
    public static final List<String> QUARTIERS = List.of("Ennasr", "La Marsa", "El Menzah", "Le Bardo");

    public static DataStore get() {
        throw new UnsupportedOperationException("À implémenter");
    }

    /** Renvoie un avertissement à afficher, ou null. */
    public static String charger() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static void sauvegarder() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public List<Signalement> verifierDelais() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public Utilisateur trouverParEmail(String email) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void ajouterUtilisateur(Utilisateur u) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public List<Technicien> getTechniciens(Specialite specialite) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public List<Responsable> getResponsables() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public List<Utilisateur> getUtilisateurs() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public GestionnaireSignalements getGestionnaire() {
        throw new UnsupportedOperationException("À implémenter");
    }
}
