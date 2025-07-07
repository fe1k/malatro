package controller

import controller.exceptions.GameOverException
import controller.states.GameOverState
import deck.cards.Card
import deck.cards.ranks.Ace
import deck.cards.suits.Spade
import hand.Hand
import jokers.Joker
import munit.FunSuite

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
    assert(player.accumulatedScore.result > 0)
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
}
