package jokers

import cards.Card
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Base trait for jokers
 *
 * Any implementation of this trait must provide the description of
 * the joker's ability.
 */
trait Joker {
  /** String that contains the description of the joker's ability */
  val description: String

  /** Getter for description */
  def getDescription: String

  /** Applies joker's effect.
   *
   * @param score The score before triggering the joker's effect.
   *
   * @return A new Score, after triggering the joker's effect.
   */
  def applyEffect(playedCards: ArrayBuffer[Card], score: Score): Score
}
