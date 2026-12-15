package sallahli.service;

import sallahli.model.Agent;
import sallahli.model.Citoyen;
import sallahli.model.DepotDechets;
import sallahli.model.FuiteEau;
import sallahli.model.GestionnaireSignalements;
import sallahli.model.Intervention;
import sallahli.model.NidDePoule;
import sallahli.model.PanneEclairage;
import sallahli.model.Responsable;
import sallahli.model.Signalement;
import sallahli.model.Specialite;
import sallahli.model.Technicien;
import sallahli.model.Utilisateur;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Données de l'application, sauvegardées dans un fichier local et rechargées au démarrage. */
public class DataStore implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final List<String> QUARTIERS = List.of("Ennasr", "La Marsa", "El Menzah", "Le Bardo");
    private static final Path FICHIER = Path.of("data", "sallahli.dat");

    private static DataStore instance;

    private final List<Utilisateur> utilisateurs = new ArrayList<>();
    private final GestionnaireSignalements gestionnaire = new GestionnaireSignalements();

    public static DataStore get() {
        if (instance == null) {
            charger();
        }
        return instance;
    }

    /** Charge le fichier, ou les données de test s'il n'existe pas. Renvoie un avertissement à afficher, ou null. */
    public static String charger() {
        if (!Files.exists(FICHIER)) {
            instance = donneesDeTest();
            sauvegarder();
            return null;
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(FICHIER))) {
            instance = (DataStore) in.readObject();
            instance.recalerIdentifiants();
            return null;
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            // Fichier illisible : on le met de côté au lieu de l'écraser, puis on repart des données de test.
            Path copie = FICHIER.resolveSibling("sallahli-illisible-" + System.currentTimeMillis() + ".dat");
            try {
                Files.move(FICHIER, copie);
            } catch (IOException ex) {
                throw new UncheckedIOException("Impossible de mettre de côté " + FICHIER, ex);
            }
            instance = donneesDeTest();
            sauvegarder();
            return "Le fichier de données était illisible (" + e.getMessage() + "). Il a été renommé en "
                    + copie.getFileName() + " et les données de test ont été rechargées.";
        }
    }

    /** Écrit d'abord un fichier temporaire, pour ne jamais laisser un fichier à moitié écrit. */
    public static void sauvegarder() {
        try {
            Files.createDirectories(FICHIER.getParent());
            Path temporaire = FICHIER.resolveSibling("sallahli.dat.tmp");
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(temporaire))) {
                out.writeObject(instance);
            }
            Files.move(temporaire, FICHIER, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException e) {
            throw new UncheckedIOException("Sauvegarde impossible dans " + FICHIER.toAbsolutePath(), e);
        }
    }

    private void recalerIdentifiants() {
        int maxUtilisateur = 0;
        int maxSignalement = 0;
        int maxIntervention = 0;
        for (Utilisateur u : utilisateurs) {
            maxUtilisateur = Math.max(maxUtilisateur, u.getId());
        }
        for (Signalement s : gestionnaire.getSignalements()) {
            maxSignalement = Math.max(maxSignalement, s.getId());
            for (Intervention i : s.getInterventions()) {
                maxIntervention = Math.max(maxIntervention, i.getId());
            }
        }
        Utilisateur.initialiserProchainId(maxUtilisateur + 1);
        Signalement.initialiserProchainId(maxSignalement + 1);
        Intervention.initialiserProchainId(maxIntervention + 1);
    }

    /** Vérifie les délais (RG3) et notifie les responsables des signalements escaladés. */
    public List<Signalement> verifierDelais() {
        List<Signalement> escalades = gestionnaire.verifierDelais(LocalDateTime.now());
        for (Signalement s : escalades) {
            for (Responsable r : getResponsables()) {
                r.recevoirNotification("Signalement escaladé : « " + s.getTitre() + " » (" + s.getQuartier()
                        + "), échéance dépassée.");
            }
        }
        return escalades;
    }

    public Utilisateur trouverParEmail(String email) {
        for (Utilisateur u : utilisateurs) {
            if (u.getEmail().equalsIgnoreCase(email.trim())) {
                return u;
            }
        }
        return null;
    }

    public void ajouterUtilisateur(Utilisateur u) {
        if (trouverParEmail(u.getEmail()) != null) {
            throw new IllegalArgumentException("Un compte existe déjà avec cet e-mail.");
        }
        utilisateurs.add(u);
    }

    public List<Technicien> getTechniciens(Specialite specialite) {
        List<Technicien> resultat = new ArrayList<>();
        for (Utilisateur u : utilisateurs) {
            if (u instanceof Technicien t && t.getSpecialite() == specialite) {
                resultat.add(t);
            }
        }
        return resultat;
    }

    public List<Responsable> getResponsables() {
        List<Responsable> resultat = new ArrayList<>();
        for (Utilisateur u : utilisateurs) {
            if (u instanceof Responsable r) {
                resultat.add(r);
            }
        }
        return resultat;
    }

    public List<Utilisateur> getUtilisateurs() {
        return Collections.unmodifiableList(utilisateurs);
    }

    public GestionnaireSignalements getGestionnaire() {
        return gestionnaire;
    }

    /** Comptes et signalements de démonstration sur deux quartiers. Mot de passe de tous les comptes : 1234. */
    static DataStore donneesDeTest() {
        DataStore d = new DataStore();
        String mdp = "1234";
        Citoyen sami = new Citoyen("Ben Ali", "Sami", "sami@test.tn", mdp, "22111111", "Ennasr");
        Citoyen leila = new Citoyen("Trabelsi", "Leila", "leila@test.tn", mdp, "22222222", "Ennasr");
        Citoyen karim = new Citoyen("Jaziri", "Karim", "karim@test.tn", mdp, "22333333", "La Marsa");
        Citoyen ines = new Citoyen("Gharbi", "Ines", "ines@test.tn", mdp, "22444444", "La Marsa");
        Agent agent = new Agent("Mansouri", "Hela", "agent@test.tn", mdp, "71000001", "AG-01", "Tunis Nord");
        Responsable resp = new Responsable("Kefi", "Nabil", "responsable@test.tn", mdp, "71000002", "RS-01",
                "Tunis Nord");
        List<Utilisateur> comptes = new ArrayList<>(List.of(sami, leila, karim, ines, agent, resp,
                new Technicien("Haddad", "Omar", "voirie@test.tn", mdp, "98000001", "TC-01", "Tunis Nord",
                        Specialite.VOIRIE),
                new Technicien("Saidi", "Rami", "voirie2@test.tn", mdp, "98000002", "TC-02", "Tunis Nord",
                        Specialite.VOIRIE),
                new Technicien("Bouazizi", "Mehdi", "eclairage@test.tn", mdp, "98000003", "TC-03", "Tunis Nord",
                        Specialite.ECLAIRAGE),
                new Technicien("Chebbi", "Yosr", "eau@test.tn", mdp, "98000004", "TC-04", "Tunis Nord",
                        Specialite.EAU),
                new Technicien("Lahmar", "Aziz", "proprete@test.tn", mdp, "98000005", "TC-05", "Tunis Nord",
                        Specialite.PROPRETE)));
        comptes.forEach(d::ajouterUtilisateur);

        GestionnaireSignalements g = d.gestionnaire;
        Signalement trou = new NidDePoule(sami, "Gros trou avenue Hédi Nouira",
                "Trou dangereux pour les scooters, juste après le rond-point.", "Avenue Hédi Nouira", 15);
        Signalement fuite = new FuiteEau(leila, "Fuite devant l'école",
                "L'eau coule sur le trottoir depuis deux jours.", "Rue de l'Euro, devant l'école primaire", true);
        Signalement dechets = new DepotDechets(sami, "Dépôt sauvage près du jardin",
                "Sacs de gravats et bidons d'huile abandonnés.", "Rue 8600, à côté du jardin public", true);
        Signalement lampes = new PanneEclairage(karim, "Rue plongée dans le noir",
                "Trois lampadaires éteints depuis une semaine.", "Rue Habib Thameur", 3);
        Signalement trou2 = new NidDePoule(ines, "Nid-de-poule au feu rouge",
                "Petit trou qui s'agrandit à chaque pluie.", "Boulevard de l'Environnement", 6);
        for (Signalement s : List.of(trou, fuite, dechets, lampes, trou2)) {
            g.ajouter(s);
        }
        trou.voter(leila);
        fuite.voter(sami);
        lampes.voter(ines);
        trou2.voter(karim);
        agent.validerSignalement(fuite);
        agent.validerSignalement(dechets);
        agent.assignerTechnicien(dechets, (Technicien) d.trouverParEmail("proprete@test.tn"));
        return d;
    }
}
