package deck.cards.ranks

import jokers.Joker
import score.Score

/** Represents the Four rank */
class Four extends AbstractRank(
  _value = 4,
  _order = 4,
  _kind = "Even"
) {
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToRank(this, score)
}
