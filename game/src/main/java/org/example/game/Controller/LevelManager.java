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

        Level level4 = new Level(4,200,200);
        level4.addMission(new Mission(MissionProductType.EGG,8));
        level4.addMission(new Mission(MissionProductType.CHICKEN,4));
        level4.addMission(new Mission(MissionProductType.EGG_POWDER,4));
        level4.addAnimals(new Chicken(new Location(0,0)));
        level4.addAnimals(new Chicken(new Location(1,0)));
        level4.addAnimals(new Chicken(new Location(3,0)));
        levels.add(level4);

        Level level5 = new Level(5,250,220);
        level5.addMission(new Mission(MissionProductType.EGG,10));
        level5.addMission(new Mission(MissionProductType.CHICKEN,5));
        level5.addMission(new Mission(MissionProductType.EGG_POWDER,6));
        level5.addAnimals(new Chicken(new Location(0,0)));
        level5.addAnimals(new Chicken(new Location(1,0)));
        level5.addAnimals(new Chicken(new Location(3,0)));
        levels.add(level5);

        Level level6 = new Level(6,300,250);
        level6.addMission(new Mission(MissionProductType.EGG,12));
        level6.addMission(new Mission(MissionProductType.CHICKEN,6));
        level6.addMission(new Mission(MissionProductType.EGG_POWDER,8));
        level6.addAnimals(new Chicken(new Location(0,0)));
        level6.addAnimals(new Chicken(new Location(1,0)));
        level6.addAnimals(new Chicken(new Location(3,0)));
        levels.add(level6);
    }

    public Level getLevel(int levelNum) {
        return levels.get(levelNum - 1);
    }
}
