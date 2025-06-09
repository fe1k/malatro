package cards.suits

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

    test("applyEffect - should return modified Score when suit triggers Joker's ability") {
      assertEquals(diamond.applyEffect(emptyScore, greedyJoker), new Score(0, 3))
    }

    test("applyEffect - should return unmodified Score when suit doesn't trigger Joker's ability") {
      assertEquals(club.applyEffect(emptyScore, greedyJoker), new Score(0, 0))
    }
}
