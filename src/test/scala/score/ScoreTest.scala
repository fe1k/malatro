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
}
