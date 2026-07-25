package org.example.game.Model;

public class Grass {
    private final int MAX_HP = 100;
    private int health;
    private Location location;

    public Grass(Location location) {
        this.location = location;
        this.health = MAX_HP;
    }

    public void eating() {
        this.health -= 20;
        if(this.health < 0) {
            this.health = 0;
        }
    }
    public boolean isDead() {
        return this.health <= 0;
    }

    public int getHealth() {
        return health;
    }
    public Location getLocation() {
        return location;
    }
}
