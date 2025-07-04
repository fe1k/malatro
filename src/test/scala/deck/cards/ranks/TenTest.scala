package deck.cards.ranks

import deck.cards.ranks.{Rank, Ten}
import jokers.{EvenSteven, Joker}
import score.Score

class TenTest extends munit.FunSuite {
  var ten: Rank = _
  var emptyScore: Score = _
  var evenSteven: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    ten = new Ten
    emptyScore = new Score(0, 0)
    evenSteven = new EvenSteven
  }

  test("secondaryOrder - should return None for non-Ace ranks") {
    assertEquals(ten.secondaryOrder, None)
  }

  test("applyEffect - should return a modified Score with +4 mult when rank triggers EvenSteven") {
    assertEquals(ten.applyEffect(emptyScore, evenSteven), new Score(0, 4))
  }
}
