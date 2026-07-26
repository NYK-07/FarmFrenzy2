package org.example.game.Model;

public class Location {
    private int x;
    private int y;

    public Location(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Location)) return false;
        Location other = (Location) obj;
        return this.getRow() == other.getRow() && this.getCol() == other.getCol();
    }

    @Override
    public int hashCode() {
        return getRow() * 31 + getCol();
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
