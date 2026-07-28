package org.example.game.Model;

public class Grass {
    private final int MAX_HP = 100;
    private int health;
    private Location location;
    private final String FreshGrassPicture = "/Images/Grass.png";
    private final String MidGrassPicture = "/Images/MidGrass.png";
    private final String DieGrassPicture = "/Images/DiedGrass.png";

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
    public String getPicture() {
        if(health >= 70) {
            return FreshGrassPicture;
        }else if(health >= 30) {
            return MidGrassPicture;
        } else {
            return DieGrassPicture;
        }
    }
}
