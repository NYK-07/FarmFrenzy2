package org.example.game.Controller;

import javafx.application.Platform;

public class Manager {
    public static Manager instance;
    public static Manager getInstance() {
        if(instance == null) {
            instance = new Manager();
        }
        return instance;
    }

    public static void exitGame() {
        Platform.exit();
        System.exit(0);
    }
}
