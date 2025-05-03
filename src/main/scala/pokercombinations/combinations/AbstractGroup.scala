package pokercombinations.combinations

import cards.Card
import cards.ranks.Rank

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

abstract class AbstractGroup extends PokerCombination {
  def isCombination(cards: ArrayBuffer[Card]): Boolean

  protected def countRanks(cards: ArrayBuffer[Card]): mutable.Map[Rank, Int] = {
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

  protected def hasGroupOfSize(cards: ArrayBuffer[Card], n: Int): Boolean = {
    countRanks(cards).values.exists(_ == n)
  }

  protected def hasMultipleGroups(
                         cards: ArrayBuffer[Card],
                         groupSize: Int
                       ): Boolean = {
    countRanks(cards).values.count(_ == groupSize) == 2
  }
}
