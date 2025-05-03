package pokercombinations.combinations

import cards.Card
import score.Score

import scala.collection.mutable.ArrayBuffer

class Pair extends AbstractGroup {
  val name: String = "Pair"
  val baseScore: Score = new Score(10, 2)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    hasGroupOfSize(cards, 2)
  }
}
