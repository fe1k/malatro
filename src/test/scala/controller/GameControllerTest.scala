package controller

import controller.states.exceptions.{InvalidActionException, InvalidTransitionException}
import controller.states.{DealHandState, GameOverState, SelectBlindState}
import deck.Deck
import deck.cards.Card
import deck.cards.ranks.Ace
import deck.cards.suits.Spade
import hand.Hand
import jokers.Joker
import munit.FunSuite
import score.Score

import scala.collection.mutable.ArrayBuffer

class GameControllerTest extends FunSuite {
  var controller: GameController = _

  override def beforeEach(context: BeforeEach): Unit = {
    controller = new GameController(42)
  }

  test("player - should return Player instance") {
    assert(controller.player.isInstanceOf[Player])
  }

  test("seed - should return seeded Random instance") {
    assert(controller.seed.isInstanceOf[scala.util.Random])
  }

  test("deck - should return current deck and update correctly") {
    val newDeck = new Deck(controller.seed)
    controller.deck = newDeck
    assertEquals(controller.deck, newDeck)
  }

  test("blindTarget - should get and set blindTarget correctly") {
    controller.blindTarget = 1234
    assertEquals(controller.blindTarget, 1234)
  }

  test("accumulatedScore - should get and set accumulatedScore correctly") {
    val newScore = new Score(100, 2)
    controller.accumulatedScore = newScore.result
    assertEquals(controller.accumulatedScore, newScore.result)
  }

  test("completedBlinds - should get and set completedBlinds correctly") {
    val newBlinds = 5
    controller.completedBlinds = newBlinds
    assertEquals(controller.completedBlinds, newBlinds)
  }

  test("highestScore - should get and set highestScore correctly") {
    val newScore = new Score(150, 2)
    controller.highestScore = newScore
    assertEquals(controller.highestScore, newScore)
  }

  test("totalPlays - should get and set totalPlays correctly") {
    val newPlays = 12
    controller.totalPlays = newPlays
    assertEquals(controller.totalPlays, newPlays)
  }

  test("totalDiscards - should get and set totalDiscards correctly") {
    val newDiscards = 4
    controller.totalDiscards = newDiscards
    assertEquals(controller.totalDiscards, newDiscards)
  }

  test("firstDealInRound - should get and set correctly") {
    controller.firstDealInRound = false
    assertEquals(controller.firstDealInRound, false)
  }

  test("jokerPool - should return cloned joker pool") {
    val pool1 = controller.jokerPool
    val pool2 = controller.jokerPool
    assertEquals(pool1, pool2)
  }

  test("playerHand - should get and set player's hand") {
    val newHand = new Hand(ArrayBuffer[Card](), ArrayBuffer[Joker]())
    controller.playerHand = newHand
    assertEquals(controller.playerHand, newHand)
    assertEquals(controller.playerHand, controller.player.hand)
  }

  test("playerCards - should get and set player's cards") {
    val newCards = ArrayBuffer(new Card(new Ace, new Spade))
    controller.playerCards = newCards
    assertEquals(controller.playerCards, newCards)
    assertEquals(controller.playerCards, controller.player.hand.cards)
  }

  test("playerJokers - should get and set player's jokers") {
    val newJokers = ArrayBuffer[Joker]()
    controller.playerJokers = newJokers
    assertEquals(controller.playerJokers, newJokers)
    assertEquals(controller.playerJokers, controller.player.hand.jokers)
  }

  test("selectedIndexes - should get and set selected indexes") {
    val indexes = ArrayBuffer(0, 1, 2)
    controller.selectedIndexes = indexes
    assertEquals(controller.selectedIndexes, indexes)
    assertEquals(controller.selectedIndexes, controller.player.selectedIndexes)
  }

  test("state - should initialize with SelectBlindState") {
    assert(controller.state.isInstanceOf[SelectBlindState])
  }

  test("setState - should update current state") {
    controller.setState(new DealHandState(controller))
    assert(controller.state.isInstanceOf[DealHandState])
  }

  test("toSelectBlindState - should delegate to current state") {
    intercept[InvalidTransitionException] {
      controller.toSelectBlindState()
    }
  }

  test("toDealHandState - should delegate to current state") {
    controller.toDealHandState()
    assert(controller.state.isInstanceOf[DealHandState])
  }

  test("toSelectCardsState - should delegate to current state") {
    intercept[InvalidTransitionException] {
      controller.toSelectCardsState()
    }
  }

  test("toSelectActionState - should delegate to current state") {
    intercept[InvalidTransitionException] {
      controller.toSelectActionState()
    }
  }

  test("toPlayCardsState - should delegate to current state") {
    intercept[InvalidTransitionException] {
      controller.toPlayCardsState()
    }
  }

  test("toDiscardCardsState - should delegate to current state") {
    intercept[InvalidTransitionException] {
      controller.toDiscardCardsState()
    }
  }

  test("toGameOverState - should delegate to current state") {
    intercept[InvalidTransitionException] {
      controller.toGameOverState()
    }
  }

  test("play - should delegate to current state") {
    intercept[InvalidActionException] {
      controller.play()
    }
  }

  test("discard - should delegate to current state") {
    intercept[InvalidActionException] {
      controller.discard()
    }
  }

  test("deal - should delegate to current state") {
    intercept[InvalidActionException] {
      controller.deal()
    }
  }

  test("update - should transition to GameOverState") {
    controller.update()
    assert(controller.state.isInstanceOf[GameOverState])
  }
}
