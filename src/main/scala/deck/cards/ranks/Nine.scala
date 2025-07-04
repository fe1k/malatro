package deck.cards.ranks

import jokers.Joker
import score.Score

/** Represents the Nine rank */
class Nine extends AbstractRank(
  _value = 9,
  _order = 9,
  _kind = "Uneven"
) {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToRank(this, score)
}
