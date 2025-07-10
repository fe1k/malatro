package controller.states

import controller.GameController
import controller.exceptions.GameOverException
import hand.exceptions.MaxPlayCountExceededException
import score.Score

/** Represents the game state where played cards are evaluated against the blind target.
 *
 * This state handles the core gameplay mechanic of comparing the player's accumulated score
 * against the current blind target. Depending on the outcome, it either:
 * 1. Advances to selecting a new blind (if target was met)
 * 2. Deals a new hand (if target wasn't met)
 *
 * @constructor Creates a new PlayCardsState with the specified game controller.
 * @param context The game controller containing game state and scoring information.
 */
class PlayCardsState(context: GameController) extends AbstractGameState(context) {

  override def toSelectBlindState(): Unit = {
    context.setState(new SelectBlindState(context))
  }

  override def toDealHandState(): Unit = {
    context.setState(new DealHandState(context))
  }

  override def toSelectCardsState(): Unit = {
    context.setState(new SelectCardsState(context))
  }
  
  /** Executes the card playing logic and determines next game state.
   *
   * The method:
   * 1. Attempts to play the player's selected cards
   * 2. Compares the resulting score against the blind target
   * 3. Transitions to appropriate next state based on outcome
   *
   * Exception handling:
   * - Notifies player on MaxPlayCountExceeded
   * - Resets to card selection for other errors
   */
  override def play(): Unit = {
    try {
      val played = context.player.play()

      if (context.accumulatedScore >= context.blindTarget) {
        context.accumulatedScore = 0
        context.firstDealInRound = true
        this.toSelectBlindState()
      } else {
        this.toDealHandState()
      }

    } catch {
      case gameOver: GameOverException => 
      case e: MaxPlayCountExceededException => context.player.notifyObserver()
      case _ => this.toSelectCardsState()
    }
  }
  
}
