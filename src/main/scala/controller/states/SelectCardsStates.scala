package controller.states

class SelectCardsStates(context: GameController) extends AbstractGameState(context) {

  override def toSelectActionState(): Unit = {
    if (context.selectCards.isEmpty) {
      actionError("Select Cards")
    }
    
    context.setState(new SelectActionState(context))
  }
}
