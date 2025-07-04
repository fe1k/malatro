package deck.cards.ranks

import jokers.Joker
import score.Score

/** Represents the Seven rank */
class Seven extends AbstractRank(
  _value = 7,
  _order = 7,
  _kind = "Uneven"
) {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToRank(this, score)
}
