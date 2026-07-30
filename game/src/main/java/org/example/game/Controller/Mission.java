package org.example.game.Controller;

import org.example.game.Model.Products.MissionProductType;

public class Mission {
    private MissionProductType product;
    private int productCount;

    public Mission(MissionProductType product, int productCount) {
        this.product = product;
        this.productCount = productCount;
    }

    @Override
    public String toString() {
        return "- " + product.name() + " " + productCount + "x";
    }

    public MissionProductType getProduct() {
        return product;
    }
    public int getProductCount() {
        return productCount;
    }
}
