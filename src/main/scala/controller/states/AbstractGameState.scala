package controller.states

import controller.GameController
import controller.states.exceptions.{InvalidActionException, InvalidTransitionException}

/** Abstract base class for all game states.
 *
 * Provides default implementations for all state transitions and actions that throw
 * `InvalidTransitionException` or `InvalidActionException` when called in invalid states.
 * Concrete state classes should override the allowed transitions and actions.
 *
 * @constructor Initializes the state and registers it with the game controller.
 * @param context The game controller that manages the game state and transitions.
 */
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

  def deal(): Unit = {
    actionError("deal")
  }

  def play(): Unit = {
    actionError("play")
  }

  def discard(): Unit = {
    actionError("discard")
  }

  /** Generates an invalid transition exception.
   *
   * @param targetState The name of the target state that was invalid
   * @return Nothing
   * @throws InvalidTransitionException with descriptive message
   */
  private def transitionError(targetState: String): Unit = {
    throw new InvalidTransitionException(
      s"Cannot transition from ${getClass.getSimpleName} to $targetState"
    )
  }

  /** Generates an invalid action exception.
   *
   * @param targetAction The name of the action that was invalid
   * @return Nothing
   * @throws InvalidActionException with descriptive message
   */
  private def actionError(targetAction: String): Unit = {
    throw new InvalidActionException(
      s"Cannot do $targetAction in ${getClass.getSimpleName}"
    )
  }
}

