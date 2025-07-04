package deck.cards.ranks

import deck.cards.ranks.{Nine, Rank}
import jokers.{EvenSteven, Joker}
import score.Score

class NineTest extends munit.FunSuite {
  var nine: Rank = _
  var emptyScore: Score = _
  var evenSteven: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    nine = new Nine
    emptyScore = new Score(0, 0)
    evenSteven = new EvenSteven
  }

  test("secondaryOrder - should return None for non-Ace ranks") {
    assertEquals(nine.secondaryOrder, None)
  }

  test("applyEffect - should return an unmodified Score for odd rank with EvenSteven") {
    assertEquals(nine.applyEffect(emptyScore, evenSteven), new Score(0, 0))
  }
}
