package pokercombinations.combinations

import cards.Card
import pokercombinations.checkers.GroupChecker
import score.Score

import scala.collection.mutable.ArrayBuffer

class Pair extends PokerCombination {
  val name: String = "Pair"
  val baseScore: Score = new Score(10, 2)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    GroupChecker.hasGroupOfSize(cards, 2)
  }
}
