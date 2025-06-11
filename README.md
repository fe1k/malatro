# Malatro

## About

`Malatro` is a simplified clone of the game `Balatro`.
Its main purpose is to serve as an educational tool, teaching foundational programming concepts.

📢 **Note**: This project is purely educational and will not be used for any commercial purposes.

---

## For Students

### About EF2

#### Exceptions
Exceptions were not much trouble, I added them to the cases that were required. Though I didn't add any source of handling (aside from that for testing) because I believe that, for now, it's not necessary.

#### applyEffect

This was by far the most complex and long part of the project. At first, I misunderstood the purpose of the method applyEffect(score: Score, j: Joker): Score. I thought it was supposed to calculate the total score of a hand using the list of played cards, so I had trouble obtaining the played cards because the method didn't receive them as parameters (it was impossible!).

Eventually, after asking many times, I realized that the goal was only to implement interactions between jokers and specific components, such as a suit, rank or poker combination. Because of this, I decided to use double dispatch for these methods. Some code repetition for the jokers' methods was impossible to avoid, though I believe it's a pretty low cost considering how well double dispatch works for this problem (implementing new Jokers would be ez!).

I defined the method applyEffect(score: Score, j: Joker) in each of the suit, rank, and poker combination classes. These methods just call j.applyEffectToX(this, score), which lets the joker define what to do with that specific class. For example, the class Heart calls applyEffectToSuit(this, score) on the joker, and then the joker decides whether to modify the score.

### applyScore

This method was pretty simple because of all the work I did for applyEffect. Given that cards have suits and ranks, I implemented applyScore(score: Score, jokers: ArrayBuffer[Joker]): Score in the Card class. It was just a matter of applying the effect of every joker on the list to the card's rank and suit, using the applyEffect method. 

It is important to note that the method also considers the rank's value, since in Balatro, when we calculate de Score of 1 card, we first add the card's value to the chips.

### Other minor changes

These are some changes that were not required but that I made along the way to meet the requirements/fix errors/improve code:

1. Changed Suits and Ranks from Objects to Classes. This was due to the double dispatch implementation (to support overriding). I'm not the biggest fan of this, we still don't need "many" Aces or Hearts, but it works for now.
2. Changed the way some combinations are checked. Even though that there wasn't a problem (considering that for EF1 it was correct), I still felt that I was kinda cheating on some of the methods, doing something like an "implicit type-check". Because of this, I added many things, such as making all ranks to have a secondaryOrder using Option (for Straights), checking if countRanks already has a given rank using rank instead of rank.name and implementing hashcode (for group combinations) and avoiding using .map() (for flushes). 
3. Changed Score to be immutable. At first, I added setter methods to Score class, but seeing that both applyEffect and applyScore return a Score, I was convinced it was better to be immutable. I wanted it to be mutable and just change the score when it was needed, but, to meet the requirements, I decided to change it. I also added addChips and addMult methods to Score (that return a new Score) to avoid doing something like result = new Score(score.chips + 100, score.mult) outside of Score class.

I changed many little things, but these 3 were the most important! (and all that I could remember :p)

<div style="text-align:center;">
    <img src="https://i.creativecommons.org/l/by/4.0/88x31.png" alt="Creative Commons License">
</div>

This project is licensed under the [Creative Commons Attribution 4.0 International License](http://creativecommons.org/licenses/by/4.0/).

---