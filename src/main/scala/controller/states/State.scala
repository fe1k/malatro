package controller.states

trait State {
  def toSelectBlindState(): Unit
  
  def toDealHandState(): Unit

  def toSelectCardsState(): Unit

  def toSelectActionState(): Unit

  def toPlayCardsState(): Unit

  def toDiscardCardsState(): Unit
  
  def toGameOverState(): Unit
  
  def playCards(): Unit
  
  def discardCards(): Unit

  def drawCards(): Unit
}
