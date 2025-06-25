package controller.states

import controller.GameController

class CalculateScore(context: GameController) extends GameState(context) {
  override def toSelectBlindState(): Unit = {
    context.setState(new SelectBlind(context))
  }

  override def toDealHandState(): Unit = {
    context.setState(new DealHand(context))
  }

  def compareScore(): Unit = {
    // Should check if score wins or not. If not, should check if there are any plays left
    // This may be turned into a state
  }
}
