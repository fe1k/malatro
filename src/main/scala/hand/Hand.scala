package hand

import cards.Card
import jokers.Joker

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

class Hand (val cards: ArrayBuffer[Card], val jokers: ArrayBuffer[Joker]) {
  private var maxCards = 8
  private var maxJokers = 2

  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Hand]){
      val h = obj.asInstanceOf[Hand]
      cards == h.cards && jokers == h.jokers
    }else{
      false
    }
  }

  def addCard(card: Card): Unit = {
    cards += card
  }

  def removeCard(index: Int): Unit = {
    cards.remove(index)
  }

  def addJoker(joker: Joker): Unit = {
    jokers += joker
  }

  def removeJoker(index: Int): Unit = {
    jokers.remove(index)
  }

  def playCards(indexes: ArrayBuffer[Int]): ArrayBuffer[Card] = {
    val sortedIndexes = indexes.sorted.reverse
    val played = ArrayBuffer[Card]()

    for (i <- sortedIndexes) {
      played.prepend(cards.remove(i))
    }

    played
  }
}
