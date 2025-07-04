package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.Ace
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Abstract base class for straight-based poker combinations.
 *
 * This class provides a shared utility method to detect a straight in a given
 * set of cards. A straight is a sequence of five cards with consecutive ranks.
 * The Ace may be treated as either low (1) or high (14), using
 * `Ace.secondaryOrder` to support both cases.
 *
 * Concrete subclasses must implement their own logic in `isCombination`.
 * 
 * @constructor Creates a new Straight combination detector
 * @param _name The name of this combination
 * @param _baseScore The base score for this combination
 */
abstract class AbstractStraight(
                              _name: String,
                              _baseScore: Score
                            ) extends AbstractPokerCombination(_name, _baseScore) {

  /** Determines whether the given set of cards contains a straight.
   *
   * @param cards Cards to evaluate.
   * @return True if a straight is found, false otherwise.
   */
  def isStraight(cards: ArrayBuffer[Card]): Boolean = {
    val orders: ArrayBuffer[Int] = ArrayBuffer[Int]()

    for (card <- cards) {
      val rank = card.rank
      orders += rank.order
      rank.secondaryOrder.foreach(orders += _)
    }

    val distinctSorted = orders.distinct.sorted

    var count = 1
    var found = false

    for (i <- 1 until distinctSorted.length) {
      if (distinctSorted(i) == distinctSorted(i - 1) + 1) {
        count += 1
        if (count == 5) {
          found = true
        }
      } else if (distinctSorted(i) != distinctSorted(i - 1)) {
        count = 1
      }
    }
    found
  }

  def isCombination(cards: ArrayBuffer[Card]): Boolean

  def applyEffect(score: Score, j: Joker): Score

  def getRelevantCards(cards:ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card])
}
