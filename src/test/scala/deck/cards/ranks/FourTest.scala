package deck.cards.ranks

import deck.cards.ranks.{Four, Rank}
import jokers.{EvenSteven, Joker}
import score.Score

class FourTest extends munit.FunSuite {
  var four: Rank = _
  var emptyScore: Score = _
  var evenSteven: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    four = new Four
    emptyScore = new Score(0, 0)
    evenSteven = new EvenSteven
  }

  test("secondaryOrder - should return None for non-Ace ranks") {
    assertEquals(four.secondaryOrder, None)
  }

  test("applyEffect - should return a modified Score with +4 mult when rank triggers EvenSteven") {
    assertEquals(four.applyEffect(emptyScore, evenSteven), new Score(0, 4))
  }
}
