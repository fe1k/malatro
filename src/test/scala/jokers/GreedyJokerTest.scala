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

    highCardDiamond = ArrayBuffer(new Card(new Ace, new Diamond))

    pairOfDiamonds = ArrayBuffer(
      new Card(new Two, new Diamond),
      new Card(new Two, new Diamond)
    )

    flushWithDiamonds = ArrayBuffer(
      new Card(new Ace, new Diamond),
      new Card(new Three, new Diamond),
      new Card(new Five, new Diamond),
      new Card(new Seven, new Diamond),
      new Card(new Nine, new Diamond)
    )

    straightWithoutDiamonds = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Two, new Spade),
      new Card(new Three, new Club),
      new Card(new Four, new Heart),
      new Card(new Five, new Spade)
    )
  }

  /**
  test("applyEffect - High Card of diamond should add 3 to multiplier") {
    initialScore = Score(5, 1)
    result = joker.applyEffect(highCardDiamond, initialScore)
    assertEquals(result.mult, 4)
    assertEquals(result.chips, 5)
  }

  test("applyEffect - Pair of diamonds should add 6 to multiplier") {
    initialScore = Score(10, 2)
    result = joker.applyEffect(pairOfDiamonds, initialScore)
    assertEquals(result.mult, 8)
    assertEquals(result.chips, 10)
  }

  test("applyEffect - Flush of diamonds should add 15 to multiplier") {
    initialScore = Score(35, 4)
    result = joker.applyEffect(flushWithDiamonds, initialScore)
    assertEquals(result.mult, 19)
    assertEquals(result.chips, 35)
  }

  test("applyEffect - Played hand without diamonds should not modify score") {
    initialScore = Score(30, 4)
    result = joker.applyEffect(straightWithoutDiamonds, initialScore)
    assertEquals(result, initialScore)
  }
  */
}
