# Malatro

## About

`Malatro` is a simplified clone of the game `Balatro`.
Its main purpose is to serve as an educational tool, teaching foundational programming concepts.

📢 **Note**: This project is purely educational and will not be used for any commercial purposes.

---

## For Students

### About Entrega Parcial 1

Still a lot of work to be done! Some key decisions that have been made:

- Suits and ranks are implemented with objects, because we don't need multiple instances of them.
- Ace object has an unique attribute "secondaryOrder". This may change in the future, but for now it's a reminder that aces can have different orders according to context.
- All jokers are implemented as classes as it was assumed that you can have 2 copies of the same joker in your hand. This also allows extensibility if jokers like Showman (from the actual game) are introduced to the project.

Some things that are missing due to time issues are:

- Tests for every different joker (just implemented a failing test for Devious Joker)
- More methods for every class (and their tests)
- More tests for different situations
- Documentation of some classes/methods


<div style="text-align:center;">
    <img src="https://i.creativecommons.org/l/by/4.0/88x31.png" alt="Creative Commons License">
</div>

This project is licensed under the [Creative Commons Attribution 4.0 International License](http://creativecommons.org/licenses/by/4.0/).

---