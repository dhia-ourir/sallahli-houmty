package sallahli.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Notification implements Serializable {
    private static final long serialVersionUID = 1L;

    private final LocalDateTime date;
    private final String message;
    private boolean lue;

    public Notification(String message) {
        this.date = LocalDateTime.now();
        this.message = message;
    }

    public void marquerLue() {
        lue = true;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getMessage() {
        return message;
    }

    public boolean isLue() {
        return lue;
    }
}
