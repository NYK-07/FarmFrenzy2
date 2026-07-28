package org.example.game.Model.Animals;

import org.example.game.Controller.Farm;
import org.example.game.Model.Grass;
import org.example.game.Model.Location;
import org.example.game.Model.Products.Product;

public abstract class DomesticAnimal extends  Animal{
    private Product production;
    private int hunger;
    private Location firstLocation;
    private Location targetLocation;
    private static final int productionPerFeedTime = 2;
    private int feedCounter = 0;

    public DomesticAnimal(String name, double movementSpeed, String picture, Location firstLocation) {
        super(name, movementSpeed, picture, firstLocation);
        this.firstLocation = firstLocation;
        this.targetLocation = null;
        this.hunger = 0;
    }

    @Override
    public void move(Farm farm) {
        if (getCurrentState() == AnimalState.DEAD) return;
        updateHunger(farm);
        if (getCurrentState() == AnimalState.DEAD) return;
        if (targetLocation == null) {
            updateProduction(farm);
            return;
        }

        changeState(AnimalState.WALKING);
        Location current = getCurrentLocation();
        int row = Integer.compare(targetLocation.getRow(), current.getRow());
        int col = Integer.compare(targetLocation.getCol(), current.getCol());

        if (row != 0) {
            current.setRow(current.getRow() + row);
        } else if (col != 0) {
            current.setCol(current.getCol() + col);
        }

        if (getCurrentLocation().equals(targetLocation)) {
            afterArrive(farm);
        }
    }
    private void updateHunger(Farm farm) {
        hunger += 3;

        if(hunger >= 100) {
            changeState(AnimalState.DEAD);
            return;
        }
        if(hunger >= 60 && getCurrentState()==AnimalState.IDLE) {
            if(getCurrentState() == AnimalState.IDLE) {
                changeState(AnimalState.HUNGRY);
            }
            if(getCurrentState() == AnimalState.HUNGRY && targetLocation == null) {
                targetLocation = farm.findNearestGrass(getCurrentLocation().getRow(), getCurrentLocation().getCol());
            }
        }
    }
    private void afterArrive(Farm farm) {
        if(!getCurrentLocation().equals(firstLocation)) {
            Grass grass = farm.getGrassAt(targetLocation.getRow(), targetLocation.getCol());
            if(grass != null) {
                feed(grass);
                if(grass.isDead()) {
                    farm.removeGrass(targetLocation.getRow(),targetLocation.getCol());
                }
            }
            targetLocation = firstLocation;
        } else {
            changeState(AnimalState.IDLE);
            targetLocation = null;
        }
    }

    public void feed(Grass grass) {
        changeState(AnimalState.EATING);
        grass.eating();
        this.hunger = 0;
    }

    private void updateProduction(Farm farm) {
        int row = getCurrentLocation().getRow();
        int col = getCurrentLocation().getCol();

        if(farm.getProductAt(row,col) != null) return;

        feedCounter++;
        if(feedCounter >= productionPerFeedTime) {
            produceProduct(farm);
            feedCounter = 0;
        }
    }

    public void produceProduct(Farm farm) {
        int row = getCurrentLocation().getRow();
        int col = getCurrentLocation().getCol();

        if(farm.getProductAt(row,col) != null) return;

        changeState(AnimalState.PRODUCING);
        this.production = createProduct();

        farm.placeProduct(this.production,row,col);
        this.production.spawn(getCurrentLocation(), () -> {
            farm.removeProduct(row,col);
        });
        changeState(AnimalState.IDLE);
    }
    protected abstract Product createProduct();



    public int getHunger() {
        return hunger;
    }
    public void setHunger(int hunger) {
        this.hunger = hunger;
    }
    public Product getProduction() {
        return production;
    }
    public void setProduction(Product production) {
        this.production = production;
    }
    public Location getTargetLocation() {
        return targetLocation;
    }
    public void setTargetLocation(Location targetLocation) {
        this.targetLocation = targetLocation;
    }
    public Location getFirstLocation() {
        return firstLocation;
    }
    public void setFirstLocation(Location firstLocation) {
        this.firstLocation = firstLocation;
    }
}
