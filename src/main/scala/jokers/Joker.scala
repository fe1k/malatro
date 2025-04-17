package jokers

import cards.Card
import hand.Hand
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Base trait for jokers
 *
 * @param description Description of joker's ability
 *
 */
trait Joker {
  val description: String

  /** Getter for description */
  def getDescription: String

  /** Applies joker's effect.
   *
   * @param score The score before triggering the joker's effect
   *
   * @return A new Score, after triggering the joker's effect
   */
  def applyEffect(playedCards: ArrayBuffer[Card], score: Score): Score
}
