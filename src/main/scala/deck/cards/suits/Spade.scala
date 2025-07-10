package deck.cards.suits

import jokers.Joker
import score.Score

/** Represents the Spade suit */
class Spade extends AbstractSuit("Spade") {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToSuit(this, score)

  def symbol: String = "♠\uFE0F"
}
