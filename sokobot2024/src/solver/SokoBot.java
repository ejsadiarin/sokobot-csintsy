package solver;
import java.util.HashSet;

public class SokoBot {

    private GameState initialState;
    private HashSet<Coordinate> goalPositions;

    /**
     * Reads the level data for the initial state of the sokoban level. This function
     * MUST be called from solveSokobanPuzzle.
     * @param width width of the map
     * @param height height of the map
     * @param mapData
     * @param itemsData
     * @return initial game state
     */
    private void initialize(int width, int height, char[][] mapData, char[][] itemsData) {
        Coordinate iPlayerPos = null;
        HashSet<Coordinate> iCratesPos = new HashSet<>();
        
        this.goalPositions = new HashSet<>();

        /** Loops through the map and item data to retrieve locations. yCoordinate starts from the top (0 = highest point) */
        for(int yCoord = 0; yCoord < height; yCoord++) {
            for(int xCoord = 0; xCoord < width; xCoord++) {
                if(itemsData[yCoord][xCoord] == '@')
                    iPlayerPos = new Coordinate(xCoord, yCoord);
                else if(itemsData[yCoord][xCoord] == '$')
                    iCratesPos.add(new Coordinate(xCoord, yCoord));
                if(mapData[yCoord][xCoord] == '.')
                    this.goalPositions.add(new Coordinate(xCoord, yCoord));
            }
        }

        this.initialState = new GameState(iPlayerPos, iCratesPos, "");
    }

    private boolean isSolved(HashSet<Coordinate> crates, HashSet<Coordinate> goals) {
        for (Coordinate crate : crates) 
            if (!goals.contains(crate)) 
                return false;

        return true;
    }

  private boolean isMoveValid(Coordinate nextPlayerPos, GameState curr, char[][] mapData){
        //wall checker
        if(mapData[nextPlayerPos.getY()][nextPlayerPos.getX()] == '#')
            return false;
        
        //push checker
        if(curr.getCratesPos().contains(nextPlayerPos))
            return isPushValid(nextPlayerPos, curr, mapData);

        return true;
    }

    private boolean isPushValid(Coordinate nextPlayerPos, GameState curr, char[][] mapData){

        int dx = nextPlayerPos.getX() - curr.getPlayerPos().getX();
        int dy = nextPlayerPos.getY() - curr.getPlayerPos().getY();

        Coordinate pushedCratePos = new Coordinate(nextPlayerPos.getX() + dx, nextPlayerPos.getY() + dy);

        //checker for wall or other crate in the path of the pushed crate
        if(mapData[pushedCratePos.getY()][pushedCratePos.getX()] == '#' || curr.getCratesPos().contains(pushedCratePos))
            return false;
        else if(isStuckInCorner(pushedCratePos, mapData, curr.getCratesPos(), goalPositions))
            return false;
        else if (isStuckOnEdge(pushedCratePos, mapData, dx, dy))
            return false;

        return true;
    }

    private boolean isStuckInCorner(Coordinate cratePos, char[][] mapData, HashSet<Coordinate> cratesPos, HashSet<Coordinate> goalsPos) {
        // If the crate is on a goal position, it is not considered stuck
        if (goalsPos.contains(cratePos)) {
            return false;
        }
    
        // Check for walls surrounding the crate position
        boolean wallLeft = mapData[cratePos.getY()][cratePos.getX() - 1] == '#';
        boolean wallRight = mapData[cratePos.getY()][cratePos.getX() + 1] == '#';
        boolean wallUp = mapData[cratePos.getY() - 1][cratePos.getX()] == '#';
        boolean wallDown = mapData[cratePos.getY() + 1][cratePos.getX()] == '#';
    
        if ((wallLeft && wallUp) || (wallLeft && wallDown) || (wallRight && wallUp) || (wallRight && wallDown)) {
            return true;
        }
    
        return false;

    }

    private boolean isStuckOnEdge(Coordinate cratePos, char[][] mapData, int dx, int dy) {

        if(dx != 0) {
            int upperBound = -1, lowerBound = -1, increment = 1;

            while(upperBound == -1 || lowerBound == -1) {
                if(upperBound == -1 && mapData[cratePos.getY() + increment][cratePos.getX()] == '#')
                    upperBound = cratePos.getY() + increment;
                if(lowerBound == -1 && mapData[cratePos.getY() - increment][cratePos.getX()] == '#')
                    lowerBound = cratePos.getY() - increment;
                increment++;
            }

            for(int i = lowerBound+1; i < upperBound; i++) {
                if(mapData[i][cratePos.getX()] == '.')
                    return false;   // edge Contains Goal
                if(mapData[i][cratePos.getX() + dx] != '#')
                    return false;   // edge contains gap
            }
        } else if(dy != 0) {
            int upperBound = -1, lowerBound = -1, increment = 1;

            while(upperBound == -1 || lowerBound == -1) {
                if(upperBound == -1 && mapData[cratePos.getY()][cratePos.getX() + increment] == '#')
                    upperBound = cratePos.getX() + increment;
                if(lowerBound == -1 && mapData[cratePos.getY()][cratePos.getX() - increment] == '#')
                    lowerBound = cratePos.getX() - increment;
                increment++;
            }
            for(int i = lowerBound+1; i < upperBound; i++) {
                if(mapData[cratePos.getY()][i] == '.')
                    return false;   // edge Contains Goal
                if(mapData[cratePos.getY() + dy][i] != '#')
                    return false;   // edge contains gap
            }
        }
        return true;
    }

    private GameState move(GameState curr, Coordinate nextPlayerPos, int dx, int dy, char[][] mapData){
        HashSet<Coordinate> newCratesPos = new HashSet<>(curr.getCratesPos());

        if(curr.getCratesPos().contains(nextPlayerPos)){
            Coordinate pushedCratePos = new Coordinate(nextPlayerPos.getX() + dx, nextPlayerPos.getY() + dy);
            newCratesPos.remove(nextPlayerPos);
            newCratesPos.add(pushedCratePos);
        }
        
        if(dx == -1 && dy == 0)
            return new GameState(nextPlayerPos, newCratesPos, curr.getMoveSet() + "l");
        else if(dx == 1 && dy == 0)
            return new GameState(nextPlayerPos, newCratesPos, curr.getMoveSet() + "r");
        else if(dx == 0 && dy == -1)
            return new GameState(nextPlayerPos, newCratesPos, curr.getMoveSet() + "u");
        else 
            return new GameState(nextPlayerPos, newCratesPos, curr.getMoveSet() + "d");
            
    }

    /**
     * Main entry point for using the sokobot. Do not modify the function declaration
     * @param width
     * @param height
     * @param mapData
     * @param itemsData
     * @return
     */
    public String solveSokobanPuzzle(int width, int height, char[][] mapData, char[][] itemsData) {
        initialize(width, height, mapData, itemsData);

        FrontierQueue frontierQueue = new FrontierQueue();
        HeuristicFunction h = new HeuristicFunction();

        frontierQueue.queue(initialState);

        while(!frontierQueue.isEmpty()){

            GameState curr = frontierQueue.dequeue();

            //goal checker
            if(isSolved(curr.getCratesPos(), goalPositions))
                return curr.getMoveSet();

            for(int i = -1; i<=1; i++){
                for(int j = -1; j<=1; j++){
                    if(i == 0 || j == 0 && !(i == 0 && j == 0)){
                        Coordinate newPlayerPos = new Coordinate(curr.getPlayerPos().getX() + j, curr.getPlayerPos().getY() + i);

                        if(isMoveValid(newPlayerPos, curr, mapData)){
                            GameState next = move(curr, newPlayerPos, j, i, mapData);
                            next.setHeuristicCost(h.calculateHeuristic(next, goalPositions));
                            frontierQueue.queue(next);
                        }

                    }
                }
            }
        }
        //null if no solution
        return null;

    }

}