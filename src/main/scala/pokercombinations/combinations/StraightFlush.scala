package pokercombinations.combinations

import cards.Card
import pokercombinations.checkers.{FlushChecker, StraightChecker}
import score.Score

import scala.collection.mutable.ArrayBuffer

class StraightFlush extends PokerCombination {
  val name: String = "Straight Flush"
  val baseScore: Score = new Score(100, 8)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    StraightChecker.isStraight(cards) && FlushChecker.isFlush(cards)
  }
}
