package sallahli.model;

import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

// Squelette — à compléter par Elaa
public class GestionnaireSignalements implements Serializable {
    public static final Duration DELAI_NORMAL = Duration.ofHours(48);
    public static final Duration DELAI_DEMO = Duration.ofMinutes(2);

    public void ajouter(Signalement s) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public List<Signalement> trierParPriorite() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public List<Signalement> filtrerParQuartier(String q) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public List<Signalement> verifierDelais(LocalDateTime maintenant) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public List<Signalement> getSignalements() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public Duration getDelai() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setDelai(Duration delai) {
        throw new UnsupportedOperationException("À implémenter");
    }
}
