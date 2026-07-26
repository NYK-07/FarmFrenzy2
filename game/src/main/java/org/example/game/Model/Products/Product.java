package org.example.game.Model.Products;

import javafx.animation.PauseTransition;
import javafx.util.Duration;
import org.example.game.Model.Location;
import org.example.game.Model.Warehouse;

public abstract class Product {
    private int ID;
    private static int IDcounter = 1;
    private String name;
    private String picture;
    private Location location;
    private int price;
    private int volume;
    private int lifespan;

    private PauseTransition expirationTimer;
    private Runnable onExpire;

    public Product(String name, String picture, int price, int volume, int lifespan) {
        this.ID = IDcounter++;
        this.name = name;
        this.picture = picture;
        this.price = price;
        this.volume = volume;
        this.lifespan = lifespan;
    }

    public void spawn(Location location, Runnable onExpire) {
        this.location = location;
        this.onExpire = onExpire;

        expirationTimer = new PauseTransition(Duration.seconds(lifespan));
        expirationTimer.setOnFinished(e -> expire());
        expirationTimer.play();
    }
    public boolean collect(Warehouse warehouse) {
        if(warehouse.add(this)) {
            stopTimer();
            return true;
        }
        return false;
    }
    private void expire() {
        stopTimer();
        if(onExpire != null) {
            onExpire.run();
        }
    }
    private void stopTimer() {
        if(expirationTimer != null) {
            expirationTimer.stop();
        }
    }

    public Location getLocation() {
        return location;
    }
    public void setLocation(Location location) {
        this.location = location;
    }
    public int getID() {
        return ID;
    }
    public void setID(int ID) {
        this.ID = ID;
    }
    public int getLifespan() {
        return lifespan;
    }
    public void setLifespan(int lifespan) {
        this.lifespan = lifespan;
    }
    public int getVolume() {
        return volume;
    }
    public void setVolume(int volume) {
        this.volume = volume;
    }
    public String getPicture() {
        return picture;
    }
    public void setPicture(String picture) {
        this.picture = picture;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
