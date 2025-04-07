package score

import score.Score

class ScoreTest extends munit.FunSuite {
  var score: Score = _
  var scoreDiffChips: Score = _
  var scoreDiffMult: Score = _
  var scoreDiff: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    score = new Score(127, 10)
    scoreDiffChips = new Score(0, 10)
    scoreDiffMult = new Score(127, 0)
    scoreDiff = new Score(0,0)
  }

  test("equals - identical scores should be equal"){
    assertEquals(score, new Score(127, 10))
  }

  test("equals - different chips should make scores unequal"){
    assertNotEquals(score, scoreDiffChips)
  }

  test("equals - different mult should make scores unequal"){
    assertNotEquals(score, scoreDiffMult)
  }

  test("equals - completely different scores should be unequal"){
    assertNotEquals(score, scoreDiff)
  }

  test("getChips - should return the correct chip amount as Int type"){
    assertEquals(score.getChips, 127)
  }

  test("getMult - should return the correct mult amount as Int type"){
    assertEquals(score.getMult, 10)
  }

  test("getTotal - should return the result of chips*mult as Int type"){
    assertEquals(score.getResult, 1270)
  }
}
