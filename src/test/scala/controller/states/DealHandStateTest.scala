package controller.states

import controller.GameController
import deck.Deck
import deck.cards.Card
import deck.cards.ranks.Ace
import deck.cards.suits.Spade
import hand.Hand
import hand.exceptions.{MaxCardsExceededException, MaxJokersExceededException}
import jokers.{DeviousJoker, EvenSteven, Joker}
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class DealHandStateTest extends FunSuite {
  var controller: GameController = _
  var state: State = _

  override def beforeEach(context: BeforeEach): Unit = {
    controller = new GameController(42)
    state = new DealHandState(controller)
  }

  test("toSelectCardsState - should transition to SelectCardsState") {
    state.toSelectCardsState()
    assert(controller.state.isInstanceOf[SelectCardsState])
  }

  test("deal - should initialize new hand") {
    state.deal()
    assert(controller.playerHand.isInstanceOf[Hand])
  }

  test("deal - should initialize new deck") {
    state.deal()
    assert(controller.deck.isInstanceOf[Deck])
  }

  test("deal - should assign jokers if firstDealInRound is true") {
    controller.firstDealInRound = true
    state.deal()
    assert(controller.playerJokers.nonEmpty && controller.playerJokers.size <= 2)
  }

  test("deal - should not assign jokers if firstDealInRound is false") {
    controller.firstDealInRound = false
    controller.playerJokers = ArrayBuffer[Joker](new EvenSteven) 
    state.deal()
    assertEquals(controller.playerJokers.size, 1)
  }

  test("deal - should set firstDealInRound to false after dealing") {
    controller.firstDealInRound = true
    state.deal()
    assertEquals(controller.firstDealInRound, false)
  }

  test("deal - should fill player hand with missing cards") {
    controller.firstDealInRound = true
    state.deal()
    assertEquals(controller.playerCards.size, controller.playerHand.maxCards)
  }

  test("deal - should handle MaxJokersExceededException and reset state") {
    var handAssigned = false

    val faultyHand = new Hand(ArrayBuffer(), ArrayBuffer()) {
      override def addJoker(j: Joker): Unit = {
        if (handAssigned) throw new MaxJokersExceededException
      }
    }

    controller = new GameController(42) {
      override def playerHand_=(newHand: Hand): Unit = {
        handAssigned = true
        super.playerHand_=(faultyHand)
      }

      override def playerHand: Hand = faultyHand
    }

    state = new DealHandState(controller)
    controller.firstDealInRound = true
    state.deal()

    assert(controller.state.isInstanceOf[DealHandState])
    assert(controller.firstDealInRound)
    assert(controller.playerCards.isEmpty)
    assert(controller.playerJokers.isEmpty)
  }

  test("deal - should handle MaxCardsExceededException and reset cards") {
    val faultyHand = new Hand(ArrayBuffer(), ArrayBuffer()) {
      override def addCard(c: Card): Unit = throw new MaxCardsExceededException
    }

    controller = new GameController(42) {
      override def playerHand: Hand = faultyHand
    }

    state = new DealHandState(controller)
    controller.firstDealInRound = false
    state.deal()

    assert(controller.state.isInstanceOf[DealHandState])
    assert(controller.playerCards.isEmpty)
  }
}
