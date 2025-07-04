package jokers

import deck.cards.ranks.{King, Ten}
import score.Score

class ScaryFaceTest extends munit.FunSuite {
  var scaryFace: Joker = _

  var ten: Ten = _
  var king: King = _

  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    scaryFace = new ScaryFace

    ten = new Ten
    king = new King

    emptyScore = new Score(0, 0)
  }

  test("applyEffectToRank - should return a modified Score with +30 chips when played card is a face card") {
    assertEquals(scaryFace.applyEffectToRank(king, emptyScore), new Score(30, 0))
  }

  test("applyEffectToRank - should return an unmodified Score when played card is not a face card") {
    assertEquals(scaryFace.applyEffectToRank(king, emptyScore), new Score(30, 0))
  }
}