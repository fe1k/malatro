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
  /** Gets the description of the joker's ability */
  def description: String

  /** Applies joker's effect.
   * @param playedCards Cards that were played in this hand
   * @param score The score before triggering the joker's effect
   * @return A new Score after applying the joker's effect
   */
  def applyEffect(playedCards: ArrayBuffer[Card], score: Score): Score
}

