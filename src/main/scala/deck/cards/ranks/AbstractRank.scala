package deck.cards.ranks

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
  def secondaryOrder: Option[Int] = None
  def kind: String = _kind

  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Rank]) {
      val that = obj.asInstanceOf[Rank]
      this.order == that.order
    } else {
      false
    }
  }

  override def hashCode(): Int = order.hashCode()

  override def toString: String = label

  def applyEffect(score: Score, j: Joker): Score

  def label: String = _value.toString
}
