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
      Card(Ace, Heart),
      Card(Two, Diamond),
      Card(Three, Spade),
      Card(Four, Club),
      Card(Five, Heart)
    )

    nonStraightCards = ArrayBuffer(
      Card(Ace, Diamond),
      Card(Ace, Heart),
      Card(Two, Spade)
    )
  }

  test("applyEffect - should add 100 chips when played cards form straight") {
    initialScore = Score(30, 4)
    result = joker.applyEffect(straightCards, initialScore)
    assertEquals(result.getChips, 130)
    assertEquals(result.getMult, 4)
  }

  test("applyEffect - should not modify score when played cards do not form straight") {
    initialScore = Score(30, 4)
    result = joker.applyEffect(nonStraightCards, initialScore)
    assertEquals(result, initialScore)
  }
}