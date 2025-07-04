package deck.cards.ranks

import jokers.Joker
import score.Score

/** Represents the Three rank */
class Three extends AbstractRank(
  _value = 3,
  _order = 3,
  _kind = "Uneven"
) {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToRank(this, score)
}
