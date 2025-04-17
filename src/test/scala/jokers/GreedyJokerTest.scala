package jokers

import cards.Card
import cards.ranks._
import cards.suits._
import score.Score
import scala.collection.mutable.ArrayBuffer

class GreedyJokerTest extends munit.FunSuite {
  var joker: GreedyJoker = _
  var highCardDiamond: ArrayBuffer[Card] = _
  var pairOfDiamonds: ArrayBuffer[Card] = _
  var flushWithDiamonds: ArrayBuffer[Card] = _
  var straightWithoutDiamonds: ArrayBuffer[Card] = _
  var initialScore: Score = _
  var result: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    joker = new GreedyJoker

    highCardDiamond = ArrayBuffer(Card(Ace, Diamond))

    pairOfDiamonds = ArrayBuffer(
      Card(Two, Diamond),
      Card(Two, Diamond)
    )

    flushWithDiamonds = ArrayBuffer(
      Card(Ace, Diamond),
      Card(Three, Diamond),
      Card(Five, Diamond),
      Card(Seven, Diamond),
      Card(Nine, Diamond)
    )

    straightWithoutDiamonds = ArrayBuffer(
      Card(Ace, Heart),
      Card(Two, Spade),
      Card(Three, Club),
      Card(Four, Heart),
      Card(Five, Spade)
    )
  }

  test("applyEffect - High Card of diamond should add 3 to multiplier") {
    initialScore = Score(5, 1)
    result = joker.applyEffect(highCardDiamond, initialScore)
    assertEquals(result.getMult, 4)
    assertEquals(result.getChips, 5)
  }

  test("applyEffect - Pair of diamonds should add 6 to multiplier") {
    initialScore = Score(10, 2)
    result = joker.applyEffect(pairOfDiamonds, initialScore)
    assertEquals(result.getMult, 8)
    assertEquals(result.getChips, 10)
  }

  test("applyEffect - Flush of diamonds should add 15 to multiplier") {
    initialScore = Score(35, 4)
    result = joker.applyEffect(flushWithDiamonds, initialScore)
    assertEquals(result.getMult, 19)
    assertEquals(result.getChips, 35)
  }

  test("applyEffect - Played hand without diamonds should not modify score") {
    initialScore = Score(30, 4)
    result = joker.applyEffect(straightWithoutDiamonds, initialScore)
    assertEquals(result, initialScore)
  }
}
