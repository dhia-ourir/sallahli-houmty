package sallahli.model;

import sallahli.interfaces.Escaladable;
import sallahli.interfaces.Votable;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class Signalement implements Votable, Escaladable, Serializable {
    private static final long serialVersionUID = 1L;
    private static int prochainId = 1;
    /** Poids d'un vote dans la priorité (RG4) ; chaque type ajoute son propre bonus. */
    protected static final int POIDS_VOTE = 10;

    private final int id;
    private String titre;
    private String description;
    private String adresse;
    private final String quartier;
    private final LocalDateTime dateCreation;
    private LocalDateTime echeance;
    private StatutSignalement statut = StatutSignalement.NOUVEAU;
    private final Citoyen auteur;
    private final Set<Citoyen> votants = new HashSet<>();
    private final List<Intervention> interventions = new ArrayList<>();
    private String motifRejet;
    private boolean escalade; // déjà escaladé : on ne ré-escalade pas après la réassignation

    protected Signalement(Citoyen auteur, String titre, String description, String adresse) {
        if (auteur == null) {
            throw new IllegalArgumentException("Le signalement doit avoir un auteur.");
        }
        this.titre = obligatoire(titre, "Le titre");
        this.description = obligatoire(description, "La description");
        this.adresse = obligatoire(adresse, "L'adresse");
        this.auteur = auteur;
        this.quartier = auteur.getQuartier();
        this.dateCreation = LocalDateTime.now();
        this.echeance = dateCreation.plusHours(48); // RG2 ; le gestionnaire applique son délai paramétrable
        this.id = prochainId++;
    }

    private static String obligatoire(String valeur, String champ) {
        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException(champ + " est obligatoire.");
        }
        return valeur.trim();
    }

    public abstract int calculerPriorite();

    public abstract Specialite getSpecialiteRequise();

    /** Libellé du type de problème, affiché dans les écrans. */
    public abstract String getType();

    /** Valeur du champ propre au type (profondeur, nombre de lampadaires…). */
    public abstract String getDetails();

    /** RG1 : un vote par citoyen, pas pour son propre signalement, seulement dans son quartier. */
    @Override
    public boolean voter(Citoyen c) {
        if (c == null || c == auteur || !quartier.equals(c.getQuartier())
                || statut == StatutSignalement.RESOLU || statut == StatutSignalement.REJETE) {
            return false;
        }
        return votants.add(c);
    }

    public boolean aVote(Citoyen c) {
        return votants.contains(c);
    }

    @Override
    public int getNbVotes() {
        return votants.size();
    }

    /** RG3 : ni résolu ni rejeté à l'échéance. */
    @Override
    public boolean estEnRetard(LocalDateTime maintenant) {
        return !escalade
                && statut != StatutSignalement.RESOLU
                && statut != StatutSignalement.REJETE
                && maintenant.isAfter(echeance);
    }

    @Override
    public void escalader() {
        escalade = true;
        changerStatut(StatutSignalement.ESCALADE);
    }

    /** RG6 : chaque changement d'état est notifié à l'auteur. */
    public void changerStatut(StatutSignalement st) {
        if (st == statut) {
            return;
        }
        statut = st;
        String message = "Votre signalement « " + titre + " » est maintenant : " + st + ".";
        if (st == StatutSignalement.REJETE && motifRejet != null) {
            message += " Motif : " + motifRejet;
        }
        auteur.recevoirNotification(message);
    }

    public void ajouterIntervention(Intervention i) {
        interventions.add(i);
        changerStatut(StatutSignalement.ASSIGNE);
    }

    public Intervention getInterventionCourante() {
        return interventions.isEmpty() ? null : interventions.get(interventions.size() - 1);
    }

    public Technicien getTechnicienAssigne() {
        Intervention i = getInterventionCourante();
        return i == null ? null : i.getTechnicien();
    }

    public List<Intervention> getInterventions() {
        return Collections.unmodifiableList(interventions);
    }

    public static void initialiserProchainId(int id) {
        prochainId = id;
    }

    public boolean aEteEscalade() {
        return escalade;
    }

    void setEcheance(LocalDateTime echeance) {
        this.echeance = echeance;
    }

    void setMotifRejet(String motifRejet) {
        this.motifRejet = motifRejet;
    }

    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = obligatoire(titre, "Le titre");
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = obligatoire(description, "La description");
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = obligatoire(adresse, "L'adresse");
    }

    public String getQuartier() {
        return quartier;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public LocalDateTime getEcheance() {
        return echeance;
    }

    public StatutSignalement getStatut() {
        return statut;
    }

    public Citoyen getAuteur() {
        return auteur;
    }

    public String getMotifRejet() {
        return motifRejet;
    }
}
