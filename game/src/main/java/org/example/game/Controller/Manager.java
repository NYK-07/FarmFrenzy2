package org.example.game.Controller;

import javafx.application.Platform;
import javafx.scene.media.AudioClip;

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

    private final AudioClip clickSound = new AudioClip(getClass().getResource("/Sounds/ButtonClick.mp3").toExternalForm());

    public void play_click_sound() {
        clickSound.play();
    }
}
