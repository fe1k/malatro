package controller.states

import controller.GameController
import deck.Deck
import hand.Hand
import jokers.{EvenSteven, Joker}
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class DealHandStateTest extends FunSuite {
  var controller: GameController = _
  var state: State = _

  override def beforeEach(context: BeforeEach): Unit = {
    controller = new GameController(42)
    state = new DealHandState(controller)
  }

  test("toSelectCardsState - should initialize new hand") {
    state.toSelectCardsState()
    assert(controller.playerHand.isInstanceOf[Hand])
  }

  test("toSelectCardsState - should initialize new deck") {
    state.toSelectCardsState()
    assert(controller.deck.isInstanceOf[Deck])
  }

  test("toSelectCardsState - should assign jokers if firstDealInRound is true") {
    controller.firstDealInRound = true
    state.toSelectCardsState()
    assert(controller.playerJokers.nonEmpty && controller.playerJokers.size <= 2)
  }

  test("toSelectCardsState - should not assign jokers if firstDealInRound is false") {
    controller.firstDealInRound = false
    controller.playerJokers = ArrayBuffer[Joker](new EvenSteven) 
    state.toSelectCardsState()
    assertEquals(controller.playerJokers.size, 1)
  }

  test("toSelectCardsState - should set firstDealInRound to false after dealing") {
    controller.firstDealInRound = true
    state.toSelectCardsState()
    assertEquals(controller.firstDealInRound, false)
  }

  test("toSelectCardsState - should fill player hand with missing cards") {
    controller.firstDealInRound = true
    state.toSelectCardsState()
    assertEquals(controller.playerCards.size, controller.playerHand.maxCards)
  }

  test("toSelectCardsState - should transition to SelectCardsState") {
    state.toSelectCardsState()
    assert(controller.state.isInstanceOf[SelectCardsState])
  }
}
