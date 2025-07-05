package controller.states

import controller.GameController
import deck.Deck
import deck.cards.Card
import hand.Hand
import jokers.Joker

import scala.collection.mutable.ArrayBuffer

class DealHandState(context: GameController) extends AbstractGameState(context) {

  override def toSelectCardsState(): Unit = {
    context.playerHand = new Hand(ArrayBuffer[Card](), ArrayBuffer[Joker]())
    context.deck = new Deck(context.seed)
    
    if (context.firstDealInRound) {
      val jokerPool = context.jokerPool
      val jokersToDraw = context.seed.between(1, 3)
      val selectedJokers = context.seed.shuffle(jokerPool).take(jokersToDraw)
      
      context.playerJokers = ArrayBuffer[Joker]()
      context.playerJokers ++= selectedJokers
      context.firstDealInRound = false
    }
    
    val missingCards = context.playerHand.maxCards - context.playerCards.size
    val drawnCards = context.deck.drawCards(missingCards)
    context.playerHand.cards ++= drawnCards

    context.setState(new SelectCardsState(context))
  }
}
