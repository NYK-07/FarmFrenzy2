package org.example.game.View;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import org.example.game.Controller.GameManager;
import org.example.game.Controller.Manager;
import org.example.game.Database.Repository;
import org.example.game.Main;

import java.io.IOException;
import java.util.List;

public class LevelsMapController {

    @FXML
    private ImageView level1;

    @FXML
    private ImageView level2;

    @FXML
    private ImageView level3;

    @FXML
    private ImageView level4;

    @FXML
    private ImageView level5;

    @FXML
    private ImageView level6;

    Manager manager = Manager.getInstance();
    @FXML
    void goBackMenu(MouseEvent event) throws IOException {
        manager.play_click_sound();
        Manager.getInstance().stopGameMusic();
        Manager.getInstance().playBackgroundMusic();
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Home.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void level1(MouseEvent event) throws IOException {
        manager.play_click_sound();
        GameManager.currentLevelCounter = 1;
        GameManager.getInstance().startLevel(1);
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ShowMission.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }
    @FXML
    void level2(MouseEvent event) throws IOException {
        manager.play_click_sound();
        GameManager.currentLevelCounter = 2;
        GameManager.getInstance().startLevel(2);
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ShowMission.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }@FXML
    void level3(MouseEvent event) throws IOException {
        manager.play_click_sound();
        GameManager.currentLevelCounter = 3;
        GameManager.getInstance().startLevel(3);
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ShowMission.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }@FXML
    void level4(MouseEvent event) throws IOException {
        manager.play_click_sound();
        GameManager.currentLevelCounter = 4;
        GameManager.getInstance().startLevel(4);
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ShowMission.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }@FXML
    void level5(MouseEvent event) throws IOException {
        manager.play_click_sound();
        GameManager.currentLevelCounter = 5;
        GameManager.getInstance().startLevel(5);
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ShowMission.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }@FXML
    void level6(MouseEvent event) throws IOException {
        manager.play_click_sound();
        GameManager.currentLevelCounter = 6;
        GameManager.getInstance().startLevel(6);
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ShowMission.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    List<ImageView> levelImages;
    @FXML
    public void initialize() {
        int maxLevel = Repository.getInstance().getMxLevel();

        levelImages = List.of(level1,level2,level3,level4,level5,level6);
        for(ImageView i : levelImages) {
            i.setVisible(false);
        }
        for(int i=0; i<maxLevel; i++) {
            levelImages.get(i).setVisible(true);
        }
    }

}
