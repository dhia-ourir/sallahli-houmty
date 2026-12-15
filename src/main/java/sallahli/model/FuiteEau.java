package sallahli.model;

// Squelette — à compléter par Anas
public class FuiteEau extends Signalement {

    public FuiteEau(Citoyen auteur, String titre, String description, String adresse, boolean fuiteImportante) {
        super(auteur, titre, description, adresse);
    }

    @Override
    public int calculerPriorite() {
        throw new UnsupportedOperationException("À implémenter");
    }

    @Override
    public Specialite getSpecialiteRequise() {
        throw new UnsupportedOperationException("À implémenter");
    }

    @Override
    public String getType() {
        throw new UnsupportedOperationException("À implémenter");
    }

    @Override
    public String getDetails() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public boolean isFuiteImportante() {
        throw new UnsupportedOperationException("À implémenter");
    }
}
