package controller.states

import controller.exceptions.GameOverException
import controller.{GameController, Player}
import deck.cards.Card
import deck.cards.ranks.Ace
import deck.cards.suits.Spade
import hand.exceptions.MaxPlayCountExceededException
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

  test("play - should transition to SelectBlindState when accumulated score reaches blind target") {
    controller.blindTarget = 1
    state.play()
    assert(controller.state.isInstanceOf[SelectBlindState])
  }

  test("play - should transition to GameOverState when max plays are reached without reaching target") {
    controller.blindTarget = 999999

    for (_ <- 0 until controller.playerHand.maxPlays - 1) {
      controller.selectedIndexes = ArrayBuffer(0)
      controller.playerHand.cards = ArrayBuffer(new Card(new Ace, new Spade))
      state.play()
    }

    controller.selectedIndexes = ArrayBuffer(0)
    controller.playerHand.cards = ArrayBuffer(new Card(new Ace, new Spade))
    state.play()

    assert(controller.state.isInstanceOf[GameOverState])
  }

  test("play - should transition to DealHandState when plays remain and target not reached") {
    controller.blindTarget = 999999
    state.play()
    assert(controller.state.isInstanceOf[DealHandState])
  }

  test("play - should transition to GameOverState when score is not reached and there are not any plays left") {
    controller = new GameController(42) {
      override val player: Player = new Player {
        override def play(): ArrayBuffer[Card] = {
          notifyObserver()
          throw new GameOverException("GameOver")
        }
      }
    }
    state = new PlayCardsState(controller)
    controller.player.registerObserver(controller)

    state.play()
    assert(controller.state.isInstanceOf[GameOverState])
  }

  test("play - should transition to GameOverState when max play count is exceeded") {
    controller = new GameController(42) {
      override val player: Player = new Player {
        override def play(): ArrayBuffer[Card] = throw new MaxPlayCountExceededException
      }
    }
    state = new PlayCardsState(controller)
    controller.player.registerObserver(controller)

    state.play()
    assert(controller.state.isInstanceOf[GameOverState])
  }


  test("play - should transition to SelectCardsState on unknown exception") {
    controller = new GameController(42) {
      override val player: Player = new Player {
        override def play(): ArrayBuffer[Card] = throw new RuntimeException("Unexpected")
      }
    }
    state = new PlayCardsState(controller)

    state.play()
    assert(controller.state.isInstanceOf[SelectCardsState])
  }
}