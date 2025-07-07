package controller.states

import controller.GameController

/** Represents the game state where the player selects cards from their hand.
 *
 * This state serves as a transition point after cards have been dealt and before
 * the player chooses their action with the selected cards.
 *
 * @constructor Creates a new SelectCardsState with the specified game controller.
 * @param context The game controller that manages state transitions and game data.
 */
class SelectCardsState(context: GameController) extends AbstractGameState(context) {

  override def toSelectActionState(): Unit = {
    context.setState(new SelectActionState(context))
  }
}
