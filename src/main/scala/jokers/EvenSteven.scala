package jokers

import cards.Card
import hand.Hand
import score.Score

import scala.collection.mutable.ArrayBuffer

class EvenSteven 
  extends AbstractJoker("Played cards with even rank give +4 Mult when scored (10, 8, 6, 4, 2)") {

  def applyEffect(playedCards: ArrayBuffer[Card], score: Score): Score = Score(0,0)
}
