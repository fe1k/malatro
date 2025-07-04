package jokers

import deck.cards.ranks.{Ace, Two}
import score.Score

class EvenStevenTest extends munit.FunSuite {
  var evenSteven: Joker = _

  var ace: Ace = _
  var two: Two = _

  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    evenSteven = new EvenSteven

    ace = new Ace
    two = new Two

    emptyScore = new Score(0, 0)
  }

  test("applyEffectToRank - should return a modified Score with +4 mult when played card is even") {
    assertEquals(evenSteven.applyEffectToRank(two, emptyScore), new Score(0, 4))
  }

  test("applyEffectToRank - should return an unmodified Score when played card is not even") {
    assertEquals(evenSteven.applyEffectToRank(ace, emptyScore), new Score(0, 0))
  }
}