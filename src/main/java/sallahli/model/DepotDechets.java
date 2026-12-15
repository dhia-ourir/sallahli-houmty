package sallahli.model;

// Squelette — à compléter par Anas
public class DepotDechets extends Signalement {

    public DepotDechets(Citoyen auteur, String titre, String description, String adresse, boolean dechetsDangereux) {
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

    public boolean isDechetsDangereux() {
        throw new UnsupportedOperationException("À implémenter");
    }
}
