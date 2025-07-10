package deck

import cards.Card
import cards.ranks._
import cards.suits._

import scala.collection.mutable.ArrayBuffer
import scala.util.Random

/** Represents a deck of playing cards.
 *
 * The deck is initialized with 52 standard playing cards (13 ranks in 4 suits)
 * and is automatically shuffled upon creation.
 */
class Deck(random: Random) {
  private val _suits: ArrayBuffer[Suit] = ArrayBuffer(new Heart, new Diamond, new Club, new Spade)
  private val _ranks: ArrayBuffer[Rank] = ArrayBuffer(
    new Ace, new Two, new Three, new Four, new Five, new Six, new Seven,
    new Eight, new Nine, new Ten, new Jack, new Queen, new King
  )

  /** The internal collection of cards remaining in the deck */
  private val _cards: ArrayBuffer[Card] = initializeDeck()

  /** Initializes a standard 52-card deck with all combinations of suits and ranks,
   * then shuffles the deck randomly.
   *
   * @return A new shuffled ArrayBuffer containing all 52 standard playing cards
   */
  private def initializeDeck(): ArrayBuffer[Card] = {
    var deck: ArrayBuffer[Card] = ArrayBuffer[Card]()
    for (suit <- _suits) {
      for (rank <- _ranks) {
        deck += new Card(rank, suit)
      }
    }

    deck = random.shuffle(deck)
    deck
  }

  /** Draws the specified number of cards from the top of the deck.
   *
   * @param amount The number of cards to draw
   * @return An ArrayBuffer containing the drawn cards
   * @note When attempting to draw more cards than there are left, it draws them all and keeps an empty deck
   */
  def drawCards(amount: Int): ArrayBuffer[Card] = {
    val drawn: ArrayBuffer[Card] = ArrayBuffer[Card]()

    for (_ <- 0 until amount if _cards.nonEmpty) {
      drawn += _cards.remove(cards.size - 1)
    }

    drawn
  }

  /** Getter for cards */
  def cards: ArrayBuffer[Card] = _cards.clone()

  /** Getter for number of cards remaining in the deck */
  def remainingCards: Int = _cards.size

  override def toString: String = {

    val lines = _suits.map { suit =>
      val row = _ranks.map { rank =>
        val card = new Card(rank, suit)
        if (cards.contains(card))
          f"${card.toString}%-6s"
        else
          " " * 6
      }.mkString(", ")
      s"${suit.symbol} $row"
    }

    lines.mkString("\n")
  }

}
