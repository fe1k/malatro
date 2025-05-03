package pokercombinations.combinations

import cards.Card
import score.Score

import scala.collection.mutable.ArrayBuffer

class TwoPair extends AbstractGroup {
  val name: String = "Two Pair"
  val baseScore: Score = new Score(20, 2)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    hasMultipleGroups(cards, 2)
  }
}
