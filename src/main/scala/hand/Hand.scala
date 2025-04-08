package hand

import cards.Card
import jokers.Joker

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

class Hand (val cards: ArrayBuffer[Card], val jokers: ArrayBuffer[Joker]) {
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Hand]){
      val h = obj.asInstanceOf[Hand]
      cards == h.cards && jokers == h.jokers
    }else{
      false
    }
  }
}
