package sallahli.model;

// Squelette — à compléter par Amine
public class Agent extends Personnel {

    public Agent(String nom, String prenom, String email, String motDePasse, String telephone,
                 String matricule, String zone) {
        super(nom, prenom, email, motDePasse, telephone, matricule, zone);
    }

    public void validerSignalement(Signalement s) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void rejeterSignalement(Signalement s, String motif) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public Intervention assignerTechnicien(Signalement s, Technicien t) {
        throw new UnsupportedOperationException("À implémenter");
    }

    /** RG5 — utilisée aussi par Responsable. */
    protected Intervention creerIntervention(Signalement s, Technicien t) {
        throw new UnsupportedOperationException("À implémenter");
    }

    protected static void verifierSpecialite(Signalement s, Technicien t) {
        throw new UnsupportedOperationException("À implémenter");
    }

    protected static void verifierStatut(Signalement s, StatutSignalement attendu) {
        throw new UnsupportedOperationException("À implémenter");
    }

    @Override
    public String getRole() {
        throw new UnsupportedOperationException("À implémenter");
    }
}
