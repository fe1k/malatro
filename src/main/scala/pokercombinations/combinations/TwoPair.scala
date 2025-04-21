package pokercombinations.combinations

import cards.Card
import pokercombinations.checkers.GroupChecker
import score.Score

import scala.collection.mutable.ArrayBuffer

class TwoPair extends PokerCombination {
  val name: String = "Two Pair"
  val baseScore: Score = new Score(20, 2)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    GroupChecker.hasMultipleGroups(cards, 2)
  }
}
