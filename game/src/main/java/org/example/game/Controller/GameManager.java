package org.example.game.Controller;

import org.example.game.Database.DatabaseConnection;
import org.example.game.Model.Animals.Animal;
import org.example.game.Model.Animals.DomesticAnimal;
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
        currentTime = currentLevel.getTime();
        currentFarm = new Farm();
        currentWarehouse = new Warehouse();

        for(Animal animal : currentLevel.getAnimals()) {
            if(animal instanceof DomesticAnimal)
                currentFarm.placeAnimal(animal.getCurrentLocation().getRow(),animal.getCurrentLocation().getCol(),(DomesticAnimal) animal);
        }
    }

    public void addCoins(int amount) {
        currentCoins += amount;
    }
    public void decreaseCoins(int amount) {
        currentCoins -= amount;
    }
    public void decreaseTime() {
        if(currentTime > 0) {
            currentTime--;
        }
    }
    public boolean win() {
        //منطق بردن بازی رو باید بنویسم
        return false;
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
