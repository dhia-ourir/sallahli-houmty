package sallahli.model;

import java.io.Serializable;
import java.time.LocalDateTime;

// Squelette — à compléter par Dhia
public class Notification implements Serializable {

    public Notification(String message) {
    }

    public void marquerLue() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public LocalDateTime getDate() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public String getMessage() {
        throw new UnsupportedOperationException("À implémenter");
    }

    public boolean isLue() {
        throw new UnsupportedOperationException("À implémenter");
    }
}
