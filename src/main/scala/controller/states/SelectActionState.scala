package controller.states

import controller.GameController

/** Represents the game state where the player selects their action with chosen cards.
 *
 * This state provides three possible transitions:
 * 1. Playing selected cards (transition to `PlayCardsState`)
 * 2. Discarding selected cards (transition to `DiscardCardsState`)
 * 3. Selecting cards again (transition to `SelectCardsState`
 *
 * The player's choice determines which path the game state will follow.
 *
 * @constructor Creates a new SelectActionState with the specified game controller.
 * @param context The game controller that manages state transitions and game data.
 */
class SelectActionState(context: GameController) extends AbstractGameState(context) {

  override def toPlayCardsState(): Unit = {
    context.setState(new PlayCardsState(context))
  }

  override def toDiscardCardsState(): Unit = {
    context.setState(new DiscardCardsState(context))
  }

  override def toSelectCardsState(): Unit = {
    context.setState(new SelectCardsState(context))
  }
}
