package pokercombinations.combinations

import cards.Card
import score.Score

import scala.collection.mutable.ArrayBuffer

trait PokerCombination {
  val name: String
  val baseScore: Score

  def isCombination(cards: ArrayBuffer[Card]): Boolean
}
