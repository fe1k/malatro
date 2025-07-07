package controller.states

import controller.GameController

import scala.util.Random

/** Represents the game state where the blind is selected (target score)
 *
 * This state transitions to `DealHandState` after randomly selecting a target score between
 * the configured minimum and maximum values. The selected target becomes the blind score that
 * players will aim to beat during the current round.
 *
 * @constructor Creates a new SelectBlindState with the specified game controller.
 * @param context The game controller that manages state transitions and game data.
 *
 * @note The target score range (1120-3360) is arbitrary and may be adjusted for game balance.
 */
class SelectBlindState(context: GameController) extends AbstractGameState(context) {
  
  override def toDealHandState(): Unit = {
    // Arbitrary target score, may change
    val minTarget: Int = 1120
    val maxTarget: Int = 3360
    
    val targetScore: Int = Random.between(minTarget, maxTarget)
    
    context.blindTarget = targetScore
    
    context.setState(new DealHandState(context))
  }
}

