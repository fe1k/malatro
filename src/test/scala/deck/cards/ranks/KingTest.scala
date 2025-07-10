package deck.cards.ranks

import deck.cards.ranks.{King, Rank}
import jokers.{Joker, ScaryFace}
import score.Score

class KingTest extends munit.FunSuite {
  var king: Rank = _
  var emptyScore: Score = _
  var scaryFace: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    king = new King
    emptyScore = new Score(0, 0)
    scaryFace = new ScaryFace
  }

  test("secondaryOrder - should return None for non-Ace ranks") {
    assertEquals(king.secondaryOrder, None)
  }

  test("applyEffect - should return a modified Score with +30 chips when rank triggers ScaryFace") {
    assertEquals(king.applyEffect(emptyScore, scaryFace), new Score(30, 0))
  }

  test("label - should have special label") {
    assertEquals(king.label, "K")
  }
}
