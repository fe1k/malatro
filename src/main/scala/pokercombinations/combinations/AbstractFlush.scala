package pokercombinations.combinations

import cards.Card
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Abstract base class for flush-based poker combinations.
 *
 * This class provides a shared utility method to check for a flush,
 * which is used by concrete subclasses (e.g. Flush, Straight Flush).
 * A flush is defined as a set of 5 cards all having the same suit.
 *
 * Concrete subclasses must implement their own logic in `isCombination`.
 * 
 * @constructor Creates a new Flush combination detector
 * @param _name The name of this combination
 * @param _baseScore The base score for this combination
 */
abstract class AbstractFlush(
                              _name: String,
                              _baseScore: Score
                            ) extends AbstractPokerCombination(_name, _baseScore) {
  /** Checks if the given cards form a flush.
   *
   * A flush is 5 cards with the same suit.
   *
   * @param cards Cards to evaluate.
   * @return True if the cards form a flush, false otherwise.
   */
  def isFlush(cards: ArrayBuffer[Card]): Boolean = {
    cards.map(_.suit.name).distinct.size == 1 && cards.size == 5
  }

  def isCombination(cards: ArrayBuffer[Card]): Boolean
  
  def applyEffect(score: Score, j: Joker): Score
}
