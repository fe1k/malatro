package deck.cards.ranks

import deck.cards.ranks.{Rank, Six}
import jokers.{EvenSteven, Joker}
import score.Score

class SixTest extends munit.FunSuite {
  var six: Rank = _
  var emptyScore: Score = _
  var evenSteven: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    six = new Six
    emptyScore = new Score(0, 0)
    evenSteven = new EvenSteven
  }

  test("secondaryOrder - should return None for non-Ace ranks") {
    assertEquals(six.secondaryOrder, None)
  }

  test("applyEffect - should return a modified Score with +4 mult when rank triggers EvenSteven") {
    assertEquals(six.applyEffect(emptyScore, evenSteven), new Score(0, 4))
  }
}