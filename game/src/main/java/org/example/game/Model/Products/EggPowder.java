package org.example.game.Model.Products;

public class EggPowder extends Product{
    private static final int price = 40;
    private static final int volume = 2;
    private static final int lifespan = 20;

    public EggPowder() {
        super("EggPowder","/Images/EggPowder.png",price,volume,lifespan);
    }
}
