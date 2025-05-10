package hand

import cards.Card
import jokers.Joker

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

/** Represents a player's hand of cards and jokers
 *
 * Provides operations for adding/removing cards and jokers, and playing cards.
 *
 * @constructor Creates a new hand with initial cards and jokers.
 * @param _cards  Initial set of cards in the hand.
 * @param _jokers Initial set of jokers in the hand.
 *
 * @example Basic usage:
 * {{{
 * val hand = new Hand(ArrayBuffer(card1, card2), ArrayBuffer(joker1))
 * hand.addCard(card3)
 * val played = hand.playCards(ArrayBuffer(0, 2))
 * }}}
 */
class Hand (private val _cards: ArrayBuffer[Card],
            private val _jokers: ArrayBuffer[Joker]) {

  /** Maximum capacity of cards allowed in hand. */
  private val _maxCards = 8
  /** Maximum capacity of jokers allowed in hand. */
  private val _maxJokers = 2

  /** Getter for cards */
  def cards: ArrayBuffer[Card] = _cards
  
  /** Getter for jokers */
  def jokers: ArrayBuffer[Joker] =_jokers

  /** Getter for maxCards */
  def maxCards: Int = _maxCards
  
  /** Getter for maxJokers */
  def maxJokers: Int = _maxJokers
  
  /** Checks if two hands are equal (same cards and jokers). */
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Hand]){
      val that = obj.asInstanceOf[Hand]
      this.cards == that.cards && this.jokers == that.jokers
    }else{
      false
    }
  }

  /** Adds a card to the hand.
   *
   * @param card The card to be added
   */
  def addCard(card: Card): Unit = {
    cards += card
  }

  /** Removes a card from the hand by index.
   *
   * @param index Position of the card to be removed
   */
  def removeCard(index: Int): Unit = {
    cards.remove(index)
  }

  /** Adds a joker to the hand.
   *
   * @param joker The joker to be added.
   */
  def addJoker(joker: Joker): Unit = {
    jokers += joker
  }

  /** Removes the joker at the given index from the hand.
   *
   * @param index The index of the joker to be removed.
   */
  def removeJoker(index: Int): Unit = {
    jokers.remove(index)
  }

  /** Plays (removes and returns) the cards at the specified indices from the hand.
   *
   * @param indexes The indexes of the cards to play.
   * @return An ArrayBuffer containing the played cards, in the order specified.
   */
  def playCards(indexes: ArrayBuffer[Int]): ArrayBuffer[Card] = {
    val sortedIndexes = indexes.sorted.reverse
    val played = ArrayBuffer[Card]()

    for (i <- sortedIndexes) {
      played.prepend(cards.remove(i))
    }

    played
  }
}
