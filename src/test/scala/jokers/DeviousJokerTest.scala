package jokers

import pokercombinations.combinations.{Flush, PokerCombination, Straight, StraightFlush}
import score.Score

class DeviousJokerTest extends munit.FunSuite {
  var deviousJoker: DeviousJoker = _

  var straight: Straight = _
  var straightFlush: StraightFlush = _
  var flush: Flush = _

  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    deviousJoker = new DeviousJoker

    straight = new Straight
    straightFlush = new StraightFlush
    flush = new Flush

    emptyScore = new Score(0, 0)
  }

  test("applyEffectToCombination - should return a modified Score with +100 chips when played hand is Straight") {
    assertEquals(deviousJoker.applyEffectToCombination(straight, emptyScore), new Score(100, 0))
  }

  test("applyEffectToCombination - should return a modified Score with +100 chips when played hand is StraightFlush") {
    assertEquals(deviousJoker.applyEffectToCombination(straightFlush, emptyScore), new Score(100, 0))
  }

  test("applyEffectToCombination - should return an unmodified Score when combination doesn't contain a Straight") {
    assertEquals(deviousJoker.applyEffectToCombination(flush, emptyScore), new Score(0, 0))
  }
}