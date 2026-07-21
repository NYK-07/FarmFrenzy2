package org.example.game.View;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

import java.io.File;

public class LoadingController {

    @FXML
    private MediaView loadingVideo;

    @FXML
    public void initialize() {
        String path = new File("src/main/resources/Images/loadingVideo.mp4").toURI().toString();
        Media media = new Media(path);
        MediaPlayer player = new MediaPlayer(media);
        loadingVideo.setMediaPlayer(player);
        loadingVideo.setFitWidth(1030);
        loadingVideo.setFitHeight(780);
        loadingVideo.setLayoutX(0);
        loadingVideo.setLayoutY(0);
        player.play();

        player.setOnEndOfMedia(() -> {

        });

    }

}
