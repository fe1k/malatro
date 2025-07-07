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

  test("playCards - should set state to PlayCardsState") {
    state.play()
    assert(controller.state.isInstanceOf[PlayCardsState])
  }

  test("discardCards - should set state to DiscardCardsState") {
    state.discard()
    assert(controller.state.isInstanceOf[DiscardCardsState])
  }
}
