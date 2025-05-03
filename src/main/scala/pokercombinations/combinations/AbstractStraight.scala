package pokercombinations.combinations

import cards.Card
import cards.ranks.Ace

import scala.collection.mutable.ArrayBuffer

abstract class AbstractStraight extends PokerCombination {
  def isStraight(cards: ArrayBuffer[Card]): Boolean = {
    val orders: ArrayBuffer[Int] = ArrayBuffer[Int]()

    for (card <- cards) {
      val rank = card.getRank
      orders += rank.order
      if (rank == Ace) {
        orders += Ace.secondaryOrder
      }
    }

    val distinctSorted = orders.distinct.sorted

    var count = 1
    var found = false

    for (i <- 1 until distinctSorted.length) {
      if (distinctSorted(i) == distinctSorted(i - 1) + 1) {
        count += 1
        if (count == 5) {
          found = true
        }
      } else if (distinctSorted(i) != distinctSorted(i - 1)) {
        count = 1
      }
    }
    found
  }
}
