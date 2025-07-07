  package controller

  import controller.exceptions.GameOverException
  import controller.observer.{Observer, Subject}
  import deck.cards.Card
  import hand.Hand
  import hand.exceptions.MaxPlayCountExceededException
  import jokers.Joker
  import score.{Score, ScoreCalculator}

  import scala.collection.mutable.ArrayBuffer

  class Player extends Subject {
    private val observers: ArrayBuffer[Observer] = ArrayBuffer()

    private var _hand: Hand = new Hand(ArrayBuffer[Card](), ArrayBuffer[Joker]())
    private var _selectedIndexes: ArrayBuffer[Int] = ArrayBuffer[Int]()
    private var _blindTarget: Int = 0
    private var _accumulatedScore: Score = new Score(0,0)

    def hand: Hand = _hand
    def selectedIndexes: ArrayBuffer[Int] = _selectedIndexes.clone()
    def blindTarget: Int = _blindTarget
    def accumulatedScore: Score = _accumulatedScore

    def hand_=(newHand: Hand): Unit = _hand = newHand
    def selectedIndexes_=(newIndexes: ArrayBuffer[Int]): Unit = _selectedIndexes = newIndexes
    def blindTarget_=(newTarget: Int): Unit = _blindTarget = newTarget
    def accumulatedScore_=(newScore: Score):  Unit = _accumulatedScore = newScore

    def registerObserver(observer: Observer): Unit = {
      observers += observer
    }

    def notifyObserver(): Unit = {
      observers.foreach(_.update())
    }

    def play(): ArrayBuffer[Card] = {
      val played = _hand.playCards(selectedIndexes)

      val score = ScoreCalculator.calculateScore(played, _hand.jokers)
      _accumulatedScore = _accumulatedScore.addChips(score.chips).addMult(score.mult)

      if (_accumulatedScore.result < _blindTarget && _hand.playCount >= _hand.maxPlays) {
        notifyObserver()
        throw new GameOverException("GameOver")
      }

      played
    }

    def discard(): ArrayBuffer[Card] = {
      _hand.discardCards(selectedIndexes)
    }
  }
