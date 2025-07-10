package deck.cards.ranks

import jokers.Joker
import score.Score

/** Base trait for card ranks (Ace, King, Two, etc.).
 *
 * Any implementation of this trait must provide a value, an order
 * and a kind to represent the rank of a playing card.
 */
trait Rank {
  /**
   * Numerical value used for scoring.
   * @return The numerical value of this rank
   */
  def value: Int

  /**
   * Order of rank that defines relative position between ranks.
   * @return The ordering value of this rank
   */
  def order: Int

  /**
   * Secondary of rank that defines relative position between ranks.
   * All ranks have None as secondaryOrder except Ace that has 14
   * for high-straights.
   *
   * @return The secondary ordering value of this rank
   */
  def secondaryOrder: Option[Int]

  /**
   * Kind of rank that categorizes it.
   * @return The category of this rank
   */
  def kind: String

  /**
   * Modifies a score according to rank's interaction with a joker
   * @param score Current score
   * @param j Joker that modifies the score
   * @return Score with rank-specific modifications applied
   */
  def applyEffect(score: Score, j: Joker): Score

  /**
   * Label of the rank used for display.
   *
   * @return The string label of this rank
   */
  def label: String
}