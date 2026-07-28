package org.example.game.View;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import org.example.game.Controller.Farm;
import org.example.game.Controller.GameManager;
import org.example.game.Database.DatabaseConnection;
import org.example.game.Main;
import org.example.game.Model.Animals.Animal;
import org.example.game.Model.Animals.DomesticAnimal;
import org.example.game.Model.Grass;
import org.example.game.Model.Location;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
    private ImageView arrow;

    @FXML
    private AnchorPane pane;

    @FXML
    private AnchorPane menuPane;

    @FXML
    void menuBTN(MouseEvent event) {
        menuPane.setVisible(true);

        if(gameloop != null) gameloop.pause();
        if(timeloop != null) timeloop.pause();
    }
    @FXML
    void menuContinue(MouseEvent event) {
        menuPane.setVisible(false);

        if (gameloop != null) gameloop.play();
        if (timeloop != null) timeloop.play();
    }

    @FXML
    void menuMainmenu(MouseEvent event) throws IOException {
        if (gameloop != null) gameloop.stop();
        if (timeloop != null) timeloop.stop();
        loadScene("Home.fxml");
    }

    @FXML
    void menuMap(MouseEvent event) throws IOException {
        if (gameloop != null) gameloop.stop();
        if (timeloop != null) timeloop.stop();
        loadScene("LevelsMap.fxml");
    }

    @FXML
    void menuRestart(MouseEvent event) throws IOException {
        if (gameloop != null) gameloop.stop();
        if (timeloop != null) timeloop.stop();
        gameManager.startLevel(GameManager.currentLevelCounter);
        loadScene("FarmGrid.fxml");
    }

    @FXML
    void menuSetting(MouseEvent event) {

    }

    @FXML
    void warehouse(MouseEvent event) {

    }

    @FXML
    void waterwell(MouseEvent event) {
        farm.getWaterWell().fullingWaterWell();
    }

    private GameManager gameManager;
    private Farm farm;
    private Map<DomesticAnimal, ImageView> animalImageViews = new HashMap<>();
    private Map<Grass, ImageView> grassImageViews = new HashMap<>();
    private Timeline gameloop;
    private Timeline timeloop;

    @FXML
    public void initialize() {
        gameManager = GameManager.getInstance();
        farm = gameManager.getCurrentFarm();

        arrow.setOpacity(0);
        menuPane.setVisible(false);

        loadAnimals();
        loadTotalTime();
        setFarmGridClickPane();
        TimeLoop();
        GameLoop();
    }

    private void loadAnimals() {
        for(Animal animal : gameManager.getCurrentLevel().getAnimals()) {
            if(!(animal instanceof DomesticAnimal da)) continue;

            ImageView image = new ImageView(new Image(getClass().getResource(da.getPicture()).toExternalForm()));
            image.setFitHeight(50);
            image.setFitWidth(50);

            image.setLayoutX(Farm.toPixelX(animal.getCurrentLocation().getCol()));
            image.setLayoutY(Farm.toPixelY(animal.getCurrentLocation().getRow()));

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
                animalImageViews.get(animal).setLayoutX(Farm.toPixelX(animal.getCurrentLocation().getCol()));
                animalImageViews.get(animal).setLayoutY(Farm.toPixelY(animal.getCurrentLocation().getRow()));
                System.out.println(animal.getHunger());
            }
            refreshGrassImage();
        }));
        gameloop.setCycleCount(Timeline.INDEFINITE);
        gameloop.play();
    }

    private void setFarmGridClickPane() {
        for(int row=0; row<5; row++) {
            for(int col=0; col<6; col++) {
                StackPane cell = new StackPane();
                cell.setPrefSize(100,60);
                cell.setStyle("-fx-background-color: transparent;");

                int finalRow = row;
                int finalCol = col;
                cell.setOnMouseClicked(e -> cellClick(finalRow,finalCol));

                farmGrid.add(cell,col,row);
            }
        }
    }
    private void cellClick(int row, int col) {
        if(farm.isCenter(row,col)) {
            boolean planted = farm.getWaterWell().tryPlantGrass(farm,row,col);
            if(planted) {
                loadGrassAt(row,col);
            }
            if(farm.getWaterWell().isEmpty()) {
                FadeTransition fade = new FadeTransition(Duration.seconds(3),arrow);
                fade.setFromValue(1);
                fade.setToValue(0);
                fade.play();
            }
        }
    }
    private void loadGrassAt(int row, int col) {
        Grass grass = farm.getGrassAt(row,col);
        if(grass == null) return;

        ImageView image = new ImageView(new Image(getClass().getResource(grass.getPicture()).toExternalForm()));
        image.setPreserveRatio(false);
        image.setFitHeight(60);
        image.setFitWidth(100);
        image.setLayoutX(Farm.toPixelX(col) - 40);
        image.setLayoutY(Farm.toPixelY(row));

        pane.getChildren().add(image);
        grassImageViews.put(grass, image);
    }
    private void refreshGrassImage() {
        List<Location> deadCells = new ArrayList<>();

        for (Map.Entry<Grass, ImageView> entry : grassImageViews.entrySet()) {
            Location location = entry.getKey().getLocation();
            ImageView imageView = entry.getValue();

            Grass grass = farm.getGrassAt(location.getRow(), location.getCol());
            if(grass == null) {
                pane.getChildren().remove(imageView);
                deadCells.add(location);
            } else {
                updateGrassImageIfChanged(imageView, grass);
            }
        }
        for (Location location : deadCells) {
            grassImageViews.remove(location);
        }
    }

    private final Map<ImageView, String> lastGrassPicture = new HashMap<>();
    private void updateGrassImageIfChanged(ImageView view, Grass grass) {
        String currentPicture = grass.getPicture();
        String lastPicture = lastGrassPicture.get(view);

        if (!currentPicture.equals(lastPicture)) {
            view.setImage(new Image(getClass().getResource(currentPicture).toExternalForm()));
            lastGrassPicture.put(view, currentPicture);
        }
    }

    private void loadScene(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource(fxml));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }
}
