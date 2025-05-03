package pokercombinations.combinations

import cards.Card

import scala.collection.mutable.ArrayBuffer

abstract class AbstractFlush extends PokerCombination {
  def isCombination(cards: ArrayBuffer[Card]): Boolean
  
  def isFlush(cards: ArrayBuffer[Card]): Boolean = {
    cards.map(_.suit).distinct.size == 1 && cards.size == 5
  }
}
