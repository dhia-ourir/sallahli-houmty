package sallahli.model;

public class DepotDechets extends Signalement {
    private static final long serialVersionUID = 1L;

    private boolean dechetsDangereux;

    public DepotDechets(Citoyen auteur, String titre, String description, String adresse, boolean dechetsDangereux) {
        super(auteur, titre, description, adresse);
        this.dechetsDangereux = dechetsDangereux;
    }

    @Override
    public int calculerPriorite() {
        return getNbVotes() * POIDS_VOTE + 10 + (dechetsDangereux ? 40 : 0);
    }

    @Override
    public Specialite getSpecialiteRequise() {
        return Specialite.PROPRETE;
    }

    @Override
    public String getType() {
        return "Dépôt de déchets";
    }

    @Override
    public String getDetails() {
        return dechetsDangereux ? "Déchets dangereux" : "Déchets ordinaires";
    }

    public boolean isDechetsDangereux() {
        return dechetsDangereux;
    }
}
