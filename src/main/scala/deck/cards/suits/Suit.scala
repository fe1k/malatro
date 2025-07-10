package deck.cards.suits

import jokers.Joker
import score.Score

/** Base trait for card suits (Hearts, Diamonds, Clubs, Spades). */
trait Suit {
  /** Suit's name */
  def name:String

  /**
   * Modifies a score according to suit's interaction with a joker
   * @param score Current score
   * @param j Joker that modifies the score
   * @return Score with suit-specific modifications applied
   */
  def applyEffect(score: Score, j: Joker): Score

  /**
   * Unicode symbol representing this suit for display.
   *
   * @return The string symbol of the suit
   */
  def symbol: String
}
