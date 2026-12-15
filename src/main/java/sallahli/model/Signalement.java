package sallahli.model;

import sallahli.interfaces.Escaladable;
import sallahli.interfaces.Votable;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

// Squelette — à compléter par Anas
public abstract class Signalement implements Votable, Escaladable, Serializable {

    protected Signalement(Citoyen auteur, String titre, String description, String adresse) {
    }

    public abstract int calculerPriorite();

    public abstract Specialite getSpecialiteRequise();

    public abstract String getType();

    public abstract String getDetails();

    @Override
    public boolean voter(Citoyen c) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public boolean aVote(Citoyen c) {
        throw new UnsupportedOperationException("À implémenter");
    }

    @Override
    public int getNbVotes() {
        throw new UnsupportedOperationException("À implémenter");
    }

    @Override
    public boolean estEnRetard(LocalDateTime maintenant) {
        throw new UnsupportedOperationException("À implémenter");
    }

    @Override
    public void escalader() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void changerStatut(StatutSignalement st) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void ajouterIntervention(Intervention i) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public Intervention getInterventionCourante() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public Technicien getTechnicienAssigne() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public List<Intervention> getInterventions() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public static void initialiserProchainId(int id) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public boolean aEteEscalade() {
        throw new UnsupportedOperationException("À implémenter");
    }

    void setEcheance(LocalDateTime echeance) {
        throw new UnsupportedOperationException("À implémenter");
    }

    void setMotifRejet(String motifRejet) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public int getId() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getTitre() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setTitre(String titre) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getAdresse() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public void setAdresse(String adresse) {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getQuartier() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public LocalDateTime getDateCreation() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public LocalDateTime getEcheance() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public StatutSignalement getStatut() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public Citoyen getAuteur() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getMotifRejet() {
        throw new UnsupportedOperationException("À implémenter");
    }
}
