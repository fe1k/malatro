package jokers

import cards.Card
import hand.Hand
import score.Score

import scala.collection.mutable.ArrayBuffer

class GreedyJoker 
  extends AbstractJoker("Played cards with Diamond suit give +3 Mult when scored") {

  def applyEffect(playedCards: ArrayBuffer[Card], score: Score): Score = Score(0,0)
}
