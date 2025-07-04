package deck.cards.ranks

import deck.cards.ranks.{Rank, Two}
import jokers.{EvenSteven, Joker}
import score.Score

class TwoTest extends munit.FunSuite {
  var two: Rank = _
  var emptyScore: Score = _
  var evenSteven: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    two = new Two
    emptyScore = new Score(0, 0)
    evenSteven = new EvenSteven
  }

  test("secondaryOrder - should return None for non-Ace ranks") {
    assertEquals(two.secondaryOrder, None)
  }

  test("applyEffect - should return a modified Score with +4 mult when rank triggers EvenSteven") {
    assertEquals(two.applyEffect(emptyScore, evenSteven), new Score(0, 4))
  }
}
