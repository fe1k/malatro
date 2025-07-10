package deck.cards.suits

import jokers.Joker
import score.Score

/** Represents the Heart suit */
class Heart extends AbstractSuit("Heart") {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToSuit(this, score)

  def symbol: String = "♥\uFE0F"
}
