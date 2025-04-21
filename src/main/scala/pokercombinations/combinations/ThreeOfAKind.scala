package pokercombinations.combinations

import cards.Card
import pokercombinations.checkers.GroupChecker
import score.Score

import scala.collection.mutable.ArrayBuffer

class ThreeOfAKind extends PokerCombination {
  val name: String = "Three of a Kind"
  val baseScore: Score = new Score(30, 3)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    GroupChecker.hasGroupOfSize(cards, 3)
  }
}
