package jokers

import hand.Hand
import score.Score

class GreedyJoker 
  extends AbstractJoker("Played cards with Diamond suit give +3 Mult when scored") {
  def shouldApplyEffect(hand: Hand): (Boolean, Int) = (true, 1)

  def applyEffect(score: Score): Score = Score(0, 0)
}
