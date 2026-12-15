package sallahli.model;

import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class GestionnaireSignalements implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final Duration DELAI_NORMAL = Duration.ofHours(48);
    public static final Duration DELAI_DEMO = Duration.ofMinutes(2);

    private Duration delai = DELAI_NORMAL;
    private final List<Signalement> signalements = new ArrayList<>();

    /** RG2 : l'échéance est la date de création plus le délai. */
    public void ajouter(Signalement s) {
        s.setEcheance(s.getDateCreation().plus(delai));
        signalements.add(s);
    }

    /** Priorité décroissante (appel polymorphe de calculerPriorite), puis le plus ancien d'abord. */
    public List<Signalement> trierParPriorite() {
        List<Signalement> tries = new ArrayList<>(signalements);
        tries.sort(Comparator.comparingInt(Signalement::calculerPriorite).reversed()
                .thenComparing(Signalement::getDateCreation));
        return tries;
    }

    public List<Signalement> filtrerParQuartier(String q) {
        List<Signalement> resultat = new ArrayList<>();
        for (Signalement s : signalements) {
            if (s.getQuartier().equals(q)) {
                resultat.add(s);
            }
        }
        return resultat;
    }

    /** Escalade les signalements en retard et les renvoie, pour que les responsables soient notifiés (RG3). */
    public List<Signalement> verifierDelais(LocalDateTime maintenant) {
        List<Signalement> escalades = new ArrayList<>();
        for (Signalement s : signalements) {
            if (s.estEnRetard(maintenant)) {
                s.escalader();
                escalades.add(s);
            }
        }
        return escalades;
    }

    public List<Signalement> getSignalements() {
        return Collections.unmodifiableList(signalements);
    }

    public Duration getDelai() {
        return delai;
    }

    public void setDelai(Duration delai) {
        this.delai = delai;
    }
}
