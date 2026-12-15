package sallahli.model;

import java.util.Map;

// Squelette — à compléter par Elaa
public class Responsable extends Agent {

    public Responsable(String nom, String prenom, String email, String motDePasse, String telephone,
                       String matricule, String zone) {
        super(nom, prenom, email, motDePasse, telephone, matricule, zone);
    }

    public Intervention traiterEscalade(Signalement s, Technicien t) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public Map<StatutSignalement, Integer> calculerStatistiques(GestionnaireSignalements g, String quartier) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public int calculerRetards(GestionnaireSignalements g, String quartier) {
        throw new UnsupportedOperationException("À implémenter");
    }

    @Override
    public String getRole() {
        throw new UnsupportedOperationException("À implémenter");
    }
}
