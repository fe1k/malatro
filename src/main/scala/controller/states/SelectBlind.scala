package controller.states

import controller.GameController

class SelectBlind(context: GameController) extends GameState(context) {
  override def toDealHandState(): Unit = {
    context.setState(new DealHand(context))
  }
}
