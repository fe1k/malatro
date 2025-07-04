package deck.cards.ranks

import deck.cards.ranks.{Rank, Seven}
import jokers.{EvenSteven, Joker}
import score.Score

class SevenTest extends munit.FunSuite {
  var seven: Rank = _
  var emptyScore: Score = _
  var evenSteven: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    seven = new Seven
    emptyScore = new Score(0, 0)
    evenSteven = new EvenSteven
  }

  test("secondaryOrder - should return None for non-Ace ranks") {
    assertEquals(seven.secondaryOrder, None)
  }

  test("applyEffect - should return an unmodified Score for odd rank with EvenSteven") {
    assertEquals(seven.applyEffect(emptyScore, evenSteven), new Score(0, 0))
  }
}