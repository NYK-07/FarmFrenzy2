package org.example.game.Controller;

import org.example.game.Main;
import org.example.game.Model.Animals.DomesticAnimal;
import org.example.game.Model.Grass;
import org.example.game.Model.Location;
import org.example.game.Model.Products.Product;
import org.example.game.Model.WaterWell;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Farm {
    private Grass[][] grassGrid = new Grass[5][6];
    private DomesticAnimal[][] animalGrid = new DomesticAnimal[5][6];
    private Product[][] productGrid = new Product[5][6];
    private final WaterWell waterWell;

    public Farm() {
        this.waterWell = new WaterWell();
    }
    public WaterWell getWaterWell() {
        return waterWell;
    }

    public boolean isCenter(int row, int col) {
        return row >= 1 && row <= 3 && col >= 2 && col<=3;
    }

    public boolean plantGrass(int row, int col) {
        if(!isCenter(row,col)) return false;
        if(grassGrid[row][col] != null) return false;

        grassGrid[row][col] = new Grass(new Location(row,col));
        return true;
    }
    public void removeGrass(int row, int col) {
        grassGrid[row][col] = null;
    }

    public boolean placeAnimal(int row, int col, DomesticAnimal animal) {
        if(isCenter(row,col)) return false;
        if(animalGrid[row][col] != null) return false;

        animalGrid[row][col] = animal;
        return true;
    }
    public void removeAnimal(int row, int col) {
        animalGrid[row][col] = null;
    }

    public boolean placeProduct(Product product, int row, int col) {
        if(productGrid[row][col] != null) return false;
        productGrid[row][col] = product;
        return true;
    }
    public void removeProduct(int row, int col) {
        productGrid[row][col] = null;
    }

    public Location findNearestGrass(int animalRow, int animalCol) {
        Location nearest = null;
        double minDis = 2000;

        for(int r=1; r<=3; r++) {
            for(int c=2; c<=3; c++) {
                Grass g = grassGrid[r][c];

                if(g!=null && !g.isDead() && !reservedGrass.contains(new Location(r,c))) {

                    double distance = Math.sqrt(Math.abs(animalRow - r) + Math.abs(animalCol - c));

                    if(distance < minDis) {
                        minDis = distance;
                        nearest = new Location(r,c);
                    }
                }
            }
        }
        return nearest;
    }

    public Location findEmptyBorderCell() {
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 6; c++) {
                if (!isCenter(r, c) && animalGrid[r][c] == null) {
                    return new Location(r, c);
                }
            }
        }
        return null;
    }

    public List<DomesticAnimal> getAllAnimals() {
        List<DomesticAnimal> animals = new ArrayList<>();
        for(int r=0; r<5; r++) {
            for(int c=0; c<6; c++) {
                if(animalGrid[r][c] != null) {
                    animals.add(animalGrid[r][c]);
                }
            }
        }
        return animals;
    }

    public Grass getGrassAt(int row, int col) {
        return grassGrid[row][col];
    }
    public DomesticAnimal getAnimalAt(int row, int col) {
        return animalGrid[row][col];
    }
    public Product getProductAt(int row, int col) {
        return productGrid[row][col];
    }

    private final Set<Location> reservedGrass = new HashSet<>();

    public boolean reserveGrass(Location location) {
        return reservedGrass.add(location);
    }
    public void releaseGrass(Location location) {
        if (location != null) {
            reservedGrass.remove(location);
        }
    }

    public static double toPixelX(int col) {
        return 220 + 30 + (col*100);
    }
    public static double toPixelY(int row) {
        return 260 + 15 + (row*60);
    }
}
