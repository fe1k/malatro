# Malatro

## About

`Malatro` is a simplified clone of the game `Balatro`.
Its main purpose is to serve as an educational tool, teaching foundational programming concepts.

📢 **Note**: This project is purely educational and will not be used for any commercial purposes.

---

## For Students

### About Entrega Parcial 2

#### Combinations
I've lost count of how much time I've spent trying to figure out how to reuse code for implementing poker hand combinations. Most of the code was essentially the same, so I identified three types of combinations:

Flushes (Straight Flush and Flush)

Straights (Straight Flush and Straight)

Groups (all other combinations).

What I wanted to do was create a trait for each type and then use mixins. However, this wouldn’t work because I’d still have to implement the same functions for each class extending those traits, meaning code repetition.

So, are abstract classes the solution? Unfortunately, no. The problem arises with Straight Flush, since a class can’t extend two different abstract classes (or at least, I don’t know how to do that).

What I ended up doing was creating helper objects with these shared methods. I’m not entirely happy with this approach, but it was the only way I could think of to avoid repeating code (and I really didn’t want to duplicate code!).

#### Check combinations

To check combinations, I implemented an object HandEvaluator that checks every combination in order. Again, I don't really like how this is implemented, but, for now, it serves it purpose pretty well.

Big refactors may be coming in future Entregas!

#### Missing stuff

Some things that are missing due to time issues are:

- Documentation
- Some more methods for every class (and their tests) e.g. Equals for every combination
- Implement Jokers (still haven't done that!)


<div style="text-align:center;">
    <img src="https://i.creativecommons.org/l/by/4.0/88x31.png" alt="Creative Commons License">
</div>

This project is licensed under the [Creative Commons Attribution 4.0 International License](http://creativecommons.org/licenses/by/4.0/).

---