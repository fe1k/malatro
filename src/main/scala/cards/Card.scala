package cards

import cards.ranks.Rank
import cards.suits.Suit

class Card(val rank: Rank, val suit: Suit) {
  
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Card]){
      val c = obj.asInstanceOf[Card]
      rank == c.rank && suit == c.suit
    }else{
      false
    }
  }
  
  def getRank: Rank = rank
  
  def getSuit: Suit = suit
}
