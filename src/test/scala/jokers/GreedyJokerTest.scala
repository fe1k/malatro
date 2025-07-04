package jokers

import deck.cards.suits.{Club, Diamond}
import score.Score

class GreedyJokerTest extends munit.FunSuite {
  var greedyJoker: Joker = _
  
  var club: Club = _
  var diamond: Diamond = _
  
  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    greedyJoker = new GreedyJoker
    
    club = new Club
    diamond = new Diamond
    
    emptyScore = new Score(0, 0)
  }
  
  test("applyEffectToSuit - should return a modified Score with +3 mult when played card is a diamond") {
    assertEquals(greedyJoker.applyEffectToSuit(diamond, emptyScore), new Score(0, 3))
  }

  test("applyEffectToSuit - should return an unmodified Score when played card is not a diamond") {
    assertEquals(greedyJoker.applyEffectToSuit(club, emptyScore), new Score(0, 0))
  }
}
