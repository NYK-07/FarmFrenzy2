package org.example.game.View;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.AudioClip;
import org.example.game.Controller.Manager;
import org.example.game.Database.Repository;
import org.example.game.Main;

import java.io.IOException;

public class HomeController {

    @FXML
    private Button exitBTN;

    @FXML
    private ImageView boxImage;

    @FXML
    private Label enterNameLabel;

    @FXML
    private TextField firstNameLabel;

    @FXML
    private ImageView okBTN;

    @FXML
    private Button setNameBTN;

    @FXML
    private Label usernameLabel;

    Manager manager = Manager.getInstance();
    @FXML
    void exitApp(MouseEvent event) throws IOException {
        manager.play_click_sound();

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ExitGame.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void goSetting(MouseEvent event) throws IOException {
        manager.play_click_sound();

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Setting.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void goToLevels(MouseEvent event) throws IOException {
        manager.play_click_sound();
        manager.stopBackgroundMusic();
        manager.playGameMusic();
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("LevelsMap.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void setName(MouseEvent event) throws IOException {
        manager.play_click_sound();

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("SetName.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void setFirstName(MouseEvent event) {
        Repository.getInstance().insertPlayer(firstNameLabel.getText());
        boxImage.setVisible(false);
        okBTN.setVisible(false);
        enterNameLabel.setVisible(false);
        firstNameLabel.setVisible(false);
    }

    @FXML
    public void initialize() {
        if(!Repository.getInstance().hasPlayer()) {
            boxImage.setVisible(true);
            okBTN.setVisible(true);
            enterNameLabel.setVisible(true);
            firstNameLabel.setVisible(true);
        }else {

            boxImage.setVisible(false);
            okBTN.setVisible(false);
            enterNameLabel.setVisible(false);
            firstNameLabel.setVisible(false);
        }

        usernameLabel.setText(Repository.getInstance().getCurrentUsername());
    }
}
