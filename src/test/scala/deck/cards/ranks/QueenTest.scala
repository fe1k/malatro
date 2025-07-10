package deck.cards.ranks

import deck.cards.ranks.{Queen, Rank}
import jokers.{Joker, ScaryFace}
import score.Score

class QueenTest extends munit.FunSuite {
  var queen: Rank = _
  var emptyScore: Score = _
  var scaryFace: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    queen = new Queen
    emptyScore = new Score(0, 0)
    scaryFace = new ScaryFace
  }

  test("secondaryOrder - should return None for non-Ace ranks") {
    assertEquals(queen.secondaryOrder, None)
  }

  test("applyEffect - should return a modified Score with +30 chips when rank triggers ScaryFace") {
    assertEquals(queen.applyEffect(emptyScore, scaryFace), new Score(30, 0))
  }

  test("label - should have special label") {
    assertEquals(queen.label, "Q")
  }
}
