package pokercombinations.combinations

import cards.Card
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Base trait for poker combinations (Straight, Flush, etc.).
 *
 * Any implementation of this trait must provide a name, a base score,
 * and logic to determine if a given set of cards matches the combination.
 */
trait PokerCombination {

  /**
   * Name of the poker combination
   * (e.g. "Full House", "Straight").
   */
  val name: String

  /** Base score awarded when the combination is played. */
  val baseScore: Score

  /** Getter for name */
  def getName: String
  /**
   * Checks whether the given set of cards matches the combination.
   *
   * @param cards Cards to evaluate.
   * @return True if the cards form this combination, false otherwise.
   */
  def isCombination(cards: ArrayBuffer[Card]): Boolean
}
