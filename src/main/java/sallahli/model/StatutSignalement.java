package sallahli.model;

public enum StatutSignalement {
    NOUVEAU("Nouveau"),
    VALIDE("Validé"),
    ASSIGNE("Assigné"),
    EN_COURS("En cours"),
    RESOLU("Résolu"),
    REJETE("Rejeté"),
    ESCALADE("Escaladé");

    private final String libelle;

    StatutSignalement(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
