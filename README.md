# Malatro

## About

`Malatro` is a simplified clone of the game `Balatro`.
Its main purpose is to serve as an educational tool, teaching foundational programming concepts.

📢 **Note**: This project is purely educational and will not be used for any commercial purposes.

---

## For Students

## About EF3

### 🚀 Getting Started

To run the game as it is intended, you must run it in Intellij and extending the console so it can show all the information. Emojis may look sketch if the program is not ran in Intellij. 

To build and run the project, make sure you have the following installed:

- **Scala 3.3+**

### 🃏 Game

Due to technical limitations, the game flow is different compared to the original game. The game is an infinity loop, where the player tries to defeat as many Blinds (target scores) as possible.

Blind scores are selected randomly in between an arbitrary range that was determined considering a "perfect hand". The Blind is sometimes impossible to beat so balancing is necessary, though this appeals quite well to the nature of the game.

Jokers are dealt randomly when blind is selected. Then, the player has 3 plays and 3 discards to beat the blind!

### 🖥️ UI
I **really** wanted to make a GUI, but due to time issues and that I don't really know how to work with graphics, I settled for a console UI.

As it was stated before, some emojis may not work if the game isn't played in the Intellij console. I added them to make the game look a little more fun =)



### 🎮 Controller and States

The `controller` package is the core logic manager of the game. It acts as the bridge between the UI and the internal game state, following key design patterns for maintainability and extensibility.

This package is structured around two main software design patterns:

#### 1. **State Pattern**

Each phase of the game (selecting cards, discarding, dealing, etc.) is modeled as a distinct **State** class (e.g., `SelectCardsState`, `DealHandState`, `PlayCardsState`, etc.), all of which extend from a shared `State` trait via an abstract base class.

Here's the state diagram that Malatro follows:

<img src="state-diagram.png">

#### 2. **Observer Pattern**

The controller also implements the **Observer Pattern**. The `Player` class is a `Subject` and can notify observers when specific events occur (e.g., when the player loses the game). The `GameController` acts as an `Observer` and responds to those changes (such as transitioning to `GameOverState`).

This pattern ensures a clean separation between the player's internal logic and the overall game flow.


---

### 🃏 deck

_Responsible for the creation, management, and randomization of standard playing cards._

---

### ✋ hand

_Manages the player's hand, including playing, discarding, and hand limits._

---

### 🃘 jokers

_Defines and implements the behavior of special jokers with powerful effects._

---

### ♠️ pokercombinations

_Contains all poker combination definitions and logic (e.g., pair, flush, straight)._

---

### 💰 score

_Deals with score calculation, accumulation, and effects from combinations and jokers._

---

### 🖥️ ui

_Provides the user interface (CLI and graphical), and handles all user input/output._

---






<div style="text-align:center;">
    <img src="https://i.creativecommons.org/l/by/4.0/88x31.png" alt="Creative Commons License">
</div>

This project is licensed under the [Creative Commons Attribution 4.0 International License](http://creativecommons.org/licenses/by/4.0/).

---