package org.example.game.View;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import org.example.game.Controller.Manager;
import org.example.game.Main;

import java.io.File;
import java.io.IOException;

public class LoadingController {

    @FXML
    private MediaView loadingVideo;

    @FXML
    public void initialize() {
        String path = new File("src/main/resources/Videos/loadingVideo.mp4").toURI().toString();
        Media media = new Media(path);
        MediaPlayer player = new MediaPlayer(media);
        loadingVideo.setMediaPlayer(player);
        loadingVideo.setFitWidth(1030);
        loadingVideo.setFitHeight(780);
        loadingVideo.setLayoutX(0);
        loadingVideo.setLayoutY(0);
        player.play();

        player.setOnEndOfMedia(() -> {
            Manager.getInstance().playBackgroundMusic();
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Home.fxml"));
            Scene scene = null;
            try {
                scene = new Scene(fxmlLoader.load());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Main.setScene(scene);
        });

    }

}
