package deck.cards.ranks

import jokers.Joker
import score.Score

/** Represents the Five rank */
class Five extends AbstractRank(
  _value = 5,
  _order = 5,
  _kind = "Uneven"
) {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToRank(this, score)
}
