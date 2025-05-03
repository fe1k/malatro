package pokercombinations.combinations

import cards.Card
import score.Score

import scala.collection.mutable.ArrayBuffer

class Straight extends AbstractStraight {
  val name: String = "Straight"
  val baseScore: Score = new Score(30, 4)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    isStraight(cards)
  }
}
