package controller

import controller.exceptions.GameOverException
import controller.states.GameOverState
import deck.cards.Card
import deck.cards.ranks.Ace
import deck.cards.suits.Spade
import hand.Hand
import jokers.Joker
import munit.FunSuite
import score.Score

import scala.collection.mutable.ArrayBuffer

class PlayerTest extends FunSuite {
  var player: Player = _


  override def beforeEach(context: BeforeEach): Unit = {
    player = new Player()
  }

  test("hand - should get and set hand correctly") {
    val newHand = new Hand(ArrayBuffer(new Card(new Ace, new Spade)), ArrayBuffer[Joker]())
    player.hand = newHand
    assertEquals(player.hand, newHand)
  }

  test("selectedIndexes - should get and set selected indexes correctly") {
    val indexes = ArrayBuffer(1, 2, 3)
    player.selectedIndexes = indexes
    assertEquals(player.selectedIndexes, indexes)
  }

  test("selectedIndexes - getter should return clone") {
    val indexes = ArrayBuffer(0)
    player.selectedIndexes = indexes
    val result = player.selectedIndexes
    result += 99
    assertNotEquals(player.selectedIndexes, result)
  }

  test("blindTarget - should get and set blindTarget correctly") {
    val newTarget = 7
    player.blindTarget = newTarget
    assertEquals(player.blindTarget, newTarget)
  }

  test("accumulatedScore - should get and set accumulatedScore correctly") {
    val newScore = 20
    player.accumulatedScore = newScore
    assertEquals(player.accumulatedScore, newScore)
  }

  test("completedBlinds - should get and set completedBlinds correctly") {
    val newBlinds = 3
    player.completedBlinds = newBlinds
    assertEquals(player.completedBlinds, newBlinds)
  }

  test("highestScore - should get and set highestScore correctly") {
    val newScore = new Score(50, 1)
    player.highestScore = newScore
    assertEquals(player.highestScore, newScore)
  }

  test("totalPlays - should get and set totalPlays correctly") {
    val newPlays = 4
    player.totalPlays = newPlays
    assertEquals(player.totalPlays, newPlays)
  }

  test("totalDiscards - should get and set totalDiscards correctly") {
    val newDiscards = 2
    player.totalDiscards = newDiscards
    assertEquals(player.totalDiscards, newDiscards)
  }

  test("registerObserver and notifyObserver - should notify registered observers") {
    val observer = new GameController(42)

    player.registerObserver(observer)
    player.notifyObserver()

    assert(observer.state.isInstanceOf[GameOverState])
  }

  test("play - should update accumulated score and return played cards") {
    val card = new Card(new Ace, new Spade)
    val hand = new Hand(ArrayBuffer(card), ArrayBuffer())
    player.hand = hand
    player.selectedIndexes = ArrayBuffer(0)
    player.blindTarget = 9999
    val played = player.play()

    assertEquals(played.size, 1)
    assert(played.contains(card))
    assert(player.accumulatedScore > 0)
  }

  test("play - should increment totalPlays") {
    val card = new Card(new Ace, new Spade)
    player.hand = new Hand(ArrayBuffer(card), ArrayBuffer())
    player.selectedIndexes = ArrayBuffer(0)
    player.blindTarget = 0
    val beforePlays = player.totalPlays
    player.play()
    assertEquals(player.totalPlays, beforePlays + 1)
  }

  test("play - should throw GameOverException and notify observer when score is not reached after max plays") {
    val controller = new GameController(42)
    player.registerObserver(controller)

    val card = new Card(new Ace, new Spade)
    val hand = new Hand(ArrayBuffer(card), ArrayBuffer())
    player.hand = hand
    player.blindTarget = 9999
    player.selectedIndexes = ArrayBuffer(0)

    for (_ <- 1 to 2) {
      player.hand.cards = ArrayBuffer(card)
      player.play()
    }

    player.hand.cards = ArrayBuffer(card)

    intercept[GameOverException] {
      player.play()
    }
    assert(controller.state.isInstanceOf[GameOverState])
  }

  test("discard - should discard selected cards from hand") {
    val card = new Card(new Ace, new Spade)
    val hand = new Hand(ArrayBuffer(card), ArrayBuffer())
    player.hand = hand
    player.selectedIndexes = ArrayBuffer(0)

    val discarded = player.discard()
    assertEquals(discarded.size, 1)
    assert(discarded.head == card)
  }

  test("discard - should increment totalDiscards") {
    val card = new Card(new Ace, new Spade)
    player.hand = new Hand(ArrayBuffer(card), ArrayBuffer())
    player.selectedIndexes = ArrayBuffer(0)
    val beforeDiscards = player.totalDiscards
    player.discard()
    assertEquals(player.totalDiscards, beforeDiscards + 1)
  }
}
