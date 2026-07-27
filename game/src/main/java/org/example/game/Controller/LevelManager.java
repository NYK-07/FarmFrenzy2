package org.example.game.Controller;

import org.example.game.Model.Animals.Chicken;
import org.example.game.Model.Location;
import org.example.game.Model.Products.MissionProductType;

import java.util.ArrayList;
import java.util.List;

public class LevelManager {
    private List<Level> levels = new ArrayList<>();

    public LevelManager() {
        loadLevels();
    }

    private void loadLevels() {
        Level level1 = new Level(1,100,120);
        level1.addMission(new Mission(MissionProductType.EGG,4));
        level1.addAnimals(new Chicken(new Location(0,0)));
        level1.addAnimals(new Chicken(new Location(1,0)));
        levels.add(level1);

        Level level2 = new Level(2,90,150);
        level2.addMission(new Mission(MissionProductType.EGG,6));
        level2.addMission(new Mission(MissionProductType.CHICKEN,3));
        level2.addAnimals(new Chicken(new Location(0,0)));
        level2.addAnimals(new Chicken(new Location(1,0)));
        levels.add(level2);

        Level level3 = new Level(3,190,180);
        level3.addMission(new Mission(MissionProductType.EGG,6));
        level3.addMission(new Mission(MissionProductType.CHICKEN,3));
        level3.addMission(new Mission(MissionProductType.EGG_POWDER,2));
        level3.addAnimals(new Chicken(new Location(0,0)));
        level3.addAnimals(new Chicken(new Location(1,0)));
        levels.add(level3);
    }

    public Level getLevel(int levelNum) {
        return levels.get(levelNum - 1);
    }
}
