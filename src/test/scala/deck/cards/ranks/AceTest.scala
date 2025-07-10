package deck.cards.ranks

import deck.cards.ranks.{Ace, Rank}
import jokers.{EvenSteven, Joker}
import score.Score

class AceTest extends munit.FunSuite {
  var ace: Rank = _
  var emptyScore: Score = _
  var evenSteven: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    ace = new Ace
    emptyScore = new Score(0,0)
    evenSteven = new EvenSteven
  }

  test("secondaryRank - should return Some(14) for Ace rank") {
    assertEquals(ace.secondaryOrder, Some(14))
  }

  test("applyEffect - should return an unmodified Score when rank doesn't trigger Joker's ability") {
    assertEquals(ace.applyEffect(emptyScore, evenSteven), new Score(0, 0))
  }

  test("label - should have special label") {
    assertEquals(ace.label, "A")
  }
}
