package solver;
import java.util.HashSet;

/**
 * Contains all the logic for the calculation of estimated cost (heuristic function).
 */
public class HeuristicFunction {

    /**
     * Calculates the estimated cost from {@code GameState} to the goal GameState
     * @param GameState current GameState
     * @param goalPositions reference for the position of goals
     * @return heuristic cost for the GameState
     */
    public int calculateHeuristic(GameState state, HashSet<Coordinate> goalPositions) {
        int avgDistance = 0;    // Average manhattan distance for all boxes

        HashSet<Coordinate> unoccupiedGoals = new HashSet<>(goalPositions);

        for(Coordinate cratePosition : state.getCratesPos()) {
            if(goalPositions.contains(cratePosition)) {
                unoccupiedGoals.remove(cratePosition);
                avgDistance += 0;
            }
            else {
                Coordinate closestGoal = getClosestPoint(cratePosition, goalPositions);
                avgDistance += calculateManhattan(cratePosition, closestGoal);
            }
        }
        return (int)(avgDistance/state.getCratesPos().size());
    }

    /**
     * Calculates the manhattan distance between {@code p1} to {@code p2}
     * @param p1 point 1
     * @param p2 point 2
     * @return manhattan distance
     */
    private static int calculateManhattan(Coordinate p1, Coordinate p2) {
        return Math.abs(p1.getX() - p2.getX()) + Math.abs(p1.getY() - p2.getY());
    }

    /**
     * Returns the closest coordinate to {@code origin}
     * @param origin the origin point
     * @param candidate set of points (goalPositions)
     * @return closest coordinate
     */
    private static Coordinate getClosestPoint(Coordinate origin, HashSet<Coordinate> candidates) {
        Coordinate closestGoal = null;

        for(Coordinate goal : candidates){
            if(closestGoal == null) {
                closestGoal = goal;
            }
            else if(calculateManhattan(origin, goal) < calculateManhattan(origin, closestGoal)) {
                closestGoal = goal;
            }
        }
        return closestGoal;
    }
}
