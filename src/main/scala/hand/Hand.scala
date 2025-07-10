package hand

import deck.cards.Card
import hand.exceptions.*
import jokers.Joker
import score.Score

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
class Hand (private var _cards: ArrayBuffer[Card],
            private var _jokers: ArrayBuffer[Joker]) {

  /** Maximum capacity of cards allowed in hand. */
  private val _maxCards = 8
  /** Maximum capacity of jokers allowed in hand. */
  private val _maxJokers = 2
  /** Maximum amount of plays that can be done. */
  private val _maxPlays = 3
  /** Maximum amount of discards that can be done. */
  private val _maxDiscards = 3

  /** Counts the amount of plays that have been done. */
  private var _playCount = 0
  /** Counts the amount of discards that have been done. */
  private var _discardCount = 0

  /** Getter for cards */
  def cards: ArrayBuffer[Card] = _cards.clone()
  /** Getter for jokers */
  def jokers: ArrayBuffer[Joker] =_jokers.clone()
  /** Getter for maxCards */
  def maxCards: Int = _maxCards
  /** Getter for maxJokers */
  def maxJokers: Int = _maxJokers
  /** Getter for maxPlays */
  def maxPlays: Int = _maxPlays
  /** Getter for maxDiscards */
  def maxDiscards: Int = _maxDiscards
  /** Getter for playCount */
  def playCount: Int = _playCount
  /** Getter for discardCount */
  def discardCount: Int = _discardCount

  /** Setter for cards */
  def cards_=(newCards: ArrayBuffer[Card]): Unit = _cards = newCards
  /** Setter for jokers */
  def jokers_=(newJokers: ArrayBuffer[Joker]): Unit = _jokers = newJokers
  /** Setter for playCount */
  private[hand] def playCount_=(newPlayCount: Int): Unit = _playCount = newPlayCount
  /** Setter for discardCount */
  private[hand] def discardCount_=(newDiscardCount: Int): Unit = _discardCount = newDiscardCount
  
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
    if (_cards.size >= maxCards) throw new MaxCardsExceededException
    _cards += card
  }

  /** Removes a card from the hand by index.
   *
   * @param index Position of the card to be removed
   */
  def removeCard(index: Int): Card = {
    if (index < 0 || index >= _cards.size) throw new InvalidCardIndexException
    _cards.remove(index)
  }

  /** Adds a joker to the hand.
   *
   * @param joker The joker to be added.
   */
  def addJoker(joker: Joker): Unit = {
    if (_jokers.size >= maxJokers) throw new MaxJokersExceededException
    _jokers += joker
  }

  /** Removes the joker at the given index from the hand.
   *
   * @param index The index of the joker to be removed.
   */
  def removeJoker(index: Int): Unit = {
    if (index < 0 || index >= _jokers.size) throw new InvalidJokerIndexException
    _jokers.remove(index)
  }

  /** Extracts (removes from hand and returns) the cards at the specified indexes from
   * hand.
   *
   * @param indexes The indexes of the cards to extract.
   * @return An ArrayBuffer containing the extracted cards
   */
  private def extractCards(indexes: ArrayBuffer[Int]): ArrayBuffer[Card] = {
    if (!indexes.forall(i => i >= 0 && i < cards.size)) throw new InvalidIndexesException

    val sortedIndexes = indexes.sorted.reverse
    val extraction = ArrayBuffer[Card]()

    for (i <- sortedIndexes) {
      extraction.prepend(removeCard(i))
    }

    extraction
  }

  /** Plays the cards at the specified indexes.
   *
   * @param indexes The indexes of the cards to play.
   * @return An ArrayBuffer containing the played cards.
   */
  def playCards(indexes: ArrayBuffer[Int]): ArrayBuffer[Card] = {
    if (playCount >= maxPlays) throw new MaxPlayCountExceededException
    if (indexes.size < 1) throw new TooFewCardsPlayedException
    if (indexes.size > 5) throw new TooManyCardsPlayedException

    val played = extractCards(indexes)
    playCount += 1
    played
  }

  /** Discards the cards at the specified indexes.
   *
   * @param indexes The indexes of the cards to discard
   * @return An ArrayBuffer containing the played cards.
   */
  def discardCards(indexes: ArrayBuffer[Int]): ArrayBuffer[Card] = {
    if (discardCount >= maxDiscards) throw new MaxDiscardCountExceededException
    if (indexes.size < 1) throw new TooFewCardsDiscardedException
    if (indexes.size > 5) throw new TooManyCardsDiscardedException

    val discarded = extractCards(indexes)
    discardCount += 1
    discarded
  }

  /** Sorts the hand by rank */
  def sortByRank(): Unit = {
    _cards = _cards.sortBy(-_.rank.order)
  }

  /** Sorts the hand by suit, and within each suit from highest to lowest rank. */
  def sortBySuit(): Unit = {
    _cards = _cards.sortBy(card => (card.suit.toString, -card.rank.order))
  }
}
