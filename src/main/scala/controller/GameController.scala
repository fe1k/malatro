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
  _player.registerObserver(this)
  private val _seed: Random = new Random(s)
  private val _jokerPool: ArrayBuffer[Joker] = ArrayBuffer(new DeviousJoker, new EvenSteven,
    new GreedyJoker, new ScaryFace)

  private var _deck: Deck = new Deck(seed)
  private var _firstDealInRound: Boolean = true
  private var _state: State = new SelectBlindState(this)

  def player: Player = _player
  def seed: Random = _seed
  def deck: Deck = _deck
  def blindTarget: Int = _player.blindTarget
  def accumulatedScore: Score = _player.accumulatedScore
  def firstDealInRound: Boolean = _firstDealInRound
  def jokerPool: ArrayBuffer[Joker] = _jokerPool.clone()
  private[controller] def state: State = _state
  
  def deck_=(newDeck: Deck): Unit = _deck = newDeck
  def blindTarget_=(newTarget: Int): Unit = _player.blindTarget = newTarget
  def accumulatedScore_=(newScore: Score): Unit = _player.accumulatedScore = newScore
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

  def deal(): Unit = _state.deal()
  def play(): Unit = _state.play()
  def discard(): Unit = _state.discard()

  def update(): Unit = {
    setState(new GameOverState(this))
  }
}

