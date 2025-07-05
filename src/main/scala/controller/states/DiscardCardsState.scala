package controller.states

import controller.GameController

class DiscardCardsState(context: GameController) extends AbstractGameState(context) {

  override def drawCards(): Unit = {
    val indexesToDiscard = context.selectedIndexes
    
    if (context.playerHand.discardCount >= context.playerHand.maxDiscards) {
      context.setState(new SelectActionState(context))
    } else {
      context.playerHand.discardCards(indexesToDiscard)
      context.setState(new DealHandState(context))
    }
  }
}
