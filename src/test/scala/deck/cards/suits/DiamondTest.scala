package deck.cards.suits

import deck.cards.suits.{Diamond, Suit}
import jokers.{GreedyJoker, Joker}
import score.Score

class DiamondTest extends munit.FunSuite {
  var diamond: Suit = _
  var emptyScore: Score = _
  var greedyJoker: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    diamond = new Diamond
    emptyScore = new Score(0, 0)
    greedyJoker = new GreedyJoker
  }

  test("applyEffect - should return a modified Score with +3 mult when suit triggers GreedyJoker") {
    assertEquals(diamond.applyEffect(emptyScore, greedyJoker), new Score(0, 3))
  }
}
