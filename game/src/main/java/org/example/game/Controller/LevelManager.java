package org.example.game.Controller;

import org.example.game.Model.Products.ProductType;

import java.util.ArrayList;
import java.util.List;

public class LevelManager {
    private List<Level> levels = new ArrayList<>();

    public LevelManager() {
        loadLevels();
    }

    private void loadLevels() {
        Level level1 = new Level(1,100,120);
        level1.addMissions(new Mission(ProductType.EGG,2));
        levels.add(level1);

        //ست کردن بقیه لول ها
    }

    public Level getLevel(int levelNum) {
        return levels.get(levelNum - 1);
    }
}
