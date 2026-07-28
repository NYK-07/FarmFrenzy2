package org.example.game.Model;

import org.example.game.Controller.Farm;

public class WaterWell {
    private final int TotalVolume = 5;
    private int currentVolume;

    public WaterWell() {
        this.currentVolume = 5;
    }

    public boolean tryPlantGrass(Farm farm, int row, int col) {
        if(currentVolume <= 0) return false;

        boolean planted = farm.plantGrass(row,col);
        if(planted) {
            decreaseWaterForGrass();
        }
        return planted;
    }
    public void decreaseWaterForGrass() {
        currentVolume--;
    }
    public boolean fullingWaterWell() {
        if(isFull()) return false;
        currentVolume = TotalVolume;
        return true;
    }
    public boolean isFull() {
        return this.currentVolume >= TotalVolume;
    }
    public boolean isEmpty() {
        return this.currentVolume == 0;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }
}
