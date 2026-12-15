package sallahli.model;

public class Agent extends Personnel {
    private static final long serialVersionUID = 1L;

    public Agent(String nom, String prenom, String email, String motDePasse, String telephone,
                 String matricule, String zone) {
        super(nom, prenom, email, motDePasse, telephone, matricule, zone);
    }

    public void validerSignalement(Signalement s) {
        verifierStatut(s, StatutSignalement.NOUVEAU);
        s.changerStatut(StatutSignalement.VALIDE);
    }

    public void rejeterSignalement(Signalement s, String motif) {
        verifierStatut(s, StatutSignalement.NOUVEAU);
        if (motif == null || motif.isBlank()) {
            throw new IllegalArgumentException("Le motif du rejet est obligatoire.");
        }
        s.setMotifRejet(motif.trim());
        s.changerStatut(StatutSignalement.REJETE);
    }

    public Intervention assignerTechnicien(Signalement s, Technicien t) {
        verifierStatut(s, StatutSignalement.VALIDE);
        return creerIntervention(s, t);
    }

    /** RG5 : technicien disponible et de la spécialité requise par le type du problème. */
    protected Intervention creerIntervention(Signalement s, Technicien t) {
        verifierSpecialite(s, t);
        if (!t.estDisponible()) {
            throw new IllegalStateException("Le technicien " + t.getNomComplet() + " est indisponible.");
        }
        Intervention i = new Intervention(s, t, this);
        s.ajouterIntervention(i);
        t.ajouterIntervention(i);
        t.setDisponible(false);
        t.recevoirNotification("Nouvelle intervention : « " + s.getTitre() + " », " + s.getAdresse()
                + " (" + s.getQuartier() + ").");
        return i;
    }

    protected static void verifierSpecialite(Signalement s, Technicien t) {
        if (t == null) {
            throw new IllegalArgumentException("Choisissez un technicien.");
        }
        if (t.getSpecialite() != s.getSpecialiteRequise()) {
            throw new IllegalArgumentException("Ce problème demande un technicien en "
                    + s.getSpecialiteRequise() + ", pas en " + t.getSpecialite() + ".");
        }
    }

    protected static void verifierStatut(Signalement s, StatutSignalement attendu) {
        if (s.getStatut() != attendu) {
            throw new IllegalStateException("Le signalement doit être à l'état « " + attendu
                    + " » (état actuel : « " + s.getStatut() + " »).");
        }
    }

    @Override
    public String getRole() {
        return "AGENT";
    }
}
