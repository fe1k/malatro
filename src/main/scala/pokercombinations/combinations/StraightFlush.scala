package pokercombinations.combinations

import cards.Card
import score.Score

import scala.collection.mutable.ArrayBuffer

class StraightFlush extends PokerCombination {
  val name: String = "Straight Flush"
  val baseScore: Score = new Score(100, 8)

  private val straight = new Straight
  private val flush = new Flush
  
  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    straight.isStraight(cards) && flush.isFlush(cards)
  }
}
