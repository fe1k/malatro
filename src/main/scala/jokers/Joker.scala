package jokers

import hand.Hand
import score.Score

/** Base trait for jokers
 *
 * @param description Description of joker's ability
 *
 */
trait Joker {
  val description: String

  /** Determines if the effect triggers and how many times it should.
   *
   * @param hand The Hand that is played
   *
   * @return Tuple where:
   *         - First element is a Boolean that dictates if the effect should
   *         trigger.
   *         - Second element is an Int which represents the amount of cards that
   *         trigger this effect.
   */
  def shouldApplyEffect(hand: Hand): (Boolean, Int)

  /** Applies joker's effect.
   *
   * @param score The score before triggering the joker's effect
   *
   * @return A new Score, after triggering the joker's effect
   */
  def applyEffect(score: Score): Score
}
