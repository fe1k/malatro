package deck.cards.suits

import deck.cards.suits.{Club, Suit}
import jokers.{GreedyJoker, Joker}
import score.Score

class ClubTest extends munit.FunSuite {
  var club: Suit = _
  var emptyScore: Score = _
  var greedyJoker: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    club = new Club
    emptyScore = new Score(0, 0)
    greedyJoker = new GreedyJoker
  }

  test("applyEffect - should return unmodified Score when suit doesn't trigger Joker's ability") {
    assertEquals(club.applyEffect(emptyScore, greedyJoker), new Score(0, 0))
  }
}