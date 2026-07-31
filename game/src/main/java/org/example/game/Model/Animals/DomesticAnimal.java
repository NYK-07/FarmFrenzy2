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
    private static final long productionTime = 10000;
    private long lastProduceTime = System.currentTimeMillis();
    private static final int eatingTime = 5;
    private int eatingRemain = 0;

    public DomesticAnimal(String name, double movementSpeed, String picture, Location firstLocation) {
        super(name, movementSpeed, picture, firstLocation);
        this.firstLocation = new Location(firstLocation.getRow(), firstLocation.getCol());
        this.targetLocation = null;
        this.hunger = 0;
    }

    @Override
    public void move(Farm farm) {
        if (getCurrentState() == AnimalState.DEAD) return;
        if (getCurrentState() == AnimalState.EATING) {
            if (eatingRemain > 0) {
                eatingRemain--;
                return;
            }
            targetLocation = firstLocation;
        }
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
        }
        if (col != 0) {
            current.setCol(current.getCol() + col);
        }

        if (getCurrentLocation().equals(targetLocation)) {
            afterArrive(farm);
        }
    }
    private void updateHunger(Farm farm) {
        this.hunger += 3;

        if(this.hunger >= 100) {
            if(targetLocation != null) {
                farm.releaseGrass(targetLocation);
            }
            changeState(AnimalState.DEAD);
            return;
        }
        if(this.hunger >= 60 && targetLocation==null && getCurrentState()==AnimalState.IDLE) {

            changeState(AnimalState.HUNGRY);

            Location grassLocation = farm.findNearestGrass(getCurrentLocation().getRow(),getCurrentLocation().getCol());
            if(grassLocation != null) {
                farm.reserveGrass(grassLocation);
                targetLocation = grassLocation;
            }
        }
    }
    private void afterArrive(Farm farm) {
        if(!getCurrentLocation().equals(firstLocation)) {
            Grass grass = farm.getGrassAt(targetLocation.getRow(), targetLocation.getCol());
            farm.releaseGrass(targetLocation);

            if(grass != null) {
                feed(grass);
                if(grass.isDead()) {
                    farm.removeGrass(targetLocation.getRow(),targetLocation.getCol());
                }
                eatingRemain = eatingTime;
                targetLocation = null;
            }else {
                Location newTarget = farm.findNearestGrass(getCurrentLocation().getRow(), getCurrentLocation().getCol());
                if (newTarget != null) {
                    farm.reserveGrass(newTarget);
                    targetLocation = newTarget;
                } else {
                    targetLocation = firstLocation;
                }
            }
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
        if(this.hunger >= 70) return;

        int row = getCurrentLocation().getRow();
        int col = getCurrentLocation().getCol();

        if(farm.getProductAt(row,col) != null) return;

        long currentTime = System.currentTimeMillis();
        if(currentTime - lastProduceTime >= productionTime) {
            produceProduct(farm);
            lastProduceTime = currentTime;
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

    public void reset() {
        this.hunger = 0;
        this.production = null;
        this.targetLocation = null;
        this.lastProduceTime = System.currentTimeMillis();
        setCurrentLocation(new Location(firstLocation.getRow(), firstLocation.getCol()));
        changeState(AnimalState.IDLE);
    }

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
