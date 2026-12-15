package sallahli.model;

import sallahli.service.ServiceSmsSimule;

public class Citoyen extends Utilisateur {
    private static final long serialVersionUID = 1L;

    private String quartier;
    private boolean smsActive;

    public Citoyen(String nom, String prenom, String email, String motDePasse, String telephone, String quartier) {
        super(nom, prenom, email, motDePasse, telephone);
        this.quartier = quartier;
    }

    @Override
    public void recevoirNotification(String message) {
        super.recevoirNotification(message);
        if (smsActive) {
            ServiceSmsSimule.envoyer(getTelephone(), message);
        }
    }

    @Override
    public String getRole() {
        return "CITOYEN";
    }

    public String getQuartier() {
        return quartier;
    }

    public void setQuartier(String quartier) {
        this.quartier = quartier;
    }

    public boolean isSmsActive() {
        return smsActive;
    }

    public void setSmsActive(boolean smsActive) {
        this.smsActive = smsActive;
    }
}
