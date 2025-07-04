package deck.cards.ranks

import jokers.Joker
import score.Score

/** Represents the Ten rank */
class Ten extends AbstractRank(
  _value = 10,
  _order = 10,
  _kind = "Even"
) {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToRank(this, score)
}
