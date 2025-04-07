package jokers

import score.Score

object GreedyJoker 
  extends AbstractJoker("Played cards with Diamond suit give +3 Mult when scored") {
  def shouldApplyEffect(hand: Hand, score: Score): Boolean = true

  def applyEffect(score: Score): Score = Score(0, 0)
}
