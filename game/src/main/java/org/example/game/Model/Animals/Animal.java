package org.example.game.Model.Animals;

abstract public class Animal {
    private int ID;
    private static int IDcounter = 1;
    private String name;
    private double movementSpeed;
    private String picture;
    private AnimalState currentState;

    public Animal(String name, double movementSpeed, String picture) {
        this.ID = IDcounter++;
        this.name = name;
        this.movementSpeed = movementSpeed;
        this.picture = picture;
    }

    public void changeState(AnimalState state) {
        this.currentState = state;
    }
    public abstract void move();

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getMovementSpeed() {
        return movementSpeed;
    }
    public void setMovementSpeed(double movementSpeed) {
        this.movementSpeed = movementSpeed;
    }
    public String getPicture() {
        return picture;
    }
    public void setPicture(String picture) {
        this.picture = picture;
    }
    public AnimalState getCurrentState() {
        return currentState;
    }
    public void setCurrentState(AnimalState currentState) {
        this.currentState = currentState;
    }
}
