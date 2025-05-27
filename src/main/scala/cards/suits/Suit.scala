package cards.suits

import jokers.Joker
import score.Score

/** Base trait for card suits (Hearts, Diamonds, Clubs, Spades). */
trait Suit {
  def name:String

  def applyEffect(score: Score, j: Joker): Score
}
