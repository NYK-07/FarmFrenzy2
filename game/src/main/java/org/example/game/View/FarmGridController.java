package org.example.game.View;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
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
import org.example.game.Controller.Manager;
import org.example.game.Database.Repository;
import org.example.game.Exeptions.InsufficientCoinsException;
import org.example.game.Main;
import org.example.game.Model.Animals.Animal;
import org.example.game.Model.Animals.AnimalState;
import org.example.game.Model.Animals.Chicken;
import org.example.game.Model.Animals.DomesticAnimal;
import org.example.game.Model.Grass;
import org.example.game.Model.Location;
import org.example.game.Model.Machines.EggPowderMachine;
import org.example.game.Model.Machines.Machine;
import org.example.game.Model.Products.Egg;
import org.example.game.Model.Products.Product;

import java.io.IOException;
import java.util.*;

public class FarmGridController {

    @FXML
    private GridPane farmGrid;
    @FXML
    private GridPane animalGridWare;
    @FXML
    private GridPane productGridWare;
    @FXML
    private Label nowTimeLabel;
    @FXML
    private Label totalTimeLabel;
    @FXML
    private Label coinLabel;
    @FXML
    private Label machinePrice;
    @FXML
    private Label winLabel;
    @FXML
    private ImageView arrow;
    @FXML
    private ImageView EggPowderMachine;
    @FXML
    private ImageView EggPowderMachineBanner;
    @FXML
    private ImageView silverIcon;
    @FXML
    private ImageView wellEpmty;
    @FXML
    private AnchorPane pane;
    @FXML
    private AnchorPane menuPane;
    @FXML
    private AnchorPane warehousePane;
    @FXML
    private AnchorPane winnerPane;

    Manager manager = Manager.getInstance();
    @FXML
    void menuBTN(MouseEvent event) {
        manager.play_click_sound();
        menuPane.setVisible(true);
        menuPane.toFront();

        if(gameloop != null) gameloop.pause();
        if(timeloop != null) timeloop.pause();
    }
    @FXML
    void menuContinue(MouseEvent event) {
        manager.play_click_sound();
        menuPane.setVisible(false);

        if (gameloop != null) gameloop.play();
        if (timeloop != null) timeloop.play();
    }

    @FXML
    void menuMainmenu(MouseEvent event) throws IOException {
        manager.play_click_sound();
        if (gameloop != null) gameloop.stop();
        if (timeloop != null) timeloop.stop();
        if (machine != null) machine.shutdown();
        loadScene("Home.fxml");
    }

    @FXML
    void menuMap(MouseEvent event) throws IOException {
        manager.play_click_sound();
        if (gameloop != null) gameloop.stop();
        if (timeloop != null) timeloop.stop();
        if (machine != null) machine.shutdown();
        loadScene("LevelsMap.fxml");
    }

    @FXML
    void menuRestart(MouseEvent event) throws IOException {
        manager.play_click_sound();
        if (gameloop != null) gameloop.stop();
        if (timeloop != null) timeloop.stop();
        if (machine != null) machine.shutdown();
        gameManager.startLevel(GameManager.currentLevelCounter);
        loadScene("FarmGrid.fxml");
    }

    @FXML
    void menuSetting(MouseEvent event) {

    }

    @FXML
    void warehouse(MouseEvent event) {
        manager.play_click_sound();
        warehousePane.setVisible(true);
        warehousePane.toFront();
        if(gameloop != null) gameloop.pause();
        if(timeloop != null) timeloop.pause();

        loadWarehouseAnimals();
        loadWarehouseProducts();
    }

    private List<Product> sellSingleProducts = new ArrayList<>();
    private Set<Class<? extends Product>> sellAllProducts = new HashSet<>();
    @FXML
    void saveWarehouse(MouseEvent event) {
        manager.play_click_sound();
        int totalSell = 0;

        for (Product product : sellSingleProducts) {
            totalSell += gameManager.getCurrentWarehouse().sell(product);
        }
        sellAllProducts.removeAll(sellSingleProducts);

        List<Product> productsToSell = new ArrayList<>();

        for(Product pr : gameManager.getCurrentWarehouse().getItems()) {
            if(sellAllProducts.contains(pr.getClass())) {
                productsToSell.add(pr);
            }
        }
        for(Product product : productsToSell) {
            totalSell += gameManager.getCurrentWarehouse().sell(product);
        }

        gameManager.addCoins(totalSell);
        updateCoinLabel();
        sellAllProducts.clear();
        sellSingleProducts.clear();
        closeWarehouse();
    }

    @FXML
    void cancelWarehouse(MouseEvent event) {
        manager.play_click_sound();
        closeWarehouse();
    }
    private void closeWarehouse() {
        sellAllProducts.clear();
        warehousePane.setVisible(false);
        if (gameloop != null) gameloop.play();
        if (timeloop != null) timeloop.play();
    }

    @FXML
    void waterwell(MouseEvent event) {
        manager.play_click_sound();
        if(farm.getWaterWell().fullingWaterWell()) {
            wellEpmty.setVisible(false);
            try {
                gameManager.decreaseCoins(19);
            } catch (InsufficientCoinsException ex) {
                System.out.println(ex.getMessage());
                return;
            }
            updateCoinLabel();
        }
    }

    @FXML
    void addChicken(MouseEvent event) {
        manager.play_click_sound();
        if (gameManager.getCurrentCoins() < 100) return;

        Location freeCell = farm.findEmptyBorderCell();
        if (freeCell == null) return;

        Chicken chicken = new Chicken(freeCell);
        farm.placeAnimal(freeCell.getRow(), freeCell.getCol(), chicken);

        try {
            gameManager.decreaseCoins(100);
        } catch (InsufficientCoinsException ex) {
            System.out.println(ex.getMessage());
            return;
        }
        updateCoinLabel();

        loadNewAnimal(chicken);
    }

    @FXML
    void makeEppPowder(MouseEvent event) {

    }

    @FXML
    void buyEggPowderMachine(MouseEvent event) {
        manager.play_click_sound();
        if(machine != null) return;

        if(gameManager.getCurrentCoins() >= 150) {
            machine = new EggPowderMachine(farm);
            machine.setLocation(new Location(4, 4));
            EggPowderMachine.setVisible(true);
            EggPowderMachineBanner.setVisible(false);
            machinePrice.setVisible(false);

            try {
                gameManager.decreaseCoins(150);
            } catch (InsufficientCoinsException ex) {
                System.out.println(ex.getMessage());
                return;
            }
            updateCoinLabel();
            EggPowderMachine.setOnMouseClicked(e -> feedMachine(machine));
        }
    }

    @FXML
    void nextLevel(MouseEvent event) throws IOException {
        manager.play_click_sound();
        Repository.getInstance().setMaxLevel(gameManager.getCurrentLevel().getLevelNumber() + 1);
        loadScene("LevelsMap.fxml");
    }

    private GameManager gameManager;

    private Farm farm;
    private Map<DomesticAnimal, ImageView> animalImageViews = new HashMap<>();
    private Map<Grass, ImageView> grassImageViews = new HashMap<>();
    private Map<Product, ImageView> productImageViews = new HashMap<>();
    private Timeline gameloop;
    private Timeline timeloop;
    private EggPowderMachine machine;

    @FXML
    public void initialize() {
        gameManager = GameManager.getInstance();
        farm = gameManager.getCurrentFarm();

        arrow.setOpacity(0);
        menuPane.setVisible(false);
        warehousePane.setVisible(false);
        coinLabel.setText(String.valueOf(gameManager.getCurrentLevel().getStartCoins()));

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
            animalImageViews.put(da, image);
        }
    }
    private void loadNewAnimal(DomesticAnimal animal) {
        ImageView image = new ImageView(new Image(getClass().getResource(animal.getPicture()).toExternalForm()));
        image.setFitHeight(50);
        image.setFitWidth(50);
        image.setLayoutX(Farm.toPixelX(animal.getCurrentLocation().getCol()));
        image.setLayoutY(Farm.toPixelY(animal.getCurrentLocation().getRow()));

        pane.getChildren().add(image);
        animalImageViews.put(animal, image);
    }
    private void loadProduct(Product product, int row, int col) {
        ImageView image = new ImageView(new Image(getClass().getResource(product.getPicture()).toExternalForm()));
        image.setFitWidth(40);
        image.setFitHeight(40);
        image.setLayoutX(Farm.toPixelX(col));
        image.setLayoutY(Farm.toPixelY(row));

        image.setOnMouseClicked(e -> collectProductAt(row,col));

        pane.getChildren().add(image);
        productImageViews.put(product, image);
    }

    private void loadTotalTime() {
        int total = gameManager.getCurrentLevel().getTime();
        int totalMin = total / 60;
        int totalSec = total % 60;
        String min = String.valueOf(totalMin);
        String sec = String.valueOf(totalSec);
        if(totalMin < 10) {
            min = "0" + totalMin;
        }
        if(totalSec <= 10) {
            sec = "0" + totalSec;
        }
        totalTimeLabel.setText(min + " : " + sec);
    }
    private void TimeLoop() {
        timeloop = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            gameManager.increaseTime();
            updateTimerLabel();

            if(gameManager.win()) {
                endLevel(true);
            }
        }));
        timeloop.setCycleCount(Timeline.INDEFINITE);
        timeloop.play();
    }
    private void endLevel(boolean won) {
        gameloop.stop();
        timeloop.stop();
        if(machine != null){
            machine.shutdown();
        }

        winnerPane.setVisible(true);
        winnerPane.toFront();
        boolean gold = gameManager.isGold();
        String rank = gold ? "GOLD" : "SILVER";

        if(!gold) {
            silverIcon.setVisible(true);
        }

        winLabel.setText("Congratulation!\nYou Finished This Level.\n-Rank : "+rank);
    }
    private void updateTimerLabel() {
        int total = gameManager.getCurrentTime();
        int min = total / 60;
        int sec = total % 60;
        String minn = String.valueOf(min);
        String secc = String.valueOf(sec);
        if(min < 10) {
            minn = "0" + min;
        }
        if(sec < 10) {
            secc = "0" + sec;
        }
        nowTimeLabel.setText(minn + " : " + secc);
    }
    private void updateCoinLabel() {
        coinLabel.setText(String.valueOf(gameManager.getCurrentCoins()));
    }
    private void GameLoop() {
        gameloop = new Timeline(new KeyFrame(Duration.millis(400), e -> {
            List<DomesticAnimal> deadAnimals = new ArrayList<>();

            for(DomesticAnimal animal : animalImageViews.keySet()) {
                if(animal.getCurrentState() == AnimalState.DEAD) {
                    deadAnimals.add(animal);
                    continue;
                }
                animal.move(farm);
                animalImageViews.get(animal).setLayoutX(Farm.toPixelX(animal.getCurrentLocation().getCol()));
                animalImageViews.get(animal).setLayoutY(Farm.toPixelY(animal.getCurrentLocation().getRow()));

                checkNewProduct(animal);
            }
            for(DomesticAnimal dead : deadAnimals) {
                removeAnimalImage(dead);
            }
            refreshGrassImage();
            Product machineOutput = farm.getProductAt(4, 5);
            if (machineOutput != null && !productImageViews.containsKey(machineOutput)) {
                loadMachineOutput(machineOutput);
            }
        }));
        gameloop.setCycleCount(Timeline.INDEFINITE);
        gameloop.play();
    }
    private void checkNewProduct(DomesticAnimal animal) {
        int row = animal.getCurrentLocation().getRow();
        int col = animal.getCurrentLocation().getCol();

        Product product = farm.getProductAt(row,col);
        if(product != null && !productImageViews.containsKey(product)) {
            loadProduct(product,row,col);
        }
    }
    private void removeAnimalImage(DomesticAnimal animal) {
        ImageView image = animalImageViews.remove(animal);
        if(image != null) {
            pane.getChildren().remove(image);
        }
        farm.removeAnimal(animal.getCurrentLocation().getRow(),animal.getCurrentLocation().getCol());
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
                wellEpmty.setVisible(true);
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
    private void collectProductAt(int row, int col) {
        Product product = farm.getProductAt(row,col);
        if(product == null) return;

        if(product.collect(gameManager.getCurrentWarehouse())) {
            farm.removeProduct(row,col);
            removeProductImage(product);
        }
    }
    private void removeProductImage(Product product) {
        ImageView view = productImageViews.remove(product);
        if (view != null) {
            pane.getChildren().remove(view);
        }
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

    private void loadWarehouseProducts() {
    productGridWare.getChildren().clear();

    Map<String, List<Product>> productGroups = new HashMap<>();

    for (Product product : gameManager.getCurrentWarehouse().getItems()) {
        productGroups.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product);
    }

    int row = 0;

    for (Map.Entry<String, List<Product>> entry : productGroups.entrySet()) {

        Product product = entry.getValue().get(0);
        int count = entry.getValue().size();

        ImageView image = new ImageView(new Image(getClass().getResource(product.getPicture()).toExternalForm()));
        image.setFitWidth(35);
        image.setFitHeight(35);

        Label info = new Label(product.getName() + "  x" + count + "  (" + product.getPrice() + "$)");
        info.setStyle("-fx-text-fill: white; -fx-font-size: 16");

        CheckBox singleCheckBox = new CheckBox("One");
        singleCheckBox.selectedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                sellSingleProducts.add(product);
            } else {
                sellSingleProducts.remove(product);
            }
        });

        CheckBox allCheckBox = new CheckBox("All");
        allCheckBox.selectedProperty().addListener(((obs, oldVal, newVal) -> {
            if(newVal) {
                sellAllProducts.add(product.getClass());
            }else {
                sellAllProducts.remove(product.getClass());
            }
        }));

        productGridWare.add(image, 0, row);
        productGridWare.add(info, 1, row);
        productGridWare.add(singleCheckBox, 2, row);
        productGridWare.add(allCheckBox, 3, row);

        row++;
    }
}
    private void loadWarehouseAnimals() {
        animalGridWare.getChildren().clear();

        Map<String, List<DomesticAnimal>> animalGroups = new HashMap<>();
        for (DomesticAnimal animal : farm.getAllAnimals()) {
            if (animal.getCurrentState() == AnimalState.DEAD) continue;
            animalGroups.computeIfAbsent(animal.getName(), k -> new ArrayList<>()).add(animal);
        }

        int row = 0;
        for (Map.Entry<String, List<DomesticAnimal>> entry : animalGroups.entrySet()) {
            DomesticAnimal sample = entry.getValue().get(0);
            int count = entry.getValue().size();

            ImageView image = new ImageView(new Image(getClass().getResource(sample.getPicture()).toExternalForm()));
            image.setFitWidth(35);
            image.setFitHeight(35);

            Label info = new Label("  " + sample.getName() + "  x" + count);
            info.setStyle("-fx-text-fill: white; -fx-font-size: 16");

            animalGridWare.add(image, 0, row);
            animalGridWare.add(info, 1, row);
            row++;
        }
    }

    private void feedMachine(Machine machine) {
        if(!(machine instanceof EggPowderMachine eggPowderMachine)) return;

        Product egg = null;
        for(Product p : gameManager.getCurrentWarehouse().getItems()) {
            if(p instanceof Egg) {
                egg = p;
                break;
            }
        }
        if(egg == null) return;

        if(gameManager.getCurrentWarehouse().remove(egg)) {
            eggPowderMachine.addInput((Egg) egg);
        }
    }
    private void loadMachineOutput(Product product) {
        ImageView image = new ImageView(new Image(getClass().getResource(product.getPicture()).toExternalForm()));
        image.setFitWidth(40);
        image.setFitHeight(40);

        image.setLayoutX(305 + 10);
        image.setLayoutY(320 + 60);

        image.setOnMouseClicked(e -> collectProductAt(4, 5));

        pane.getChildren().add(image);
        productImageViews.put(product, image);
    }

    private void loadScene(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource(fxml));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }
}
