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


/** Manages the game flow and delegates actions to the current State.
 *
 * @constructor Creates a new GameController using the given seed for deterministic behavior.
 * @param s the seed to initialize the random number generator
 */
class GameController(s: Long) extends Observer {

  /** The Player instance under control. */
  private val _player: Player = new Player()
  _player.registerObserver(this)

  /** The random number generator, seeded for reproducibility. */
  private val _seed: Random = new Random(s)

  /** The pool of available Jokers for this game. */
  private val _jokerPool: ArrayBuffer[Joker] = ArrayBuffer(
    new DeviousJoker, new EvenSteven, new GreedyJoker, new ScaryFace
  )

  /** The current deck of cards. */
  private var _deck: Deck = new Deck(seed)

  /** Flag indicating if this is the first deal in the current round. */
  private var _firstDealInRound: Boolean = true

  /** The current State handling game logic. */
  private var _state: State = new SelectBlindState(this)

  /** Getter for player */
  def player: Player = _player

  /** Getter for seed */
  def seed: Random = _seed

  /** Getter for deck */
  def deck: Deck = _deck

  /** Getter for blindTarget */
  def blindTarget: Int = _player.blindTarget

  /** Getter for accumulatedScore */
  def accumulatedScore: Int = _player.accumulatedScore

  /** Getter for completedBlinds */
  def completedBlinds: Int = _player.completedBlinds

  /** Getter for highestScore */
  def highestScore: Score = _player.highestScore

  /** Getter for totalPlays */
  def totalPlays: Int = _player.totalPlays

  /** Getter for totalDiscards */
  def totalDiscards: Int = _player.totalDiscards

  /** Getter for firstDealInRound */
  def firstDealInRound: Boolean = _firstDealInRound

  /** Getter for jokerPool */
  def jokerPool: ArrayBuffer[Joker] = _jokerPool.clone()

  /** Getter for state */
  def state: State = _state

  /** Setter for deck */
  def deck_=(newDeck: Deck): Unit = _deck = newDeck

  /** Setter for blindTarget */
  def blindTarget_=(newTarget: Int): Unit = _player.blindTarget = newTarget

  /** Setter for accumulatedScore */
  def accumulatedScore_=(newScore: Int): Unit = _player.accumulatedScore = newScore

  /** Setter for completedBlinds */
  def completedBlinds_=(newBlinds: Int): Unit = _player.completedBlinds = newBlinds

  /** Setter for highestScore */
  def highestScore_=(newScore: Score): Unit = _player.highestScore = newScore

  /** Setter for totalPlays */
  def totalPlays_=(newPlays: Int): Unit = _player.totalPlays = newPlays

  /** Setter for totalDiscards */
  def totalDiscards_=(newDiscards: Int): Unit = _player.totalDiscards = newDiscards

  /** Setter for firstDealInRound */
  def firstDealInRound_=(flag: Boolean): Unit = _firstDealInRound = flag

  /**
   * Updates the current State.
   *
   * @param newState the State to transition to
   */
  def setState(newState: State): Unit = _state = newState

  /** Getter for playerHand */
  def playerHand: Hand = _player.hand

  /** Getter for playerCards */
  def playerCards: ArrayBuffer[Card] = _player.hand.cards

  /** Getter for playerJokers */
  def playerJokers: ArrayBuffer[Joker] = _player.hand.jokers

  /** Getter for selectedIndexes */
  def selectedIndexes: ArrayBuffer[Int] = _player.selectedIndexes

  /** Setter for playerHand */
  def playerHand_=(newHand: Hand): Unit = _player.hand = newHand

  /** Setter for playerCards */
  def playerCards_=(newCards: ArrayBuffer[Card]): Unit = _player.hand.cards = newCards

  /** Setter for playerJokers */
  def playerJokers_=(newJokers: ArrayBuffer[Joker]): Unit = _player.hand.jokers = newJokers

  /** Setter for selectedIndexes */
  def selectedIndexes_=(newIndexes: ArrayBuffer[Int]): Unit = _player.selectedIndexes = newIndexes

  // State transition delegates
  /** Delegates to SelectBlindState */
  def toSelectBlindState(): Unit = _state.toSelectBlindState()

  /** Delegates to DealHandState */
  def toDealHandState(): Unit = _state.toDealHandState()

  /** Delegates to SelectCardsState */
  def toSelectCardsState(): Unit = _state.toSelectCardsState()

  /** Delegates to SelectActionState */
  def toSelectActionState(): Unit = _state.toSelectActionState()

  /** Delegates to PlayCardsState */
  def toPlayCardsState(): Unit = _state.toPlayCardsState()

  /** Delegates to DiscardCardsState */
  def toDiscardCardsState(): Unit = _state.toDiscardCardsState()

  /** Delegates to GameOverState */
  def toGameOverState(): Unit = _state.toGameOverState()

  // Action delegates
  /** Delegates deal action */
  def deal(): Unit = _state.deal()

  /** Delegates play action */
  def play(): Unit = _state.play()

  /** Delegates discard action */
  def discard(): Unit = _state.discard()

  
  def update(): Unit = {
    setState(new GameOverState(this))
  }
}
