package sallahli.model;

// Squelette — à compléter par Amine
public abstract class Personnel extends Utilisateur {

    protected Personnel(String nom, String prenom, String email, String motDePasse, String telephone,
                        String matricule, String zone) {
        super(nom, prenom, email, motDePasse, telephone);
    }

    public String getMatricule() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setMatricule(String matricule) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getZone() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setZone(String zone) {
        throw new UnsupportedOperationException("À implémenter");
    }
}
