package jokers

import score.Score

trait Joker {
  val description: String

  def shouldApplyEffect(hand: Hand, score: Score): Boolean

  def applyEffect(score: Score): Score
}
