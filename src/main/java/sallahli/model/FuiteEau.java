package sallahli.model;

public class FuiteEau extends Signalement {
    private static final long serialVersionUID = 1L;

    private boolean fuiteImportante;

    public FuiteEau(Citoyen auteur, String titre, String description, String adresse, boolean fuiteImportante) {
        super(auteur, titre, description, adresse);
        this.fuiteImportante = fuiteImportante;
    }

    @Override
    public int calculerPriorite() {
        return getNbVotes() * POIDS_VOTE + 25 + (fuiteImportante ? 40 : 0);
    }

    @Override
    public Specialite getSpecialiteRequise() {
        return Specialite.EAU;
    }

    @Override
    public String getType() {
        return "Fuite d'eau";
    }

    @Override
    public String getDetails() {
        return fuiteImportante ? "Fuite importante" : "Fuite légère";
    }

    public boolean isFuiteImportante() {
        return fuiteImportante;
    }
}
