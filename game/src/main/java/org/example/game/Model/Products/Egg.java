package org.example.game.Model.Products;

public class Egg extends Product {
    private static final int price = 10;
    private static final int volume = 1;
    private static final int lifespan = 15;

    public Egg() {
        super("EGG", "/Images/EGG.png",price,volume,lifespan);
    }
}
