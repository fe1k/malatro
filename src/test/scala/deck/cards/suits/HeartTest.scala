package deck.cards.suits

import deck.cards.suits.{Heart, Suit}
import jokers.{GreedyJoker, Joker}
import score.Score

class HeartTest extends munit.FunSuite {
  var heart: Suit = _
  var emptyScore: Score = _
  var greedyJoker: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    heart = new Heart
    emptyScore = new Score(0, 0)
    greedyJoker = new GreedyJoker
  }

  test("applyEffect - should return unmodified Score when suit doesn't trigger Joker's ability") {
    assertEquals(heart.applyEffect(emptyScore, greedyJoker), new Score(0, 0))
  }
}
