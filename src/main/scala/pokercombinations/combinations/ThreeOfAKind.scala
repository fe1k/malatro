package pokercombinations.combinations

import cards.Card
import score.Score

import scala.collection.mutable.ArrayBuffer

class ThreeOfAKind extends AbstractGroup {
  val name: String = "Three of a Kind"
  val baseScore: Score = new Score(30, 3)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    hasGroupOfSize(cards, 3)
  }
}
