package sallahli.model;

// Squelette — à compléter par Dhia
public class Citoyen extends Utilisateur {

    public Citoyen(String nom, String prenom, String email, String motDePasse, String telephone, String quartier) {
        super(nom, prenom, email, motDePasse, telephone);
    }

    @Override
    public void recevoirNotification(String message) {
        throw new UnsupportedOperationException("À implémenter");
    }

    @Override
    public String getRole() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getQuartier() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setQuartier(String quartier) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public boolean isSmsActive() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setSmsActive(boolean smsActive) {
        throw new UnsupportedOperationException("À implémenter");
    }
}
