package deck.cards.ranks

import jokers.Joker
import score.Score

/** Represents the Jack rank */
class Jack extends AbstractRank(
  _value = 10,
  _order = 11,
  _kind = "Face"
) {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToRank(this, score)

  override def label: String = "J"
}
