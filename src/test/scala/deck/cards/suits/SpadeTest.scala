package deck.cards.suits

import deck.cards.suits.{Spade, Suit}
import jokers.{GreedyJoker, Joker}
import score.Score

class SpadeTest extends munit.FunSuite {
  var spade: Suit = _
  var emptyScore: Score = _
  var greedyJoker: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    spade = new Spade
    emptyScore = new Score(0, 0)
    greedyJoker = new GreedyJoker
  }

  test("applyEffect - should return unmodified Score when suit doesn't trigger Joker's ability") {
    assertEquals(spade.applyEffect(emptyScore, greedyJoker), new Score(0, 0))
  }
}
