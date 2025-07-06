package controller.states

import controller.GameController
import munit.FunSuite


class SelectBlindStateTest extends FunSuite {
  var controller: GameController = _
  var state: State = _

  override def beforeEach(context: BeforeEach): Unit = {
    controller = new GameController(42)
    state = new SelectBlindState(controller)
  }

  test("toDealHandState - should assign blindTarget within expected range and set new state") {
    state.toDealHandState()
    assert(controller.blindTarget >= 1120 && controller.blindTarget < 3360)
  }

  test("toDealHandState - should set new state to DealHandState") {
    state.toDealHandState()
    assert(controller.state.isInstanceOf[DealHandState])
  }
}
