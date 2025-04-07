package jokers

import score.Score

object DeviousJoker 
  extends AbstractJoker("+100 Chips if played hand contains a Straight") {
  def shouldApplyEffect(hand: Hand, score: Score): Boolean = true

  def applyEffect(score: Score): Score = Score(0,0)
}
