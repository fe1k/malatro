package controller.states

trait State {
  def toSelectBlindState(): Unit
  def toDealHandState(): Unit
  def toSelectCardsState(): Unit
  def toSelectActionState(): Unit
  def toCalculateScoreState(): Unit
  def toDiscardCardsState(): Unit
}
