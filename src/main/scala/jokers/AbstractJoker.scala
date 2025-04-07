package jokers

import hand.Hand
import score.Score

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

  /** Checks if two jokers are equal (same description) */
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Joker]) {
      val j = obj.asInstanceOf[Joker]
      description == j.description
    }else{
      false
    }
  }

  /** Getter for description */
  def getDescription: String = description

  def shouldApplyEffect(hand: Hand): (Boolean, Int)

  def applyEffect(score: Score): Score
}
