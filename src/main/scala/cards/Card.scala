package cards

import cards.ranks.Rank
import cards.suits.Suit

/** Represents a playing card in a standard deck.
 *
 * @constructor Creates a new card with specific rank and suit.
 * @param _rank The rank of the card (e.g., Ace, King, Two).
 * @param _suit The suit of the card (e.g., Hearts, Diamonds).
 *
 * @example {{{
 *   val aceOfSpades = new Card(Ace, Spade)
 * }}}
 */
class Card(private var _rank: Rank, private var _suit: Suit) {

  /** Getter for rank. */
  def rank: Rank = _rank

  /** Getter for suit. */
  def suit: Suit = _suit

  /** Setter for rank. */
  def rank_=(newRank: Rank): Unit = _rank = newRank

  /** Setter for suit. */
  def suit_=(newSuit: Suit): Unit = _suit = newSuit

  /** Checks if two cards are equal (same rank and suit). */
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Card]){
      val that = obj.asInstanceOf[Card]
      this.rank == that.rank && this.suit == that.suit
    }else{
      false
    }
  }
}
