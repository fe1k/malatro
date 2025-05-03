package pokercombinations.combinations

import cards.Card
import score.Score

import scala.collection.mutable.ArrayBuffer

class FourOfAKind extends AbstractGroup {
  val name: String = "Four of a Kind"
  val baseScore: Score = new Score(60, 7)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    hasGroupOfSize(cards, 4)
  }
}