package jokers

import cards.Card
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Abstract base class for implementing jokers
 *
 * This class provides common functionality for all Joker implementations,
 * including equality comparison and a concrete implementation of the
 * description getter.
 *
 * @constructor Creates a new Joker with the given description
 *
 * @param description Description of joker's ability
 */
abstract class AbstractJoker(val description: String) extends Joker {

  def getDescription: String = description
  
  /** Checks if two jokers are equal (same description) */
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Joker]) {
      val j = obj.asInstanceOf[Joker]
      description == j.getDescription
    }else{
      false
    }
  }

  def applyEffect(playedCards: ArrayBuffer[Card], score: Score): Score
}
