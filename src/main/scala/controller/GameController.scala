package controller

import controller.observer.Observer
import controller.states.{SelectBlind, State}

abstract class GameController extends Observer {
  private val player: Player = new Player
  player.registerObserver(this)

  private var state: State = new SelectBlind(this)

  def setState(newState: State): Unit = {
    state = newState
  }

  def toSelectBlindState(): Unit = {
    state.toSelectBlindState()
  }

  def toDealHandState(): Unit = {
    state.toDealHandState()
  }

  def toSelectCardsState(): Unit = {
    state.toSelectCardsState()
  }

  def toCalculateScoreState(): Unit = {
    state.toCalculateScoreState()
  }

  def toDiscardCardsState(): Unit = {
    state.toDiscardCardsState()
  }
  
  def playCards(): Unit = {
    state.playCards(player)
  }

  def discardCards(): Unit = {
    state.discardCards(player)
  }

  def drawCards(): Unit = {
    state.drawCards(player)
  }

  def update(): Unit = {
    state = new GameOver(this)
  }
}
