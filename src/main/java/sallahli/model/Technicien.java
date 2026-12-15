package sallahli.model;

import java.util.List;

// Squelette — à compléter par Amine
public class Technicien extends Personnel {

    public Technicien(String nom, String prenom, String email, String motDePasse, String telephone,
                      String matricule, String zone, Specialite specialite) {
        super(nom, prenom, email, motDePasse, telephone, matricule, zone);
    }

    public boolean estDisponible() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void demarrer(Intervention i) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void terminer(Intervention i, String compteRendu) {
        throw new UnsupportedOperationException("À implémenter");
    }

    void ajouterIntervention(Intervention i) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public List<Intervention> getInterventions() {
        throw new UnsupportedOperationException("À implémenter");
    }

    @Override
    public String getRole() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public Specialite getSpecialite() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setSpecialite(Specialite specialite) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setDisponible(boolean disponible) {
        throw new UnsupportedOperationException("À implémenter");
    }
}
