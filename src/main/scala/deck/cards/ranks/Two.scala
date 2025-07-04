package deck.cards.ranks

import jokers.Joker
import score.Score

/** Represents the Two rank */
class Two extends AbstractRank(
  _value = 2,
  _order = 2,
  _kind = "Even"
) {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToRank(this, score)
}
