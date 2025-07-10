package deck.cards.suits

import jokers.Joker
import score.Score

/** Represents the Diamond suit */
class Diamond extends AbstractSuit("Diamond") {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToSuit(this, score)

  def symbol: String = "♦\uFE0F"
}

