package pokercombinations.combinations

import cards.Card
import pokercombinations.checkers.GroupChecker
import score.Score

import scala.collection.mutable.ArrayBuffer

class FourOfAKind extends PokerCombination {
  val name: String = "Four of a Kind"
  val baseScore: Score = new Score(60, 7)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    GroupChecker.hasGroupOfSize(cards, 4)
  }
}