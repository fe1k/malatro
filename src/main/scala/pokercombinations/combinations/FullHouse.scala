package pokercombinations.combinations

import cards.Card
import pokercombinations.checkers.GroupChecker
import score.Score

import scala.collection.mutable.ArrayBuffer

class FullHouse extends PokerCombination {
  val name: String = "Full House"
  val baseScore: Score = new Score(40, 4)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    val counts = GroupChecker.countRanks(cards).values.toArray.sorted
    counts.sameElements(Array(2, 3)) || counts.sameElements(Array(3, 2))
  }
}
