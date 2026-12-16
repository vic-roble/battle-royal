# ⚔️ Battle Royal

A turn-based Battle Royale game developed in Java, where players fight against each other until only one character remains alive.

Players can choose their characters and weapons, while AI-controlled robots fill the remaining spots.

## 🎮 Game Overview

- A total of **6 characters** participate in every game.
- Players can choose between **1 and 6 human players**.
- Any remaining slots are filled by AI-controlled robots.
- Each character can only be selected once.
- Choose your weapon freely, regardless of your character type.
- The game ends when only one character remains alive.

## 🧑‍🤝‍🧑 Character Types

There are three character types, each with a different advantage:

| Character Type | Bonus | Description |
|---|---|---|
| **Support** | + Stamina | Has increased stamina. |
| **Damage** | + Attack | Deals more damage. |
| **Tank** | + Health | Has increased health. |

Each character also has individual characteristics and abilities.

## ⚔️ Weapons

Players can choose any available weapon, regardless of their character type.

Each weapon has two main properties:

- **Accuracy:** Determines the weapon's accuracy.
- **Buff:** Provides an additional bonus to the character.

Choosing the right weapon is an important part of the strategy.

## 🤖 Robot Opponents

Every game has exactly 6 participants. Any slots not occupied by human players are filled by robots.

There are two difficulty levels:

| Difficulty | Description |
|---|---|
| **Easy** | Robots use easier decision-making strategies. |
| **Hard** | Robots use more challenging decision-making strategies. |

The robots' characteristics depend on the selected difficulty.

## 🕹️ How to Play

1. Choose the number of human players (1–6).
2. Select the game difficulty (Easy or Hard).
3. Each human player selects a character.
4. Choose a weapon for your character.
5. Remaining slots are filled with robots.
6. Take turns performing actions and attacking opponents.
7. Be the last character alive to win!

## 🛠️ Technologies

- Java
- Object-Oriented Programming (OOP)
- Java Enums
- Inheritance and Polymorphism
- File I/O for saving game results

## 📁 Project Structure

```text
src/
└── battleroyal/
    ├── actions/
    ├── characters/
    ├── enums/
    ├── game/
    └── weapons/
```

## ▶️ How to Run

Compile the project:

```bash
javac -d bin src/battleroyal/*/*.java
```

Run the game (replace `Test` with your main class if necessary):

```bash
java -cp bin battleroyal.game.Test
```

## 🏆 Objective

Choose your character, select your weapon, manage your stamina and defeat your opponents.

**Be the last one standing!**
