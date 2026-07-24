package org.example.game.Controller;

import org.example.game.Model.Animals.Animal;

import java.util.ArrayList;
import java.util.List;

public class Level {
    private int levelNumber;
    private int startCoins;
    private int time;
    private List<Mission> missions;
    private List<Animal> animals;

    public Level(int levelNumber, int startCoins, int time) {
        this.levelNumber = levelNumber;
        this.startCoins = startCoins;
        this.time = time;

        missions = new ArrayList<>();
        animals = new ArrayList<>();
    }

    public int getLevelNumber() {
        return levelNumber;
    }
    public void setLevelNumber(int levelNumber) {
        this.levelNumber = levelNumber;
    }
    public int getStartCoins() {
        return startCoins;
    }
    public void setStartCoins(int startCoins) {
        this.startCoins = startCoins;
    }
    public int getTime() {
        return time;
    }
    public void setTime(int time) {
        this.time = time;
    }
    public List<Mission> getMissions() {
        return missions;
    }
    public void addMission(Mission mission) {
        missions.add(mission);
    }
    public List<Animal> getAnimals() {
        return animals;
    }
    public void addAnimals(Animal animal) {
        animals.add(animal);
    }
}
