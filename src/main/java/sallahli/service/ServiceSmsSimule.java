package sallahli.service;

/** Acteur secondaire « Service SMS » : le prototype affiche les SMS au lieu de les envoyer. */
public final class ServiceSmsSimule {
    private ServiceSmsSimule() {
    }

    public static void envoyer(String telephone, String message) {
        System.out.println("[SMS simulé → " + telephone + "] " + message);
    }
}
