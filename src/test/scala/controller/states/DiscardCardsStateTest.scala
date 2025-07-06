package controller.states

import controller.GameController
import deck.cards.Card
import deck.cards.ranks.Ace
import deck.cards.suits.Spade
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class DiscardCardsStateTest extends FunSuite {
  var controller: GameController = _
  var state: State = _

  override def beforeEach(context: BeforeEach): Unit = {
    controller = new GameController(42)
    state = new DiscardCardsState(controller)
    controller.playerHand.cards = ArrayBuffer(new Card(new Ace, new Spade))
    controller.selectedIndexes = ArrayBuffer(0)
  }

  test("drawCards - should transition to DealHandState when discards remain") {
    state.drawCards()
    assert(controller.state.isInstanceOf[DealHandState])
  }

  test("drawCards - should transition to SelectActionState when max discards reached") {
    for (_ <- 0 until controller.playerHand.maxDiscards) {
      controller.selectedIndexes = ArrayBuffer(0)
      controller.playerHand.cards = ArrayBuffer(new Card(new Ace, new Spade))
      controller.playerHand.discardCards(controller.selectedIndexes)
    }
    
    controller.selectedIndexes = ArrayBuffer(0)
    controller.playerHand.cards = ArrayBuffer(new Card(new Ace, new Spade))
    state.drawCards()
    assert(controller.state.isInstanceOf[SelectActionState])
  }
}
