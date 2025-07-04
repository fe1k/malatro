package deck.cards.ranks

import deck.cards.ranks.{Eight, Rank}
import jokers.{EvenSteven, Joker}
import score.Score

class EightTest extends munit.FunSuite {
  var eight: Rank = _
  var emptyScore: Score = _
  var evenSteven: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    eight = new Eight
    emptyScore = new Score(0, 0)
    evenSteven = new EvenSteven
  }

  test("secondaryOrder - should return None for non-Ace ranks") {
    assertEquals(eight.secondaryOrder, None)
  }

  test("applyEffect - should return a modified Score with +4 mult when rank triggers EvenSteven") {
    assertEquals(eight.applyEffect(emptyScore, evenSteven), new Score(0, 4))
  }
}
