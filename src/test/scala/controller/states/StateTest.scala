package controller.states

import controller.GameController
import controller.states.exceptions.{InvalidActionException, InvalidTransitionException}
import munit.FunSuite

class StateTest extends FunSuite {
  
  class DummyState(controller: GameController) extends AbstractGameState(controller)
  
  var controller: GameController = _
  var dummyState: State = _

  override def beforeEach(context: BeforeEach): Unit = {
    controller = new GameController(42)
    dummyState = new DummyState(controller)
  }

  test("toSelectBlindState - should throw InvalidTransitionException") {
    intercept[InvalidTransitionException] {
      dummyState.toSelectBlindState()
    }
  }

  test("toDealHandState - should throw InvalidTransitionException") {
    intercept[InvalidTransitionException] {
      dummyState.toDealHandState()
    }
  }

  test("toSelectCardsState - should throw InvalidTransitionException") {
    intercept[InvalidTransitionException] {
      dummyState.toSelectCardsState()
    }
  }

  test("toSelectActionState - should throw InvalidTransitionException") {
    intercept[InvalidTransitionException] {
      dummyState.toSelectActionState()
    }
  }

  test("toPlayCardsState - should throw InvalidTransitionException") {
    intercept[InvalidTransitionException] {
      dummyState.toPlayCardsState()
    }
  }

  test("toDiscardCardsState - should throw InvalidTransitionException") {
    intercept[InvalidTransitionException] {
      dummyState.toDiscardCardsState()
    }
  }

  test("toGameOverState - should throw InvalidTransitionException") {
    intercept[InvalidTransitionException] {
      dummyState.toGameOverState()
    }
  }

  test("playCards - should throw InvalidActionException") {
    intercept[InvalidActionException] {
      dummyState.playCards()
    }
  }

  test("discardCards - should throw InvalidActionException") {
    intercept[InvalidActionException] {
      dummyState.discardCards()
    }
  }

  test("drawCards - should throw InvalidActionException") {
    intercept[InvalidActionException] {
      dummyState.drawCards()
    }
  }
}


