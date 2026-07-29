package org.example.game.Model.Animals;

import org.example.game.Controller.Farm;
import org.example.game.Model.Location;

abstract public class Animal {
    private int ID;
    private static int IDcounter = 1;
    private String name;
    private double movementSpeed;
    private String picture;
    private AnimalState currentState;
    private Location currentLocation;

    public Animal(String name, double movementSpeed, String picture, Location currentLocation) {
        this.ID = IDcounter++;
        this.name = name;
        this.movementSpeed = movementSpeed;
        this.picture = picture;
        this.currentState = AnimalState.IDLE;
        this.currentLocation = new Location(currentLocation.getRow(), currentLocation.getCol());
    }

    public void changeState(AnimalState state) {
        this.currentState = state;
    }
    public abstract void move(Farm farm);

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
    public Location getCurrentLocation() {
        return currentLocation;
    }
    public void setCurrentLocation(Location currentLocation) {
        this.currentLocation = currentLocation;
    }
}
