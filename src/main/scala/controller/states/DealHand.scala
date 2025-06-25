package controller.states

import controller.GameController

class DealHand(context: GameController) extends GameState(context) {
  override def toSelectCardsState(): Unit = {
    context.setState(new SelectCards(context))
  }
  
  override def drawCards(target: Player): Unit = {
    // Draw Cards & jokers (for initial hand only)
  }
}
