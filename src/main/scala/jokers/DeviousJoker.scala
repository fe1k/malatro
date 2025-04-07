package jokers

import hand.Hand
import score.Score

class DeviousJoker 
  extends AbstractJoker("+100 Chips if played hand contains a Straight") {
  def shouldApplyEffect(hand: Hand): (Boolean, Int) = (true, 1)

  def applyEffect(score: Score): Score = Score(0,0)
}
