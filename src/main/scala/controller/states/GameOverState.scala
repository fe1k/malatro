package controller.states

import controller.GameController

/** Represents the terminal game state indicating the end of the game.
 *
 * @constructor Creates a new GameOverState with the specified game controller.
 * @param context The game controller that manages the game state.
 * @note This is a terminal state with no valid transitions
 */
class GameOverState(context: GameController) extends AbstractGameState(context)