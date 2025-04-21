package pokercombinations.combinations

import cards.Card
import pokercombinations.checkers.FlushChecker
import score.Score

import scala.collection.mutable.ArrayBuffer

class Flush extends PokerCombination {
  val name: String = "Flush"
  val baseScore: Score = new Score(35, 4)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    FlushChecker.isFlush(cards)
  }
}
