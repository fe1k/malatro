package deck.cards.suits

import deck.cards.suits.{Club, Diamond, Suit}
import jokers.{GreedyJoker, Joker}
import score.Score

class SuitTest extends munit.FunSuite {
  var club: Suit = _
  var diamond: Suit = _

  var greedyJoker: Joker = _

  var emptyScore: Score = _

    override def beforeEach(context: BeforeEach): Unit = {
      club = new Club
      diamond = new Diamond

      greedyJoker = new GreedyJoker

      emptyScore = new Score(0, 0)
    }

    test("name - should return suit's name as String") {
      assertEquals(club.name, "Club")
    }

    test("equals - suits with same names should be equal") {
      assertEquals(club, new Club)
    }

    test("equals - suits with different names should be unequal") {
      assertNotEquals(club, diamond)
    }

    test("equals - should return false when comparing with null") {
    assertNotEquals(club, null)
    }
}
