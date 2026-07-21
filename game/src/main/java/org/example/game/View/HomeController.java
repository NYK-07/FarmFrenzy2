package org.example.game.View;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.AudioClip;
import org.example.game.Controller.Manager;
import org.example.game.Main;

import java.io.IOException;

public class HomeController {

    @FXML
    private Button exitBTN;

    @FXML
    private Button setNameBTN;

    private final AudioClip clickSound = new AudioClip(getClass().getResource("/Sounds/ButtonClick.mp3").toExternalForm());

    @FXML
    void exitApp(MouseEvent event) throws IOException {
        clickSound.play();

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ExitGame.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void goSetting(MouseEvent event) {
        clickSound.play();
    }

    @FXML
    void setName(MouseEvent event) {
        clickSound.play();
    }
}
