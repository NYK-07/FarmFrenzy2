package org.example.game.View;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import org.example.game.Controller.GameManager;
import org.example.game.Controller.Mission;
import org.example.game.Main;

import java.io.IOException;

public class ShowMissionController {

    @FXML
    private VBox missionVbox;

    @FXML
    void ok(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("FarmGrid.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    private GameManager gameManager;
    @FXML
    public void initialize() {
        gameManager = GameManager.getInstance();

        for(Mission mission : gameManager.getCurrentLevel().getMissions()) {
            Label label = new Label();
            label.setText(mission.toString());
            label.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #63440b;");
            missionVbox.getChildren().add(label);
        }
    }

}
