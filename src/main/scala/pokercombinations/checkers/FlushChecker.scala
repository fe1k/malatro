package pokercombinations.checkers

import cards.Card

import scala.collection.mutable.ArrayBuffer

object FlushChecker {
  def isFlush(cards: ArrayBuffer[Card]): Boolean = {
    cards.map(_.suit).distinct.size == 1 && cards.size == 5
  }
}
