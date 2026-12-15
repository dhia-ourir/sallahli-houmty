package sallahli.interfaces;

/** Tout destinataire de notifications : citoyen ou personnel, averti de la même manière. */
public interface Notifiable {
    void recevoirNotification(String message);
}
