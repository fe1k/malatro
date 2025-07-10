package score

import munit.FunSuite


class ScoreTest extends FunSuite {
  var score: Score = _
  var scoreDiffChips: Score = _
  var scoreDiffMult: Score = _
  var scoreDiff: Score = _
  var sameScore: Score = _
  var nonScoreObject: Any = _
  var minScore: Score = _
  var unitMultScore: Score = _
  var zeroChipsScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    score = new Score(127, 10)
    scoreDiffChips = new Score(0, 10)
    scoreDiffMult = new Score(127, 0)
    scoreDiff = new Score(0, 0)
    sameScore = new Score(127, 10)
    nonScoreObject = "127,10"
    minScore = new Score(0, 1)
    unitMultScore = new Score(50, 1)
    zeroChipsScore = new Score(0, 5)
  }
  
  test("equals - identical scores should be equal") {
    assertEquals(score, sameScore)
  }

  test("equals - different chips should make scores unequal") {
    assertNotEquals(score, scoreDiffChips)
  }

  test("equals - different mult should make scores unequal") {
    assertNotEquals(score, scoreDiffMult)
  }

  test("equals - completely different scores should be unequal") {
    assertNotEquals(score, scoreDiff)
  }

  test("equals - should return false when comparing with non-Score object") {
    assertNotEquals(score, nonScoreObject)
  }

  test("toString - should return formatted string") {
    assertEquals(score.toString, "127 chips x 10 mult = 1270")
  }

  test("chips - should return the correct chip amount as Int type") {
    assertEquals(score.chips, 127)
  }

  test("mult - should return the correct mult amount as Int type") {
    assertEquals(score.mult, 10)
  }

  test("result - should return the result of chips*mult as Int type") {
    assertEquals(score.result, 1270)
  }

  test("result - should handle multiplication by 1 correctly") {
    assertEquals(unitMultScore.result, 50)
  }

  test("result - should handle zero chips correctly") {
    assertEquals(zeroChipsScore.result, 0)
  }

  test("addChips - should return a new Score with added chips correctly") {
    assertEquals(zeroChipsScore.addChips(127), new Score(127, 5))
  }

  test("addMult - should return a new Score with added mult correctly") {
    assertEquals(zeroChipsScore.addMult(10), new Score(0, 15))
  }
}