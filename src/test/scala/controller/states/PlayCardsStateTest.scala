package controller.states

import controller.GameController
import deck.cards.Card
import deck.cards.ranks.Ace
import deck.cards.suits.Spade
import jokers.EvenSteven
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class PlayCardsStateTest extends FunSuite {
  var controller: GameController = _
  var state: State = _

  override def beforeEach(context: BeforeEach): Unit = {
    controller = new GameController(42)
    state = new PlayCardsState(controller)
    controller.playerHand.cards = ArrayBuffer(new Card(new Ace, new Spade))
    controller.playerJokers = ArrayBuffer(new EvenSteven)
    controller.selectedIndexes = ArrayBuffer(0)
  }

  test("drawCards - should transition to SelectBlindState when accumulated score reaches blind target") {
    controller.blindTarget = 1
    state.drawCards()
    assert(controller.state.isInstanceOf[SelectBlindState])
  }

  test("drawCards - should transition to GameOverState when max plays are reached without reaching target") {
    controller.blindTarget = 999999

    for (_ <- 0 until controller.playerHand.maxPlays - 1) {
      controller.selectedIndexes = ArrayBuffer(0)
      controller.playerHand.cards = ArrayBuffer(new Card(new Ace, new Spade))
      controller.playerHand.playCards(controller.selectedIndexes)
    }

    controller.selectedIndexes = ArrayBuffer(0)
    controller.playerHand.cards = ArrayBuffer(new Card(new Ace, new Spade))
    state.drawCards()

    assert(controller.state.isInstanceOf[GameOverState])
  }

  test("drawCards - should transition to DealHandState when plays remain and target not reached") {
    controller.blindTarget = 999999
    state.drawCards()
    assert(controller.state.isInstanceOf[DealHandState])
  }
}
