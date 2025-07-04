package controller.states
/
import controller.GameController
import controller.states.exceptions.{InvalidActionException, InvalidTransitionException}

abstract class AbstractGameState(protected val context: GameController) extends State {
  context.setState(this)

  def toSelectBlindState(): Unit = {
    transitionError("toSelectBlindState")
  }

  def toDealHandState(): Unit = {
    transitionError("toDealHandState")
  }

  def toSelectCardsState(): Unit = {
    transitionError("toSelectCardsState")
  }

  def toSelectActionState(): Unit = {
    transitionError("toSelectActionState")
  }

  def toPlayCardsState(): Unit = {
    transitionError("toPlayCardsState")
  }

  def toDiscardCardsState(): Unit = {
    transitionError("toDiscardCardsState")
  }

  def toGameOverState(): Unit = {
    transitionError("toGameOverState")
  }

  def playCards(): Unit = {
    actionError("playCards")
  }

  def discardCards(): Unit = {
    actionError("discardCards")
  }

  def drawCards(): Unit = {
    actionError("drawCards")
  }

  protected def transitionError(targetState: String): Unit = {
    throw new InvalidTransitionException(
      s"Cannot transition from ${getClass.getSimpleName} to $targetState"
    )
  }

  protected def actionError(targetAction: String): Unit = {
    throw new InvalidActionException(
      s"Cannot do $targetAction in ${getClass.getSimpleName}"
    )
  }
}

