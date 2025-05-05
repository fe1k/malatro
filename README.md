# Malatro

## About

`Malatro` is a simplified clone of the game `Balatro`.
Its main purpose is to serve as an educational tool, teaching foundational programming concepts.

📢 **Note**: This project is purely educational and will not be used for any commercial purposes.

---

## For Students

### About Tarea 1

I am a great fan of `Balatro` and thus thought it was a bit easier to think about how I could implement some things, considering the future of the project. While working on this, I always had two things on my mind:
1. Avoid code duplication
2. Making things extendable

Because of this, I can list some of the key decisions I have made so far:

### Cards

Cards are pretty straight-forward. I implemented them using objects to represent ranks and suits. Why objects? Because we only need one copy of them. 

The only tricky part was figuring out how to implement Ace's dual-order-in-straights situation. I decided to let the Ace object have a unique field called `secondaryOrder` and let the `Straight` class handle the situation, though this still may change in the future.

### Hand

I decided to use `ArrayBuffer` to handle cards and jokers lists. The deep meaning behind of this decision is that in auxiliary class we already (kinda) made and implementation of a hand (if it ain't broke don't fix it!).

Also, a hand has two private values called maxCards and maxJokers. These are really useless for now, but I added them because I have a feeling that, in the future, they may be needed.

### Jokers

Not much to say, they are still empty, boring and alone. I added tests that should work when added an implementation, but for now all jokers return a default Score.

### Poker Combinations

Here it gets spicy. It was the hardest part of this Entrega by a landslide. I have lost count of how much time I have spent trying to figure out how to reuse code for implementing poker hand combinations. I identified this three different types of combinations:

Flushes (Straight Flush and Flush)

Straights (Straight Flush and Straight)

Groups (all other combinations).

What I wanted to do was create a trait for each type and then use mixins. However, this would not work because I would still have to implement the same functions for each class extending those traits, meaning code repetition.

First, I created helper objects with methods that would be use inside of classes to check if the combination was found.  I hated it. It worked, but I really was not happy with using auxiliary objects. It just felt wrong (I am not really sure if it is actually considered a bad practice, but, for me, it was terrible)

This is why I made a big refactor and translated these auxiliary objects into abstract classes. I am still not 100% happy, because now `Straight Flush` uses a one way association with `Flush` and `Straight` (damn you Straight Flush!). Although this is not incorrect, I am still looking for an option that makes me fully happy.

Abstract classes may seem like an overkill considering that there are only 2 classes that are flush-like and 2 classes that are straight-like. I know that this probably will not be necessary, but it opens up the possibility to implement more combinations (Flush House, Flush Five, etc.) and I like this extensibility.

Finally, I decided to make an object called `Handle Evaluator` that helps to detect the best combination considering the poker hierarchy. This may change as I was not sure how this is supposed to be used in the future of the project.

### Score

Again, not much to say. Score is immutable. It is very unlikely that this is changed considering that many methods of other classes are implemented considering immutability. (e.g. Jokers return a Score, which is the new score after applying the effect)

### Code Organization
The project is organized into the following main packages:

cards/ – Contains the Card, Rank, and Suit definitions.

hand/ – Contains the Hand class, which manages the player's cards and jokers.

jokers/ – Contains all joker definitions including Joker, AbstractJoker, and concrete jokers like DeviousJoker, GreedyJoker, ScaryFace, etc.

pokercombinations/ – Contains all logic for detecting poker combinations:

Abstract types like AbstractFlush, AbstractGroup, AbstractStraight

Concrete combinations like Flush, FourOfAKind, FullHouse, etc.

score/ – Contains the Score class, which tracks chips and multipliers.

### Design patterns

I mainly used inheritance to avoid duplicating code and to relate everything that needs to be related. I also focused on spreading responsibilities as much as possible so I could have code with high cohesion and low coupling.


<div style="text-align:center;">
    <img src="https://i.creativecommons.org/l/by/4.0/88x31.png" alt="Creative Commons License">
</div>

This project is licensed under the [Creative Commons Attribution 4.0 International License](http://creativecommons.org/licenses/by/4.0/).

---