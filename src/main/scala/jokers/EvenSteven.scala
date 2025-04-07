package jokers

import score.Score

object EvenSteven 
  extends AbstractJoker("Played cards with even rank give +4 Mult when scored (10, 8, 6, 4, 2)") {
  def shouldApplyEffect(hand: Hand, score: Score): Boolean = true

  def applyEffect(score: Score): Score = Score(0, 0)
}
