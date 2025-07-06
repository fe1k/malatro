package controller

import controller.observer.Observer
import controller.states.{GameOverState, SelectBlindState, State}
import deck.Deck
import deck.cards.Card
import hand.Hand
import jokers.*
import score.Score

import scala.collection.mutable.ArrayBuffer
import scala.util.Random

class GameController(s: Long) extends Observer {

  private val _player: Player = new Player()
  private val _seed: Random = new Random(s)
  private val _jokerPool: ArrayBuffer[Joker] = ArrayBuffer(new DeviousJoker, new EvenSteven,
    new GreedyJoker, new ScaryFace)

  private var _deck: Deck = new Deck(seed)
  private var _blindTarget: Int = 0
  private var _accumulatedScore: Score = new Score(0,0)
  private var _firstDealInRound: Boolean = true
  private var _state: State = new SelectBlindState(this)

  def player: Player = _player
  def seed: Random = _seed
  def deck: Deck = _deck
  def blindTarget: Int = _blindTarget
  def accumulatedScore: Score = _accumulatedScore
  def firstDealInRound: Boolean = _firstDealInRound
  def jokerPool: ArrayBuffer[Joker] = _jokerPool.clone()
  private[controller] def state: State = _state
  
  def deck_=(newDeck: Deck): Unit = _deck = newDeck
  def blindTarget_=(newTarget: Int): Unit = _blindTarget = newTarget
  def accumulatedScore_=(newScore: Score): Unit = _accumulatedScore = newScore
  def firstDealInRound_=(flag: Boolean): Unit = _firstDealInRound = flag
  
  
  def setState(newState: State): Unit = _state = newState

  def playerHand: Hand = _player.hand
  def playerCards: ArrayBuffer[Card] = _player.hand.cards
  def playerJokers: ArrayBuffer[Joker] = _player.hand.jokers
  def selectedIndexes: ArrayBuffer[Int] = _player.selectedIndexes

  def playerHand_=(newHand: Hand): Unit = _player.hand = newHand
  def playerCards_=(newCards: ArrayBuffer[Card]): Unit = _player.hand.cards = newCards
  def playerJokers_=(newJokers: ArrayBuffer[Joker]): Unit = _player.hand.jokers = newJokers
  def selectedIndexes_=(newIndexes: ArrayBuffer[Int]): Unit = _player.selectedIndexes = newIndexes

  def toSelectBlindState(): Unit = _state.toSelectBlindState()
  def toDealHandState(): Unit = _state.toDealHandState()
  def toSelectCardsState(): Unit = _state.toSelectCardsState()
  def toSelectActionState(): Unit = _state.toSelectActionState()
  def toPlayCardsState(): Unit = _state.toPlayCardsState()
  def toDiscardCardsState(): Unit = _state.toDiscardCardsState()
  def toGameOverState(): Unit = _state.toGameOverState()

  def playCards(): Unit = _state.playCards()
  def discardCards(): Unit = _state.discardCards()
  def drawCards(): Unit = _state.drawCards()

  def update(): Unit = {
    setState(new GameOverState(this))
  }
}

