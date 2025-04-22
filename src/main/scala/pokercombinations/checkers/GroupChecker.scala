package pokercombinations.checkers

import cards.Card
import cards.ranks.Rank

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

object GroupChecker {
  def countRanks(cards: ArrayBuffer[Card]): mutable.Map[Rank, Int] = {
    val rankCounts: mutable.Map[Rank, Int] = mutable.Map.empty

    for (card <- cards){
      if(rankCounts.contains(card.getRank)) {
        rankCounts(card.getRank) += 1
      } else {
        rankCounts(card.getRank) = 1
      }
    }

    rankCounts
  }

  def hasGroupOfSize(cards: ArrayBuffer[Card], n: Int): Boolean = {
    countRanks(cards).values.exists(_ == n)
  }

  def hasMultipleGroups(
                         cards: ArrayBuffer[Card],
                         groupSize: Int
                       ): Boolean = {
    countRanks(cards).values.count(_ == groupSize) == 2
  }
}
