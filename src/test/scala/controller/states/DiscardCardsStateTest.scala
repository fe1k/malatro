package controller.states

import controller.{GameController, Player}
import deck.cards.Card
import deck.cards.ranks.Ace
import deck.cards.suits.Spade
import hand.exceptions.TooFewCardsDiscardedException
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

  test("discard - should transition to DealHandState when discards remain") {
    state.discard()
    assert(controller.state.isInstanceOf[DealHandState])
  }

  test("discard - should transition to SelectActionState when max discards reached") {
    for (_ <- 0 until controller.playerHand.maxDiscards) {
      controller.selectedIndexes = ArrayBuffer(0)
      controller.playerHand.cards = ArrayBuffer(new Card(new Ace, new Spade))
      controller.playerHand.discardCards(controller.selectedIndexes)
    }
    
    controller.selectedIndexes = ArrayBuffer(0)
    controller.playerHand.cards = ArrayBuffer(new Card(new Ace, new Spade))
    state.discard()
    assert(controller.state.isInstanceOf[SelectActionState])
  }

  test("discard - should transition to SelectCardsState on other exceptions") {
    controller = new GameController(42) {
      override val player: Player = new Player {
        override def discard(): ArrayBuffer[Card] = throw new TooFewCardsDiscardedException
      }
    }

    state = new DiscardCardsState(controller)

    state.discard()
    assert(controller.state.isInstanceOf[SelectCardsState])
  }
}
