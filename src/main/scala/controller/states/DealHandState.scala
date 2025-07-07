package controller.states

import controller.GameController
import deck.Deck
import deck.cards.Card
import hand.Hand
import hand.exceptions.{MaxCardsExceededException, MaxJokersExceededException}
import jokers.Joker

import scala.collection.mutable.ArrayBuffer

/** Represents the game state where cards are dealt to the player's hand.
 *
 * This state handles both the initial deal of a new round (including joker assignment)
 * and subsequent deals within the same round. Transitions to `SelectCardsState` after
 * successful dealing or handles exceptions by resetting and re-entering this state.
 *
 * @constructor Creates a new DealHandState with the specified game controller.
 * @param context The game controller that manages game state and data.
 */
class DealHandState(context: GameController) extends AbstractGameState(context) {
  
  override def toSelectCardsState(): Unit = {
    context.setState(new SelectCardsState(context))
  }

  override def toDealHandState(): Unit = {
    context.setState(new DealHandState(context))
  }

  /**
   * Handles the card dealing logic with exception recovery.
   *
   * For the first deal in a round:
   * 1. Resets the deck and player's hand
   * 2. Randomly selects 1-2 jokers from the pool
   *
   * For all deals:
   * 1. Draws enough cards to fill the player's hand
   * 2. Transitions to card selection
   *
   * @throws MaxJokersExceededException If joker assignment fails (resets hand)
   * @throws MaxCardsExceededException  If card drawing fails (resets cards)
   * @note Uses the game's seed for all random operations
   */
  override def deal(): Unit = {
    try {
      // On first deal of round, reset hand and assign jokers
      if (context.firstDealInRound) {
        context.deck = new Deck(context.seed)
        context.playerHand = new Hand(ArrayBuffer[Card](), ArrayBuffer[Joker]())
        val jokerPool = context.jokerPool
        val jokersToDraw = context.seed.between(1, 3)
        val selectedJokers = context.seed.shuffle(jokerPool).take(jokersToDraw)
        context.playerJokers = selectedJokers.clone()
        context.firstDealInRound = false
      }
      
      val missing = context.playerHand.maxCards - context.playerCards.size
      val drawn = context.deck.drawCards(missing)
      context.playerCards = context.playerCards ++ drawn
      
      this.toSelectCardsState()
    } catch {
      case e: MaxJokersExceededException =>
        context.playerHand = new Hand(ArrayBuffer[Card](), ArrayBuffer[Joker]())
        context.firstDealInRound = true
        this.toDealHandState()
      case e: MaxCardsExceededException =>
        context.playerCards = ArrayBuffer[Card]()
        this.toDealHandState()
    }
  }
}
