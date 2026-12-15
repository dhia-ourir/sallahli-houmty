# Sallahli Houmti — صلّحلي حومتي

Application Java / JavaFX de signalement et de suivi des problèmes de quartier (projet intégré COO – POO, thème ECOCITY, 2BI).

## Lancer l'application

Prérequis : JDK 17 ou plus récent, Maven.

```bash
mvn javafx:run      # lance l'application
mvn test            # tests des règles de gestion RG1 à RG6
```

Sans `module-info.java`, lancer `Main` directement depuis l'IDE peut afficher « JavaFX runtime components are missing » : utilisez `mvn javafx:run` (ou la tâche Maven `javafx:run` d'IntelliJ).

Les données sont sauvegardées dans `data/sallahli.dat` (créé au premier lancement avec les données de test). Supprimez ce fichier pour repartir des données de test.

## Comptes de test

Mot de passe de tous les comptes : `1234`.

| Rôle | E-mail | Détail |
|---|---|---|
| Citoyen | sami@test.tn, leila@test.tn | quartier Ennasr |
| Citoyen | karim@test.tn, ines@test.tn | quartier La Marsa |
| Agent municipal | agent@test.tn | |
| Responsable | responsable@test.tn | accède aussi à l'espace agent |
| Technicien voirie | voirie@test.tn, voirie2@test.tn | |
| Technicien éclairage | eclairage@test.tn | |
| Technicien eau | eau@test.tn | |
| Technicien propreté | proprete@test.tn | déjà assigné au dépôt de déchets |

## Scénario de démonstration

1. Sur l'écran de connexion, cochez **Mode démonstration** : les nouveaux signalements ont une échéance de 2 minutes au lieu de 48 heures.
2. `sami@test.tn` : *Nouveau signalement* → nid-de-poule, cochez « Me notifier par SMS » (les SMS simulés s'affichent dans la console).
3. `leila@test.tn` : *Fil du quartier* → votez pour le signalement de Sami.
4. `agent@test.tn` : validez-le, puis assignez un technicien voirie.
5. `voirie@test.tn` : démarrez puis clôturez l'intervention avec un compte rendu.
6. Créez un autre signalement et laissez passer 2 minutes : il est escaladé, `responsable@test.tn` le réassigne et consulte les statistiques du quartier.

## Organisation du code

| Package | Contenu |
|---|---|
| `sallahli.model` | Classes métier : utilisateurs, signalements, interventions, notifications, gestionnaire, énumérations |
| `sallahli.interfaces` | `Votable`, `Escaladable`, `Notifiable` |
| `sallahli.service` | `DataStore` (fichiers), `Session`, `ServiceSmsSimule` |
| `sallahli.controller` | Un contrôleur JavaFX par écran |
| `sallahli.view` (ressources) | Fichiers FXML et `style.css` |
| `sallahli` | `Main` |
