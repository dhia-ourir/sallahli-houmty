package sallahli.model;

import sallahli.interfaces.Notifiable;

import java.io.Serializable;
import java.util.List;

// Squelette — à compléter par Dhia
public abstract class Utilisateur implements Notifiable, Serializable {

    protected Utilisateur(String nom, String prenom, String email, String motDePasse, String telephone) {
    }

    public boolean seConnecter(String email, String mdp) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public abstract String getRole();

    @Override
    public void recevoirNotification(String message) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setMotDePasse(String mdp) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static void initialiserProchainId(int id) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public List<Notification> getNotifications() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public long getNbNotificationsNonLues() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getNomComplet() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public int getId() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getNom() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setNom(String nom) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getPrenom() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setPrenom(String prenom) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getEmail() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getTelephone() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setTelephone(String telephone) {
        throw new UnsupportedOperationException("À implémenter");
    }
}
