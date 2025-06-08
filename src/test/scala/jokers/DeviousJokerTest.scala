package jokers

import cards.Card
import cards.ranks._
import cards.suits._
import score.Score
import scala.collection.mutable.ArrayBuffer

class DeviousJokerTest extends munit.FunSuite {
  var joker: DeviousJoker = _
  var straightCards: ArrayBuffer[Card] = _
  var nonStraightCards: ArrayBuffer[Card] = _
  var initialScore: Score = _
  var result: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    joker = new DeviousJoker

    straightCards = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Two, new Diamond),
      new Card(new Three, new Spade),
      new Card(new Four, new Club),
      new Card(new Five, new Heart)
    )

    nonStraightCards = ArrayBuffer(
      new Card(new Ace, new Diamond),
      new Card(new Ace, new Heart),
      new Card(new Two, new Spade)
    )
  }
  /**

  test("applyEffect - should add 100 chips when played cards form straight") {
    initialScore = Score(30, 4)
    result = joker.applyEffect(straightCards, initialScore)
    assertEquals(result.chips, 130)
    assertEquals(result.mult, 4)
  }

  test("applyEffect - should not modify score when played cards do not form straight") {
    initialScore = Score(30, 4)
    result = joker.applyEffect(nonStraightCards, initialScore)
    assertEquals(result, initialScore)
  }
*/ 
}