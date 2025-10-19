package solver;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

/**
 * Frontier Queue implementation in Java. Uses a {@code PriorityQueue} to sort the GameStates based on their estimated cost
 * in ascending order. Note that queued duplicates are NOT removed and is simply invalidated during calling of method {@code dequeue}.
 * This maintains its own record of the explored states through a HashMap so that duplication checking would be done at a
 * time complexity of O(1) on average.
 */
public class FrontierQueue {
    private final PriorityQueue<GameState> queue = new PriorityQueue<>(new PrioritySort());
    private final HashMap<GameState, Integer> exploredStates = new HashMap<>();
    
    /**
     * Sorts GameState based on their total estimated cost (cost + heuristic cost) in ascending order
     */
    static class PrioritySort implements Comparator<GameState> {
        @Override
        public int compare(GameState a, GameState b) {
            return Integer.compare(a.getHeuristicCost(), b.getHeuristicCost());
        }
    }

    /**
     * Queues a GameState to {@code FrontierQueue}'s queue if it is not already explored. If it is already explored,
     * keeps the state with the least cost. Existing GameStates would only be replaced if the new
     * duplicate GameState's method is STRICTLY LESS than the existing GameState in the queue.
     * @param state the GameState to be queued, should have a heuristicCost.
     */
    public void queue(GameState state) {
        int totalCost = state.getHeuristicCost();
        if(!exploredStates.containsKey(state)) {
            queue.add(state);
            exploredStates.put(state, totalCost);
        } 
        else if(totalCost < exploredStates.get(state)) {
            queue.add(state);
            exploredStates.put(state, totalCost);
        }
    }

    /**
     * Dequeues the gamestate with the least estimated cost in the frontier queue. 
     * @return GameState if it was not overwritten, null if queue is empty.
     */
    public GameState dequeue() {
        while(!queue.isEmpty()) {
            GameState currentHead = queue.poll();
            if(exploredStates.containsKey(currentHead) && currentHead.getHeuristicCost() == exploredStates.get(currentHead)) {
                return currentHead;
            }
        }
        return null;
    }

    public boolean isEmpty(){
        return queue.isEmpty();
    }
}
