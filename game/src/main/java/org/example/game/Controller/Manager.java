package org.example.game.Controller;

import javafx.application.Platform;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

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

    private MediaPlayer musicPlayer;
    public void playBackgroundMusic() {
        if(musicPlayer != null) return;

        Media media = new Media(getClass().getResource("/Sounds/3-01. Main Menu (Farm Frenzy 2).mp3").toExternalForm());
        musicPlayer = new MediaPlayer(media);
        musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        musicPlayer.setVolume(0.5);
        musicPlayer.play();
    }
    public void stopBackgroundMusic() {
        if(musicPlayer != null) {
            musicPlayer.stop();
            musicPlayer.dispose();
            musicPlayer = null;
        }
    }
    public void setMusicVolume(double volume) {
        if(musicPlayer != null) {
            musicPlayer.setVolume(volume);
        }
        if(gameMusicPlayer != null) {
            gameMusicPlayer.setVolume(volume);
        }
    }

    private MediaPlayer gameMusicPlayer;
    public void playGameMusic() {
        if(gameMusicPlayer != null) return;

        Media media = new Media(getClass().getResource("/Sounds/3-02. Game Music (Farm Frenzy 2).mp3").toExternalForm());
        gameMusicPlayer = new MediaPlayer(media);
        gameMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        gameMusicPlayer.setVolume(0.5);
        gameMusicPlayer.play();
    }
    public void stopGameMusic() {
        if(gameMusicPlayer != null) {
            gameMusicPlayer.stop();
            gameMusicPlayer.dispose();
            gameMusicPlayer = null;
        }
    }
}
