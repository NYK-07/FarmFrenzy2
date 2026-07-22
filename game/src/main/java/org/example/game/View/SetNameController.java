package org.example.game.View;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import org.example.game.Controller.Manager;
import org.example.game.Controller.UserLogic;
import org.example.game.Database.Repository;
import org.example.game.Main;

import java.io.IOException;

public class SetNameController {

    @FXML
    private ImageView newName;

    @FXML
    private TextField newUsernameField;

    @FXML
    private Label oldUsernameLabel;

    Manager manager = Manager.getInstance();
    Repository repository = Repository.getInstance();

    @FXML
    void cancel(MouseEvent event) throws IOException {
        manager.play_click_sound();

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Home.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void newName(MouseEvent event) throws IOException {
        String newName = newUsernameField.getText();

        if(!newName.trim().isEmpty()) {
            UserLogic.getInstance().setName(newName);
        }

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Home.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    public void initialize() {
        oldUsernameLabel.setText(repository.getCurrentUsername());
        newName.setVisible(false);

        newUsernameField.textProperty().addListener((obs,oldValue,newValue) -> {
            newName.setVisible(!newValue.trim().isEmpty());
        });
    }

}