package sallahli.model;

// Squelette — à compléter par Anas
public class NidDePoule extends Signalement {

    public NidDePoule(Citoyen auteur, String titre, String description, String adresse, double profondeurCm) {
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

    public double getProfondeurCm() {
        throw new UnsupportedOperationException("À implémenter");
    }
}
