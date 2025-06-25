package controller.states

import controller.GameController

class DiscardCards(context: GameController) extends GameState(context) {
  override def toSelectCardsState(): Unit = {
    context.setState(new SelectCards(context))
  }

  override def discardCards(): Unit = {
    // Should discard cards only if there are any discards left
  }
}
