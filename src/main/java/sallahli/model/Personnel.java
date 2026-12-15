package sallahli.model;

public abstract class Personnel extends Utilisateur {
    private static final long serialVersionUID = 1L;

    private String matricule;
    private String zone;

    protected Personnel(String nom, String prenom, String email, String motDePasse, String telephone,
                        String matricule, String zone) {
        super(nom, prenom, email, motDePasse, telephone);
        this.matricule = matricule;
        this.zone = zone;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }
}
