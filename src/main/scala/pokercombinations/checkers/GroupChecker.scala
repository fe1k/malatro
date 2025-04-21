package pokercombinations.checkers

import cards.Card
import cards.ranks.Rank

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

object GroupChecker {
  def countRanks(cards: ArrayBuffer[Card]): mutable.Map[Rank, Int] = {
    val rankCounts: mutable.Map[Rank, Int] = mutable.Map.empty
    rankCounts
  }

  def hasGroupOfSize(cards: ArrayBuffer[Card], n: Int): Boolean = {
    true
  }

  def hasMultipleGroups(
                         cards: ArrayBuffer[Card],
                         groupSize: Int,
                         minGroups: Int = 2
                       ): Boolean = {
    true
  }
}
