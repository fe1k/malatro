package controller.states

import controller.GameController
import munit.FunSuite

class SelectActionStateTest extends FunSuite {
  var controller: GameController = _
  var state: State = _

  override def beforeEach(context: BeforeEach): Unit = {
    controller = new GameController(42)
    state = new SelectActionState(controller)
  }

  test("toPlayCardsState - should set state to PlayCardsState") {
    state.toPlayCardsState()
    assert(controller.state.isInstanceOf[PlayCardsState])
  }

  test("toDiscardCardsState - should set state to DiscardCardsState") {
    state.toDiscardCardsState()
    assert(controller.state.isInstanceOf[DiscardCardsState])
  }

  test("toSelectCardsState - should set state to SelectCardsState") {
    state.toSelectCardsState()
    assert(controller.state.isInstanceOf[SelectCardsState])
  }
}
