package sallahli.model;

public class PanneEclairage extends Signalement {
    private static final long serialVersionUID = 1L;

    private int nbLampadaires;

    public PanneEclairage(Citoyen auteur, String titre, String description, String adresse, int nbLampadaires) {
        super(auteur, titre, description, adresse);
        if (nbLampadaires < 1) {
            throw new IllegalArgumentException("Indiquez au moins un lampadaire en panne.");
        }
        this.nbLampadaires = nbLampadaires;
    }

    @Override
    public int calculerPriorite() {
        return getNbVotes() * POIDS_VOTE + 15 + 5 * Math.min(nbLampadaires, 10);
    }

    @Override
    public Specialite getSpecialiteRequise() {
        return Specialite.ECLAIRAGE;
    }

    @Override
    public String getType() {
        return "Panne d'éclairage";
    }

    @Override
    public String getDetails() {
        return "Lampadaires en panne : " + nbLampadaires;
    }

    public int getNbLampadaires() {
        return nbLampadaires;
    }
}
