package jokers

import cards.Card
import hand.Hand
import score.Score

import scala.collection.mutable.ArrayBuffer

class ScaryFace
  extends AbstractJoker("Played face cards give +30 Chips when scored") {

  def applyEffect(playedCards: ArrayBuffer[Card], score: Score): Score = Score(0,0)
}
