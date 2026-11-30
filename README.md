# Programming-Project-4-Monopoly-Simulation_PLO-CS-6

# CS 2430 – Programming Project 4

## Monopoly Simulation

**Team:** Team 2  
**Course:** CS 2430  
**Semester:** Fall 2026  
**Language:** Java

## Project Overview
This project consists of a Java program that simulates a single-player Monopoly game to answer statistical probability questions regarding the game. The objective is to determine the probability of landing on each of the 40 spaces and how different jail exit strategies affect landing probabilities over a large number of turns.

The simulation will focus on player movement, Chance and Community Chest effects, dice rolls and jail mechanics. Banking, financial transactions, and the implementation of a fully functional Monopoly game will not be included.


## Jail Strategies

In both strategies the player will exit the jail immediately if they have a get out of jail free card. 

### Strategy A: Immediate Exit
The player pays the fine and exits jail on the next turn.

### Strategy B: Try for Doubles
The player attempts to roll doubles for up to three turns. If they do not roll doubles, they pay the fine and leave jail their next turn.


## Simulation Mechanics
The simulations includes the following rules:
The total of rolling two six sided dice determines movement.
The player gets another roll if they roll a double.
The player goes to jail if they role doubles three times in a row.

#### Chance and Community Chest cards.
The player can stay, move backwards, or fowards based on the card's instructions.
The player can draw Get Out Of Jail Free cards which can be used/returned in jail interactions.

Each strategy runs 10 independent simulations. Results are recorded after 1,000, 10,000, 100,000 and 1,000,000 turns.

A different random seed is used for each run.


## Results
The program collects landing counts and landing percentages for each of the 40 squares.
The results are saved as CSV files.
The program also outputs the top 5 most frequently landed squares.
The average landing percentages across the 10 runs.


## Project Structure

```text
monopolySim/
│
├── Board.java
├── Card.java
├── CardDeck.java
├── CardType.java
├── Dice.java
├── Engine.java
├── JailStrategy.java
├── Main.java
├── Player.java
├── Results.java
├── Space.java
└── SpaceType.java
```


## Running the Program
1. Clone the project repository.
2. Open the project in Eclipse.
4. Open Main.java.
5. Run the program.
6. The simulation results will be saved in the results folder.
