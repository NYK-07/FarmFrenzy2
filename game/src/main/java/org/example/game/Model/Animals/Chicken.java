package org.example.game.Model.Animals;

import org.example.game.Model.Location;
import org.example.game.Model.Products.Egg;
import org.example.game.Model.Products.Product;

public class Chicken extends DomesticAnimal {
    private static final int movementSpeed = 10;
    private static final String picture = "/Images/Chicken.png";

    public Chicken(Location firstLocation) {
        super("Chicken",movementSpeed,picture,firstLocation);
    }

    @Override
    protected Product createProduct() {
        return new Egg();
    }
}
