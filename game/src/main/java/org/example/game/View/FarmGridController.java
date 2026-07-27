package org.example.game.View;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;
import org.example.game.Controller.Farm;
import org.example.game.Controller.GameManager;
import org.example.game.Database.DatabaseConnection;
import org.example.game.Model.Animals.Animal;
import org.example.game.Model.Animals.DomesticAnimal;

import java.util.HashMap;
import java.util.Map;

public class FarmGridController {

    @FXML
    private GridPane farmGrid;

    @FXML
    private Label nowTimeLabel;

    @FXML
    private Label totalTimeLabel;

    @FXML
    private Label coinLabel;

    @FXML
    private AnchorPane pane;

    @FXML
    void menuBTN(MouseEvent event) {

    }

    @FXML
    void warehouse(MouseEvent event) {

    }

    private GameManager gameManager;
    private Farm farm;
    private Map<DomesticAnimal, ImageView> animalImageViews = new HashMap<>();
    private Timeline gameloop;
    private Timeline timeloop;

    @FXML
    public void initialize() {
        gameManager = GameManager.getInstance();
        farm = gameManager.getCurrentFarm();

        loadAnimals();
        loadTotalTime();
        TimeLoop();
        GameLoop();
    }

    private void loadAnimals() {
        for(Animal animal : gameManager.getCurrentLevel().getAnimals()) {
            if(!(animal instanceof DomesticAnimal da)) continue;

            ImageView image = new ImageView(new Image(getClass().getResource(da.getPicture()).toExternalForm()));
            image.setFitHeight(50);
            image.setFitWidth(50);

            image.setLayoutX(Farm.toPixelX(animal.getCurrentLocation().getRow()));
            image.setLayoutY(Farm.toPixelY(animal.getCurrentLocation().getCol()));

            pane.getChildren().add(image);

        }
    }
    private void loadTotalTime() {
        int total = gameManager.getCurrentLevel().getTime();
        int totalMin = total / 60;
        int totalSec = total % 60;
        String min = String.valueOf(totalMin);
        String sec = String.valueOf(totalSec);
        if(totalMin < 10) {
            min = "0" + totalMin;
        }else if(totalSec <= 10) {
            sec = "0" + totalSec;
        }
        totalTimeLabel.setText(min + " : " + sec);
    }

    private void TimeLoop() {
        timeloop = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            gameManager.decreaseTime();
            updateTimerLabel();

            if(gameManager.getCurrentTime() <= 0) {
                //باخت بازیکن؟
            }
            //اینجا هم میشه تابع بررسی برد رو گذاشت (؟)
        }));
        timeloop.setCycleCount(Timeline.INDEFINITE);
        timeloop.play();
    }
    private void updateTimerLabel() {
        int total = gameManager.getCurrentTime();
        int min = total / 60;
        int sec = total % 60;
        String minn = String.valueOf(min);
        String secc = String.valueOf(sec);
        if(min < 10) {
            minn = "0" + min;
        }else if(sec < 10) {
            secc = "0" + sec;
        }
        nowTimeLabel.setText(minn + " : " + secc);
    }
    private void updateCoinLabel() {
        coinLabel.setText(String.valueOf(gameManager.getCurrentCoins()));
    }

    private void GameLoop() {
        gameloop = new Timeline(new KeyFrame(Duration.millis(400), e -> {
            for(DomesticAnimal animal : animalImageViews.keySet()) {
                animal.move(farm);
                animalImageViews.get(animal).setLayoutX(Farm.toPixelX(animal.getCurrentLocation().getRow()));
                animalImageViews.get(animal).setLayoutY(Farm.toPixelY(animal.getCurrentLocation().getCol()));
            }
        }));
        gameloop.setCycleCount(Timeline.INDEFINITE);
        gameloop.play();
    }
}
