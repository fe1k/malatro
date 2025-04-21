package pokercombinations.combinations

import cards.Card
import score.Score

import scala.collection.mutable.ArrayBuffer

class HighCard extends PokerCombination {
  val name: String = "High Card"
  val baseScore: Score = new Score(5, 1)

  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    true
  }
}
