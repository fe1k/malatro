package deck.cards

import deck.cards.ranks.Rank
import deck.cards.suits.{Club, Diamond, Heart, Spade, Suit}
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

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

  override def hashCode(): Int = {
    31 * rank.hashCode() + suit.hashCode()
  }

  override def toString: String = s"$rank$suit"

  /**
   * Applies score modifications based on this card's suit and rank,
   * using the provided list of jokers.
   *
   * The score is updated sequentially: each joker applies its effect
   * to both the suit and the rank of this card, in order.
   *
   * @param score The initial score to modify.
   * @param jokers The list of jokers to apply its effects.
   * @return The final modified score after adding card's value and all joker effects.
   */
  def applyScore(score: Score, jokers: ArrayBuffer[Joker]): Score = {
    var resultScore = score.addChips(rank.value)

    for (j <- jokers) {
      resultScore = suit.applyEffect(resultScore, j)

      resultScore = rank.applyEffect(resultScore, j)
    }

    resultScore
  }
}
