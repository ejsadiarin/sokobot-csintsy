# Sokoban Bot 2024

A Java-based Sokoban puzzle game with an AI solver and interactive GUI.

## Requirements

- Java Development Kit (JDK) 8 or higher
- Command line terminal

## Compilation

Navigate to the `sokobot2024` directory and compile all Java source files:

```bash
cd sokobot2024
javac src/gui/*.java src/main/*.java src/reader/*.java src/solver/*.java -d out/ -cp out
```

This compiles all packages (gui, main, reader, solver) and outputs the class files to the `out/` directory.

## Running the Application

The application supports two modes: **bot mode** (AI solver) and **freeplay mode** (manual play).

### Bot Mode (AI Solver)

Run the AI solver on a specific map:

```bash
java -classpath out main.Driver <map_name> bot
```

Example:
```bash
java -classpath out main.Driver fourboxes1 bot
```

### Freeplay Mode (Manual Play)

Play the game manually:

```bash
java -classpath out main.Driver <map_name> fp
```

Example:
```bash
java -classpath out main.Driver fourboxes1 fp
```

### Available Maps

Maps are located in the `maps/` directory. Available maps include:
- `fourboxes1`, `fourboxes2`, `fourboxes3`
- `fiveboxes1`, `fiveboxes2`, `fiveboxes3`
- `original1`, and more

Use the map name (without `.txt` extension) as the first argument.

## Batch Files (Windows)

For Windows users, convenience batch files are provided in the root directory:

- `bot.bat` - Prompts for a level and runs in bot mode
- `fp.bat` - Prompts for a level and runs in freeplay mode

## Controls (Freeplay Mode)

Use arrow keys or WASD to move the player character and push boxes to goal positions.

## Game Objective

Push all boxes ($) onto goal positions (.) to complete the level. The player (@) cannot pull boxes, only push them. Avoid pushing boxes into corners or against walls where they cannot be retrieved.
