package cards

import cards.ranks.Rank
import cards.suits.Suit

/** Represents a playing card in a standard deck.
 *
 * @constructor Creates a new card with specific rank and suit.
 * @param rank The rank of the card (e.g., Ace, King, Two).
 * @param suit The suit of the card (e.g., Hearts, Diamonds).
 *
 * @example {{{
 *   val aceOfSpades = new Card(Ace, Spade)
 * }}}
 */
class Card(val rank: Rank, val suit: Suit) {

  /** Getter for rank. */
  def getRank: Rank = rank

  /** Getter for suit. */
  def getSuit: Suit = suit

  /** Checks if two cards are equal (same rank and suit). */
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Card]){
      val c = obj.asInstanceOf[Card]
      rank == c.getRank && suit == c.getSuit
    }else{
      false
    }
  }
}
