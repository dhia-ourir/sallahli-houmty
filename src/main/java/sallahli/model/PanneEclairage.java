package sallahli.model;

// Squelette — à compléter par Anas
public class PanneEclairage extends Signalement {

    public PanneEclairage(Citoyen auteur, String titre, String description, String adresse, int nbLampadaires) {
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

    public int getNbLampadaires() {
        throw new UnsupportedOperationException("À implémenter");
    }
}
