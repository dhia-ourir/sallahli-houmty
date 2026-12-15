package sallahli.model;

import java.util.EnumMap;
import java.util.Map;

public class Responsable extends Agent {
    private static final long serialVersionUID = 1L;

    public Responsable(String nom, String prenom, String email, String motDePasse, String telephone,
                       String matricule, String zone) {
        super(nom, prenom, email, motDePasse, telephone, matricule, zone);
    }

    /** Traiter une escalade revient à réassigner : l'intervention en cours est close et son technicien libéré. */
    public Intervention traiterEscalade(Signalement s, Technicien t) {
        verifierStatut(s, StatutSignalement.ESCALADE);
        verifierSpecialite(s, t);
        Intervention ancienne = s.getInterventionCourante();
        boolean ancienneActive = ancienne != null && !ancienne.estTerminee();
        if (!t.estDisponible() && !(ancienneActive && ancienne.getTechnicien() == t)) {
            throw new IllegalStateException("Le technicien " + t.getNomComplet() + " est indisponible.");
        }
        if (ancienneActive) {
            ancienne.terminer("Réassignée par le responsable " + getNomComplet() + ".");
            ancienne.getTechnicien().setDisponible(true);
        }
        return creerIntervention(s, t);
    }

    public Map<StatutSignalement, Integer> calculerStatistiques(GestionnaireSignalements g, String quartier) {
        Map<StatutSignalement, Integer> stats = new EnumMap<>(StatutSignalement.class);
        for (StatutSignalement st : StatutSignalement.values()) {
            stats.put(st, 0);
        }
        for (Signalement s : g.filtrerParQuartier(quartier)) {
            stats.merge(s.getStatut(), 1, Integer::sum);
        }
        return stats;
    }

    /** Signalements du quartier qui ont dépassé leur échéance (escaladés au moins une fois). */
    public int calculerRetards(GestionnaireSignalements g, String quartier) {
        return (int) g.filtrerParQuartier(quartier).stream().filter(Signalement::aEteEscalade).count();
    }

    @Override
    public String getRole() {
        return "RESPONSABLE";
    }
}
