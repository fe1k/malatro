package pokercombinations.combinations

import deck.cards.Card
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Abstract base class for poker hand combinations.
 *
 * Provides default implementations for combination name handling and equality comparison.
 *
 * @constructor Creates a new poker combination with specified name and base score
 * @param _name The name of this poker combination (e.g., "Flush", "Straight")
 * @param _baseScore The base score awarded when this combination is played
 *
 */
abstract class AbstractPokerCombination(
                                         private val _name: String,
                                         private val _baseScore: Score
                                       ) extends PokerCombination {
  def name: String = _name

  def baseScore: Score = _baseScore
  
  /** Checks if two combinations are equal (same name) */
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[PokerCombination]) {
      val that = obj.asInstanceOf[PokerCombination]
      this.name == that.name
    }else{
      false
    }
  }

  def isCombination(cards: ArrayBuffer[Card]): Boolean
  
  def applyEffect(score: Score, j: Joker): Score

  def getRelevantCards(cards:ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card])
}
