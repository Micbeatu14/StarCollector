# Star Collector

A turn-based console game in Java. You move around a 10 × 10 grid collecting stars, and the goal is to pick up three in as few moves as possible.

**Built:** January 11 to 18, 2023, as my final project for grade 11 computer science.

## How it plays

- You (`U`) start near the middle of the board. A star (`*`) appears on a random square.
- Type `left`, `right`, `up` or `down` to move one square. The game rejects moves that leave the grid and anything it doesn't recognize.
- Each star you collect makes a new one appear somewhere else.
- After three stars, the game shows your move count and your best score so far, then asks if you want to play again.

Part of the board:

```
-------------------------------
| || || || || || || ||*|| || |
-------------------------------
| || || || || || || || || || |
-------------------------------
| || || || || || || || || || |
-------------------------------
| || || || || ||U|| || || || |
-------------------------------
```

## Run it

You need a Java JDK (8 or newer).

```
javac -d out src/*.java
java -cp out Main
```

## Code

| File | What it does |
|---|---|
| `src/Main.java` | Game loop, move counter, best score and replay |
| `src/Board.java` | The grid, star placement, player movement and boundary checks |
| `src/Utils.java` | Input checking and random numbers |

The method that prints the grid, `displayArray`, was written by my teacher.

## Known issue

A new star can occasionally land on the player's own square, because `starGen` doesn't check whether the square is free.
