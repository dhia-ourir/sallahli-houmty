package sallahli.model;

public class NidDePoule extends Signalement {
    private static final long serialVersionUID = 1L;

    private double profondeurCm;

    public NidDePoule(Citoyen auteur, String titre, String description, String adresse, double profondeurCm) {
        super(auteur, titre, description, adresse);
        if (profondeurCm <= 0) {
            throw new IllegalArgumentException("La profondeur du trou doit être positive.");
        }
        this.profondeurCm = profondeurCm;
    }

    @Override
    public int calculerPriorite() {
        return getNbVotes() * POIDS_VOTE + 20 + (int) Math.min(profondeurCm, 30);
    }

    @Override
    public Specialite getSpecialiteRequise() {
        return Specialite.VOIRIE;
    }

    @Override
    public String getType() {
        return "Nid-de-poule";
    }

    @Override
    public String getDetails() {
        return "Profondeur : " + profondeurCm + " cm";
    }

    public double getProfondeurCm() {
        return profondeurCm;
    }
}
