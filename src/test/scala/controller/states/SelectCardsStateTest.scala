package controller.states

import controller.GameController
import munit.FunSuite

class SelectCardsStateTest extends FunSuite {
  var controller: GameController = _
  var state: State = _

  override def beforeEach(context: BeforeEach): Unit = {
    controller = new GameController(42)
    state = new SelectCardsState(controller)
  }

  test("toSelectActionState - should set state to SelectActionState") {
    state.toSelectActionState()
    assert(controller.state.isInstanceOf[SelectActionState])
  }
}
