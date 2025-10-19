package solver;
import java.util.HashSet;
import java.util.Objects;

public class GameState {
    private final Coordinate playerPos;
    private final HashSet<Coordinate> cratesPos;
    private final String moveSet;
    private int heuristicCost;  // Best this be final, but will depend on other implementation
    
    public int getHeuristicCost() {
        return heuristicCost;
    }

    public void setHeuristicCost(int heuristicCost) {
        this.heuristicCost = heuristicCost;
    }

    public GameState(Coordinate playerPos, HashSet<Coordinate> cratesPos, String moveSet){
        this.playerPos = playerPos;
        this.cratesPos = cratesPos;
        this.moveSet = moveSet;
    }

    //so that we can use equals to compare two GameState
    @Override
    public boolean equals(Object o){
        if(o == this)
            return true;
    
        if(!(o instanceof GameState))
            return false;
        
        GameState c = (GameState) o;

        return this.playerPos.equals(c.playerPos) && this.cratesPos.equals(c.cratesPos);
    }

    //since java Objects, by default, all have different hashes when stored (even if their contents are equal), 
    //we need to override the hashCode method 
    @Override
    public int hashCode() {
        return Objects.hash(playerPos, cratesPos);
    }

    public Coordinate getPlayerPos() {
        return playerPos;
    }

    public HashSet<Coordinate> getCratesPos() {
        return cratesPos;
    }

    public String getMoveSet() {
        return moveSet;
    }
}
