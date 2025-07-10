package deck.cards.ranks

import deck.cards.ranks.{Jack, Rank}
import jokers.{Joker, ScaryFace}
import score.Score

class JackTest extends munit.FunSuite {
  var jack: Rank = _
  var emptyScore: Score = _
  var scaryFace: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    jack = new Jack
    emptyScore = new Score(0, 0)
    scaryFace = new ScaryFace
  }

  test("secondaryOrder - should return None for non-Ace ranks") {
    assertEquals(jack.secondaryOrder, None)
  }

  test("applyEffect - should return a modified Score with +30 chips when rank triggers ScaryFace") {
    assertEquals(jack.applyEffect(emptyScore, scaryFace), new Score(30, 0))
  }

  test("label - should have special label") {
    assertEquals(jack.label, "J")
  }
}