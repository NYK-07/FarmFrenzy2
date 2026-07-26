package org.example.game.Model;

import org.example.game.Model.Products.Product;

import java.util.ArrayList;
import java.util.List;

public class Warehouse {
    private static final int Capacity = 45;
    private final List<Product> items;

    public Warehouse() {
        this.items = new ArrayList<>();
    }


    public int getUsedCapacity() {
        int used = 0;
        for(Product p : items) {
            used += p.getVolume();
        }
        return used;
    }
    public int getFreeCapacity() {
        return Capacity - getUsedCapacity();
    }

    public synchronized boolean add(Product item) {
        if(getUsedCapacity() + item.getVolume() > Capacity) return false;

        items.add(item);
        return true;
    }
    public synchronized boolean remove(Product item) {
        return items.remove(item);
    }
    public synchronized int sell(Product item) {
        if(!items.contains(item)) return 0;

        items.remove(item);
        return item.getPrice();
    }

    public List<Product> getItems() {
        return new ArrayList<>(items);
    }
}
