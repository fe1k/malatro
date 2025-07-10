  package controller

  import controller.exceptions.GameOverException
  import controller.observer.{Observer, Subject}
  import deck.cards.Card
  import hand.Hand
  import jokers.Joker
  import score.{Score, ScoreCalculator}

  import scala.collection.mutable.ArrayBuffer

  class Player extends Subject {
    
    /** Registered observers to notify on Game Over. */
    private val observers: ArrayBuffer[Observer] = ArrayBuffer()

    /** The player's current hand of cards and jokers. */
    private var _hand: Hand = new Hand(ArrayBuffer[Card](), ArrayBuffer[Joker]())

    /** Indexes of cards currently selected by the player. */
    private var _selectedIndexes: ArrayBuffer[Int] = ArrayBuffer[Int]()

    /** Target blind value the player must reach to avoid game over. */
    private var _blindTarget: Int = 0

    /** Total accumulated score across plays. */
    private var _accumulatedScore: Int = 0

    /** Count of blinds successfully completed by the player in the game. */
    private var _completedBlinds: Int = 0

    /** Highest single-hand Score achieved by the player in the game. */
    private var _highestScore: Score = new Score(0, 0)

    /** Total number of play actions performed in the game. */
    private var _totalPlays: Int = 0

    /** Total number of discard actions performed in the game. */
    private var _totalDiscards: Int = 0

    /** Getter for hand */
    def hand: Hand = _hand

    /** Getter for selectedIndexes (returns a clone) */
    def selectedIndexes: ArrayBuffer[Int] = _selectedIndexes.clone()

    /** Getter for blindTarget */
    def blindTarget: Int = _blindTarget

    /** Getter for accumulatedScore */
    def accumulatedScore: Int = _accumulatedScore

    /** Getter for completedBlinds */
    def completedBlinds: Int = _completedBlinds

    /** Getter for highestScore */
    def highestScore: Score = _highestScore

    /** Getter for totalPlays */
    def totalPlays: Int = _totalPlays

    /** Getter for totalDiscards */
    def totalDiscards: Int = _totalDiscards

    /** Setter for hand */
    def hand_=(newHand: Hand): Unit = _hand = newHand

    /** Setter for selectedIndexes */
    def selectedIndexes_=(newIndexes: ArrayBuffer[Int]): Unit = _selectedIndexes = newIndexes

    /** Setter for blindTarget */
    def blindTarget_=(newTarget: Int): Unit = _blindTarget = newTarget

    /** Setter for accumulatedScore */
    def accumulatedScore_=(newScore: Int): Unit = _accumulatedScore = newScore

    /** Setter for completedBlinds */
    def completedBlinds_=(newBlinds: Int): Unit = _completedBlinds = newBlinds

    /** Setter for highestScore */
    def highestScore_=(newScore: Score): Unit = _highestScore = newScore

    /** Setter for totalPlays */
    def totalPlays_=(newPlays: Int): Unit = _totalPlays = newPlays

    /** Setter for totalDiscards */
    def totalDiscards_=(newDiscards: Int): Unit = _totalDiscards = newDiscards

    def registerObserver(observer: Observer): Unit = {
      observers += observer
    }

    def notifyObserver(): Unit = {
      observers.foreach(_.update())
    }

    /** Plays the cards at the currently selected indexes.
     * Increments play count, calculates and accumulates score,
     * updates highest score if exceeded, and may trigger game over.
     *
     * @return an ArrayBuffer of the cards that were played
     * @throws GameOverException if the blind target is not reached after maximum plays
     */
    def play(): ArrayBuffer[Card] = {
      _totalPlays += 1
      val played = _hand.playCards(selectedIndexes)

      val score = ScoreCalculator.calculateScore(played, _hand.jokers)
      val result = score.result
      if (result > _highestScore.result) {
        _highestScore = score
      }
      _accumulatedScore += result

      if (_accumulatedScore < _blindTarget && _hand.playCount >= _hand.maxPlays) {
        notifyObserver()
        throw new GameOverException("GameOver")
      }

      played
    }

    /** Discards the cards at the currently selected indexes.
     * Increments the discard count.
     *
     * @return an ArrayBuffer of the cards that were discarded
     */
    def discard(): ArrayBuffer[Card] = {
      _totalDiscards += 1
      _hand.discardCards(selectedIndexes)
    }
  }
