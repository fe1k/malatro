package controller.states

import controller.GameController
import hand.exceptions.MaxDiscardCountExceededException

/** Represents the game state where the player discards cards from their hand.
 *
 *
 * @constructor Creates a new DiscardCardsState with the specified game controller.
 * @param context The game controller that manages state transitions and game data.
 */
class DiscardCardsState(context: GameController) extends AbstractGameState(context) {

  override def toSelectActionState(): Unit = {
    context.setState(new SelectActionState(context))
  }
  
  override def toSelectCardsState(): Unit = {
    context.setState(new SelectCardsState(context))
  }

  override def toDealHandState(): Unit = {
    context.setState(new DealHandState(context))
  }

  /** Executes the card discarding logic and transitions to appropriate next state.
   *
   * Flow:
   * 1. Attempts player's discard action (delegates to Player class)
   * 2. On success: proceeds to deal new hand
   * 3. On discard limit exceeded: returns to action selection
   * 4. On other errors: returns to card selection
   */
  override def discard(): Unit = {
    try {
      context.player.discard()
      this.toDealHandState()
    } catch {
      case e: MaxDiscardCountExceededException => this.toSelectActionState()
      case _ => this.toSelectCardsState()
    }
  }
}
