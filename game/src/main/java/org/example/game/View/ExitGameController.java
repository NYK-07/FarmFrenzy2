package org.example.game.View;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.AudioClip;
import org.example.game.Controller.Manager;
import org.example.game.Main;

import java.io.IOException;

public class ExitGameController {

    Manager manager = Manager.getInstance();

    @FXML
    void Exit(MouseEvent event) {
        manager.play_click_sound();
        Manager.exitGame();
    }

    @FXML
    void notExit(MouseEvent event) throws IOException {
        manager.play_click_sound();
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Home.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

}
