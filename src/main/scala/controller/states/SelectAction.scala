package controller.states

import controller.GameController

class SelectAction(context: GameController) extends GameState(context) {
  override def toCalculateScoreState(): Unit = {
    context.setState(new CalculateScore(context))
  }

  override def toDiscardCardsState(): Unit = {
    context.setState(new DiscardCards(context))
  }
  
  def selectAction(): Unit = {
    // Select Action (play or discard)
  }
}
