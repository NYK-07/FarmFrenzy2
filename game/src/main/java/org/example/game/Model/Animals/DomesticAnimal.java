package org.example.game.Model.Animals;

import org.example.game.Model.Products.Product;

public class DomesticAnimal extends  Animal{
    private Product production;
    private int hunger;

    public DomesticAnimal(String name, double movementSpeed, String picture, Product product) {
        super(name, movementSpeed, picture);
        this.hunger = 0;
        this.production = product;
    }

    @Override
    public void move() {

    }

    //یادم باشه متد هاشو بزارم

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
}
