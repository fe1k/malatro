package pokercombinations.combinations

import deck.cards.Card
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Base trait for poker combinations (Straight, Flush, etc.).
 *
 * Any implementation of this trait must provide a name, a base score,
 * and logic to determine if a given set of cards matches the combination.
 */
trait PokerCombination {
  /** Gets the name of this poker combination */
  def name: String

  /** Gets the base score for this combination */
  def baseScore: Score
  
  /**
   * Checks whether the given set of cards matches the combination.
   *
   * @param cards Cards to evaluate.
   * @return True if the cards form this combination, false otherwise.
   */
  def isCombination(cards: ArrayBuffer[Card]): Boolean

  /**
   * Modifies a score according to combination's interaction with a joker
   *
   * @param score Current score
   * @param j Joker that modifies the score
   * @return Score with combination-specific modifications applied
   */
  def applyEffect(score: Score, j: Joker): Score


  /**
   * Returns the set of relevant cards (those that produce the combination)
   *
   * @param cards Set of cards that produces the combination
   * @return Tuple with the form (relevantCards, extraCards)
   */
  def getRelevantCards(cards:ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card])
}
