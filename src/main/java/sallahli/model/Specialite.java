package sallahli.model;

public enum Specialite {
    VOIRIE("Voirie"),
    ECLAIRAGE("Éclairage"),
    EAU("Eau"),
    PROPRETE("Propreté");

    private final String libelle;

    Specialite(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
