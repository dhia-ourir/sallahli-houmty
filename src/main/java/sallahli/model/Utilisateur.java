package sallahli.model;

import sallahli.interfaces.Notifiable;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HexFormat;
import java.util.List;

public abstract class Utilisateur implements Notifiable, Serializable {
    private static final long serialVersionUID = 1L;
    private static int prochainId = 1;

    private final int id;
    private String nom;
    private String prenom;
    private final String email;
    private String motDePasse; // empreinte SHA-256 salée ; volontairement sans getter
    private String sel;
    private String telephone;
    private final List<Notification> notifications = new ArrayList<>();

    protected Utilisateur(String nom, String prenom, String email, String motDePasse, String telephone) {
        this.id = prochainId++;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email.trim().toLowerCase();
        this.telephone = telephone;
        setMotDePasse(motDePasse);
    }

    public boolean seConnecter(String email, String mdp) {
        return email != null && mdp != null
                && this.email.equalsIgnoreCase(email.trim())
                && motDePasse.equals(hacher(mdp, sel));
    }

    public abstract String getRole();

    @Override
    public void recevoirNotification(String message) {
        notifications.add(new Notification(message));
    }

    public void setMotDePasse(String mdp) {
        byte[] octets = new byte[16];
        new SecureRandom().nextBytes(octets);
        sel = HexFormat.of().formatHex(octets);
        motDePasse = hacher(mdp, sel);
    }

    private static String hacher(String mdp, String sel) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(md.digest((sel + mdp).getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /** Appelé après le chargement des fichiers, pour ne pas réutiliser un identifiant existant. */
    public static void initialiserProchainId(int id) {
        prochainId = id;
    }

    public List<Notification> getNotifications() {
        return Collections.unmodifiableList(notifications);
    }

    public long getNbNotificationsNonLues() {
        return notifications.stream().filter(n -> !n.isLue()).count();
    }

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
}
