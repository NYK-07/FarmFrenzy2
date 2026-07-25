package org.example.game.Model;

public class Location {
    private int x;
    private int y;

    public Location(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getRow() {
        return x;
    }
    public void setRow(int x) {
        this.x = x;
    }
    public int getCol() {
        return y;
    }
    public void setCol(int y) {
        this.y = y;
    }
}
