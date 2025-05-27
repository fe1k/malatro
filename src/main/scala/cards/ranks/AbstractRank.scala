package cards.ranks

import jokers.Joker
import score.Score

/** Abstract base class for ranks with common getter implementation. */
abstract class AbstractRank(
                             private val _value: Int,
                             private val _order: Int,
                             private val _kind: String
                           ) extends Rank {
  def value: Int = _value
  def order: Int = _order
  def kind: String = _kind

  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToType(this.kind, score)
}
