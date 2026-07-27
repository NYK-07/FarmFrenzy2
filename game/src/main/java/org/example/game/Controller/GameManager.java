package org.example.game.Controller;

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


    public GameManager() {
        levelManager = new LevelManager();
    }

    public void startLevel(int levelNumber) {
        currentLevel = levelManager.getLevel(levelNumber);
        currentLevelCounter = levelNumber;

        if(currentLevel == null) return;

        currentCoins = currentLevel.getStartCoins();
        currentTime = currentLevel.getTime();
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
}
