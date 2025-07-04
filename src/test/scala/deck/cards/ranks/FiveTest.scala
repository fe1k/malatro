package deck.cards.ranks

import deck.cards.ranks.{Five, Rank}
import jokers.{EvenSteven, Joker}
import score.Score

class FiveTest extends munit.FunSuite {
  var five: Rank = _
  var emptyScore: Score = _
  var evenSteven: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    five = new Five
    emptyScore = new Score(0, 0)
    evenSteven = new EvenSteven
  }

  test("secondaryOrder - should return None for non-Ace ranks") {
    assertEquals(five.secondaryOrder, None)
  }

  test("applyEffect - should return an unmodified Score for odd rank with EvenSteven") {
    assertEquals(five.applyEffect(emptyScore, evenSteven), new Score(0, 0))
  }
}
