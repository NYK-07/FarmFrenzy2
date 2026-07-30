package org.example.game.Controller;

import org.example.game.Exeptions.InsufficientCoinsException;
import org.example.game.Model.Animals.Animal;
import org.example.game.Model.Animals.AnimalState;
import org.example.game.Model.Animals.Chicken;
import org.example.game.Model.Animals.DomesticAnimal;
import org.example.game.Model.Products.Egg;
import org.example.game.Model.Products.EggPowder;
import org.example.game.Model.Products.Product;
import org.example.game.Model.Warehouse;

public class GameManager {
    private static GameManager instance;
    public static GameManager getInstance(){

        if(instance == null)
            instance = new GameManager();

        return instance;
    }

    private final LevelManager levelManager;
    private Level currentLevel;
    private int currentCoins;
    private int currentTime;

    public static int currentLevelCounter;
    public static int maxLevel;

    private Farm currentFarm;
    private Warehouse currentWarehouse;


    public GameManager() {
        levelManager = new LevelManager();
    }

    public void startLevel(int levelNumber) {
        currentLevel = levelManager.getLevel(levelNumber);
        currentLevelCounter = levelNumber;

        if(currentLevel == null) return;

        currentCoins = currentLevel.getStartCoins();
        currentTime = 0;
        currentFarm = new Farm();
        currentWarehouse = new Warehouse();

        for(Animal animal : currentLevel.getAnimals()) {
            if(animal instanceof DomesticAnimal domesticAnimal) {
                domesticAnimal.reset();
                currentFarm.placeAnimal(animal.getCurrentLocation().getRow(), animal.getCurrentLocation().getCol(), (DomesticAnimal) animal);
            }
        }
    }

    public void addCoins(int amount) {
        currentCoins += amount;
    }
    public void decreaseCoins(int amount) {
        if(amount > currentCoins) {
            throw new InsufficientCoinsException("you dint have enogh money!");
        }
        currentCoins -= amount;
    }
    public void increaseTime() {
            currentTime++;
    }
    public boolean win() {
        if(currentLevel == null) return false;

        for(Mission mission : currentLevel.getMissions()) {
            if(!isMissionCompleted(mission)) {
                return false;
            }
        }
        return true;
    }
    public boolean isGold() {
        if(currentLevel == null) return false;
        return currentTime <= currentLevel.getTime();
    }
    private boolean isMissionCompleted(Mission mission) {
        switch(mission.getProduct()) {
            case CHICKEN:
                return countAliveAnimals(Chicken.class) >= mission.getProductCount();
            case EGG:
                return countWarehouseProducts(Egg.class) >= mission.getProductCount();
            case EGG_POWDER:
                return countWarehouseProducts(EggPowder.class) >= mission.getProductCount();
            default:
                return false;
        }
    }
    private int countAliveAnimals(Class<? extends DomesticAnimal> type) {
        int count = 0;
        for (DomesticAnimal animal : currentFarm.getAllAnimals()) {
            if (animal.getCurrentState() != AnimalState.DEAD && type.isInstance(animal)) {
                count++;
            }
        }
        return count;
    }
    private int countWarehouseProducts(Class<? extends Product> type) {
        int count = 0;
        for (Product product : currentWarehouse.getItems()) {
            if (type.isInstance(product)) {
                count++;
            }
        }
        return count;
    }



    public Level getCurrentLevel() {
        return currentLevel;
    }
    public int getCurrentCoins() {
        return currentCoins;
    }
    public int getCurrentTime() {
        return currentTime;
    }
    public Farm getCurrentFarm() {
        return currentFarm;
    }
    public Warehouse getCurrentWarehouse() {
        return currentWarehouse;
    }
}
