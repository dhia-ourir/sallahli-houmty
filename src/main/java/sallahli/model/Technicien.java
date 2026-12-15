package sallahli.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Technicien extends Personnel {
    private static final long serialVersionUID = 1L;

    private Specialite specialite;
    private boolean disponible = true;
    private final List<Intervention> interventions = new ArrayList<>();

    public Technicien(String nom, String prenom, String email, String motDePasse, String telephone,
                      String matricule, String zone, Specialite specialite) {
        super(nom, prenom, email, motDePasse, telephone, matricule, zone);
        this.specialite = specialite;
    }

    public boolean estDisponible() {
        return disponible;
    }

    public void demarrer(Intervention i) {
        verifierProprietaire(i);
        i.demarrer();
        i.getSignalement().changerStatut(StatutSignalement.EN_COURS);
    }

    public void terminer(Intervention i, String compteRendu) {
        verifierProprietaire(i);
        if (i.getDateDebut() == null) {
            throw new IllegalStateException("Démarrez l'intervention avant de la clôturer.");
        }
        if (compteRendu == null || compteRendu.isBlank()) {
            throw new IllegalArgumentException("Le compte rendu est obligatoire.");
        }
        i.terminer(compteRendu.trim());
        i.getSignalement().changerStatut(StatutSignalement.RESOLU);
        disponible = true;
    }

    private void verifierProprietaire(Intervention i) {
        if (i == null || i.getTechnicien() != this) {
            throw new IllegalArgumentException("Cette intervention n'est pas la vôtre.");
        }
    }

    void ajouterIntervention(Intervention i) {
        interventions.add(i);
    }

    public List<Intervention> getInterventions() {
        return Collections.unmodifiableList(interventions);
    }

    @Override
    public String getRole() {
        return "TECHNICIEN";
    }

    public Specialite getSpecialite() {
        return specialite;
    }

    public void setSpecialite(Specialite specialite) {
        this.specialite = specialite;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return getNomComplet() + " — " + specialite + (disponible ? " (disponible)" : " (indisponible)");
    }
}
