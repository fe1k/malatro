package deck.cards.ranks

import jokers.Joker
import score.Score

/** Represents the Six rank */
class Six extends AbstractRank(
  _value = 6,
  _order = 6,
  _kind = "Even"
) {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToRank(this, score)
}
