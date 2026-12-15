package sallahli.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Intervention implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int prochainId = 1;

    private final int id;
    private final LocalDateTime dateAssignation;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
    private String compteRendu;
    private final Signalement signalement;
    private final Technicien technicien;
    private final Agent agent;

    public Intervention(Signalement signalement, Technicien technicien, Agent agent) {
        this.id = prochainId++;
        this.signalement = signalement;
        this.technicien = technicien;
        this.agent = agent;
        this.dateAssignation = LocalDateTime.now();
    }

    public void demarrer() {
        if (estTerminee()) {
            throw new IllegalStateException("Cette intervention est déjà terminée.");
        }
        if (dateDebut != null) {
            throw new IllegalStateException("Cette intervention est déjà démarrée.");
        }
        dateDebut = LocalDateTime.now();
    }

    public void terminer(String compteRendu) {
        if (estTerminee()) {
            throw new IllegalStateException("Cette intervention est déjà terminée.");
        }
        this.compteRendu = compteRendu;
        dateFin = LocalDateTime.now();
    }

    public boolean estTerminee() {
        return dateFin != null;
    }

    public static void initialiserProchainId(int id) {
        prochainId = id;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getDateAssignation() {
        return dateAssignation;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public String getCompteRendu() {
        return compteRendu;
    }

    public Signalement getSignalement() {
        return signalement;
    }

    public Technicien getTechnicien() {
        return technicien;
    }

    public Agent getAgent() {
        return agent;
    }
}
