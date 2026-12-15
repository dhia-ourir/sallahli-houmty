package sallahli.interfaces;

import java.time.LocalDateTime;

/** Élément soumis à une échéance, escaladé s'il n'est pas traité à temps. */
public interface Escaladable {
    boolean estEnRetard(LocalDateTime maintenant);

    void escalader();
}
