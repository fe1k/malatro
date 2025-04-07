package jokers

import score.Score

object ScaryFace 
  extends AbstractJoker("Played face cards give +30 Chips when scored") {
  def shouldApplyEffect(hand: Hand, score: Score): Boolean = true

  def applyEffect(score: Score): Score = Score(0, 0)
}
