package jokers

import hand.Hand
import score.Score

class EvenSteven 
  extends AbstractJoker("Played cards with even rank give +4 Mult when scored (10, 8, 6, 4, 2)") {
  def shouldApplyEffect(hand: Hand): (Boolean, Int) = (true, 1)

  def applyEffect(score: Score): Score = Score(0, 0)
}
