package deck.cards.suits

import jokers.Joker
import score.Score

/** Represents the Club suit */
class Club extends AbstractSuit("Club") {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToSuit(this, score)

  def symbol: String = "♣\uFE0F"
}
