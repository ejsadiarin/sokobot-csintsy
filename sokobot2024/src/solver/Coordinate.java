package solver;

import java.util.Objects;

public class Coordinate {
    private int x;
    private int y;

    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }

    @Override
    /** Allows us to compare two coordinates together (find out if they are equal) */
    public boolean equals(Object o){
        if(o == this)
            return true;
        
        if(!(o instanceof Coordinate))
            return false;
        
        Coordinate c = (Coordinate) o;
        return x == c.x && y == c.y;
    }

    /** Keeps the contract so that hashCode will produce the same output as equals */
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
