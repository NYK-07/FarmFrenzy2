package org.example.game.Controller;

import org.example.game.Model.Products.ProductType;

public class Mission {
    private ProductType product;
    private int productCount;

    public Mission(ProductType product, int productCount) {
        this.product = product;
        this.productCount = productCount;
    }
}
