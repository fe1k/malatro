package deck.cards.ranks

import jokers.Joker
import score.Score

/** Represents the Ace rank with dual order support.
 ** @note `order=1` by default, but has `secondaryOrder=14` for high straights.
 */
class Ace extends AbstractRank(
  _value = 11,
  _order = 1,
  _kind = "Uneven"
) {
  private val _secondaryOrder: Int = 14
  override def secondaryOrder: Option[Int] = Some(_secondaryOrder)

  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToRank(this, score)
  
  override def label = "A"
}