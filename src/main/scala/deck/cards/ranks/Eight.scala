package deck.cards.ranks

import jokers.Joker
import score.Score

/** Represents the Eight rank */
class Eight extends AbstractRank(
  _value = 8,
  _order = 8,
  _kind = "Even"
) {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToRank(this, score)
}
