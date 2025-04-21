package pokercombinations.combinations

import cards.Card
import pokercombinations.checkers.StraightChecker
import score.Score

import scala.collection.mutable.ArrayBuffer

class Straight extends PokerCombination {
  val name: String = "Straight"
  val baseScore: Score = new Score(30, 4)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    StraightChecker.isStraight(cards)
  }
}
