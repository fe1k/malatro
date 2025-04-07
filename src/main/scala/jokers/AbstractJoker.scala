package jokers

import score.Score

abstract class AbstractJoker(val description: String) extends Joker {
  def getDescription: String = description

  def shouldApplyEffect(hand: Hand, score: Score): Boolean

  def applyEffect(score: Score): Score
}
