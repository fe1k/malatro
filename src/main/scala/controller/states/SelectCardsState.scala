package controller.states

import controller.GameController

class SelectCardsState(context: GameController) extends AbstractGameState(context) {

  override def toSelectActionState(): Unit = {
    context.setState(new SelectActionState(context))
  }
}
