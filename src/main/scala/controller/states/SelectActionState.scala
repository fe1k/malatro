package controller.states

import controller.GameController

class SelectActionState(context: GameController) extends AbstractGameState(context) {

  override def playCards(): Unit = {
    
    context.setState(new PlayCardsState(context))
  }

  override def discardCards(): Unit = {
    
    context.setState(new DiscardCardsState(context))
  }
}
