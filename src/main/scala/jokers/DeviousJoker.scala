package jokers

import cards.Card
import hand.Hand
import score.Score

import scala.collection.mutable.ArrayBuffer

class DeviousJoker 
  extends AbstractJoker("+100 Chips if played hand contains a Straight") {

  def applyEffect(playedCards: ArrayBuffer[Card], score: Score): Score = Score(0,0)
}
