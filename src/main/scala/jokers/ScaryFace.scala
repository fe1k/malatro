package jokers

import hand.Hand
import score.Score

class ScaryFace
  extends AbstractJoker("Played face cards give +30 Chips when scored") {
  def shouldApplyEffect(hand: Hand): (Boolean, Int) = (true, 1)

  def applyEffect(score: Score): Score = Score(0, 0)
}
