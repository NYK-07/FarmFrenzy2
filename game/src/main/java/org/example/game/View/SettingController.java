package org.example.game.View;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Slider;
import javafx.scene.input.MouseEvent;
import org.example.game.Controller.Manager;
import org.example.game.Main;

import java.io.IOException;

public class SettingController {

    @FXML
    private Slider musicSlider;

    @FXML
    private Slider soundsSlider;

    @FXML
    void ok(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Home.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }
    @FXML
    public void initialize() {
        musicSlider.valueProperty().addListener(((obs, oldVal, newVal) -> {
            Manager.getInstance().setMusicVolume(newVal.doubleValue() / 100.0);
        }));
    }
}
