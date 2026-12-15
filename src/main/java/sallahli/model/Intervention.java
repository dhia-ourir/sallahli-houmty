package sallahli.model;

import java.io.Serializable;
import java.time.LocalDateTime;

// Squelette — à compléter par Amine
public class Intervention implements Serializable {

    public Intervention(Signalement signalement, Technicien technicien, Agent agent) {
    }

    public void demarrer() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void terminer(String compteRendu) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public boolean estTerminee() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static void initialiserProchainId(int id) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public int getId() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public LocalDateTime getDateAssignation() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public LocalDateTime getDateDebut() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public LocalDateTime getDateFin() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getCompteRendu() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public Signalement getSignalement() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public Technicien getTechnicien() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public Agent getAgent() {
        throw new UnsupportedOperationException("À implémenter");
    }
}
