package controller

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
}
