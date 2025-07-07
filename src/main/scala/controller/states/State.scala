package controller.states

/**
 * Defines the interface for all game states, including
 * the transitions between phases and the core actions
 * that each state must implement.
 */
trait State {

  /** Transition to the phase where a new blind is selected. */
  def toSelectBlindState(): Unit

  /** Transition to the phase that deals a new hand. */
  def toDealHandState(): Unit

  /** Transition to the phase where cards are selected. */
  def toSelectCardsState(): Unit

  /** Transition to the phase where the player chooses what action to perform. */
  def toSelectActionState(): Unit

  /** Transition to the phase that processes the play result. */
  def toPlayCardsState(): Unit

  /** Transition to the phase that processes the discard result. */
  def toDiscardCardsState(): Unit

  /** Transition to the game over phase. */
  def toGameOverState(): Unit

  
  /** Perform the action of dealing a new hand of cards and/or jokers.*/
  def deal(): Unit

  /** Perform the action of playing the selected cards. */
  def play(): Unit

  /** Perform the action of discarding the selected cards. */
  def discard(): Unit
}
