package deck.cards.ranks

import deck.cards.ranks.{Rank, Three}
import jokers.{EvenSteven, Joker}
import score.Score

class ThreeTest extends munit.FunSuite {
  var three: Rank = _
  var emptyScore: Score = _
  var evenSteven: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    three = new Three
    emptyScore = new Score(0, 0)
    evenSteven = new EvenSteven
  }

  test("secondaryOrder - should return None for non-Ace ranks") {
    assertEquals(three.secondaryOrder, None)
  }

  test("applyEffect - should return an unmodified Score when rank doesn't trigger Joker's ability") {
    assertEquals(three.applyEffect(emptyScore, evenSteven), new Score(0, 0))
  }
}
