# Sokoban Bot 2024 - Technical Overview for LLMs

## Program Purpose

This is a Java implementation of the classic Sokoban puzzle game with an integrated AI solver. The program can operate in two modes: an automated solver that uses search algorithms to find optimal solutions, and an interactive mode where users can manually play the game.

## Architecture

### Package Structure

1. **main** - Entry point
   - `Driver.java`: Main class that parses command-line arguments and initializes the game

2. **reader** - Map file processing
   - `FileReader.java`: Reads and parses map files from the `maps/` directory
   - `MapData.java`: Data structure for storing map configuration

3. **gui** - Graphical user interface
   - `GameFrame.java`: Main window frame
   - `GamePanel.java`: Rendering panel for game visualization
   - `BotThread.java`: Thread for running the AI solver asynchronously

4. **solver** - AI solver implementation
   - `SokoBot.java`: Main solver class implementing search algorithm (A* or similar)
   - `GameState.java`: Represents a game state (player position, box positions, move history)
   - `Coordinate.java`: Helper class for position tracking
   - `FrontierQueue.java`: Priority queue for search frontier
   - `HeuristicFunction.java`: Heuristic functions for guided search
   - `hungarian.java`: Hungarian algorithm for assignment problem (used in heuristics)

### Game Mechanics

**Map Elements:**
- `#` - Wall (impassable)
- `.` - Goal position (target for boxes)
- `$` - Box/Crate (must be pushed to goals)
- `@` - Player (can push boxes but not pull)
- ` ` - Empty floor space

**Rules:**
- Player can only push boxes, not pull them
- Only one box can be pushed at a time
- Boxes cannot be pushed through walls or other boxes
- Puzzle is solved when all boxes are on goal positions

### Solver Algorithm

The `SokoBot` class implements an informed search algorithm:

1. **State Representation**: Each state tracks player position, all box positions, and move sequence
2. **Heuristic Function**: Uses distance metrics (possibly Hungarian algorithm for optimal matching between boxes and goals)
3. **Deadlock Detection**: Identifies when boxes are pushed into unsolvable positions (corners, walls)
4. **Move Validation**: Checks if moves are legal (no wall collisions, proper box pushing)
5. **Search Strategy**: Explores game states using priority queue (likely A* search)

The solver outputs a sequence of moves (u/d/l/r for up/down/left/right) that solves the puzzle.

### Compilation Process

The build process compiles all source files from four packages into a single output directory (`out/`). The classpath is set to this directory for runtime execution.

### Execution Modes

**Bot Mode (`bot`)**: 
- Invokes `GameFrame.initiateSolution()`
- Runs the AI solver to compute solution
- Visualizes the solution execution

**Freeplay Mode (`fp`)**:
- Invokes `GameFrame.initiateFreePlay()`
- Enables keyboard input for manual control
- Allows human player to solve puzzle

### Key Algorithms

1. **Search Algorithm**: A* or similar informed search in `SokoBot.java`
2. **Heuristic Calculation**: Distance-based heuristics, possibly using Hungarian algorithm for optimal box-goal matching
3. **Deadlock Detection**: Static analysis of box positions to detect unsolvable configurations
4. **State Space Pruning**: Avoids revisiting previously seen game states

## File Operations

- Maps are read from `sokobot2024/maps/` directory
- Map format is plain text with ASCII characters representing game elements
- Maps must have `.txt` extension but are referenced without it in command-line arguments

## Dependencies

No external libraries required - uses only Java standard library (Swing for GUI, basic collections).
