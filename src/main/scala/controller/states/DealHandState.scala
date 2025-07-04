package controller.states

class DealHandState(context: GameController) extends AbstractGameState(context) {

  override def toSelectCardsState(): Unit = {
    val seed = context.seed
    
    if (context.isFirstDeal) {
      val jokerPool = context.jokerPool
      val jokersToDraw = seed.between(1, 3)
      val selectedJokers = seed.shuffle(jokerPool).take(jokersToDraw)
      
      context.playerHand.jokers = ArrayBuffer[Joker]()
      context.playerHand.jokers ++= selectedJokers
      context.isFirstDeal = false
    }
    
    val missingCards = context.playerHand.maxCards - context.playerHand.cards.size
    val drawnCards = context.deck.drawCards(missingCards)
    context.playerHand.cards ++= drawnCards
    
    context.setState(new SelectCardsState(context))
  }
}
