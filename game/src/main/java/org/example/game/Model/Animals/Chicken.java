package org.example.game.Model.Animals;

import org.example.game.Model.Products.Egg;

public class Chicken extends DomesticAnimal {
    private static final int movementSpeed = 10;
    private static final String picture = "/Images/Chicken.png";

    public Chicken() {
        super("Chicken",movementSpeed,picture,);
    }

}
