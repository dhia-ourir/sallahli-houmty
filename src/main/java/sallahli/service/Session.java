package sallahli.service;

import sallahli.model.Utilisateur;

/** Utilisateur connecté pendant l'exécution. */
public final class Session {
    private static Utilisateur utilisateur;

    private Session() {
    }

    public static void ouvrir(Utilisateur u) {
        utilisateur = u;
    }

    public static void fermer() {
        utilisateur = null;
    }

    public static Utilisateur getUtilisateur() {
        return utilisateur;
    }
}
