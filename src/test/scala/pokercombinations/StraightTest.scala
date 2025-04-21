package pokercombinations

import cards.Card
import cards.ranks.{Ace, Two, Three, Four, Five, Six, Seven, Eight, Nine, Ten, Jack, Queen, King}
import cards.suits.{Heart, Diamond, Spade, Club}
import scala.collection.mutable.ArrayBuffer
import munit.FunSuite

class StraightTest extends munit.FunSuite {
  var normalStraight: ArrayBuffer[Card] = _
  var aceLowStraight: ArrayBuffer[Card] = _
  var aceHighStraight: ArrayBuffer[Card] = _
  var straightFlush: ArrayBuffer[Card] = _
  var fourCardSequence: ArrayBuffer[Card] = _
  var nonConsecutive: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    normalStraight = ArrayBuffer(
      new Card(Five, Heart),
      new Card(Six, Diamond),
      new Card(Seven, Spade),
      new Card(Eight, Club),
      new Card(Nine, Heart)
    )

    aceLowStraight = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(Two, Diamond),
      new Card(Three, Spade),
      new Card(Four, Club),
      new Card(Five, Heart)
    )

    aceHighStraight = ArrayBuffer(
      new Card(Ten, Heart),
      new Card(Jack, Diamond),
      new Card(Queen, Spade),
      new Card(King, Club),
      new Card(Ace, Heart)
    )

    straightFlush = ArrayBuffer(
      new Card(Six, Diamond),
      new Card(Seven, Diamond),
      new Card(Eight, Diamond),
      new Card(Nine, Diamond),
      new Card(Ten, Diamond)
    )

    fourCardSequence = ArrayBuffer(
      new Card(Six, Heart),
      new Card(Seven, Diamond),
      new Card(Eight, Spade),
      new Card(Nine, Club),
      new Card(Jack, Heart)
    )

    nonConsecutive = ArrayBuffer(
      new Card(Two, Heart),
      new Card(Four, Diamond),
      new Card(Six, Spade),
      new Card(Eight, Club),
      new Card(Ten, Heart)
    )
  }

  test("isCombination - should detect a regular straight") {
    val combination = new Straight
    assert(combination.isCombination(normalStraight))
  }

  test("isCombination - should detect Ace-low straight (A-2-3-4-5)") {
    val combination = new Straight
    assert(combination.isCombination(aceLowStraight))
  }

  test("isCombination - should detect Ace-high straight (10-J-Q-K-A)") {
    val combination = new Straight
    assert(combination.isCombination(aceHighStraight))
  }

  test("isCombination - should accept straight flush") {
    val combination = new Straight
    assert(combination.isCombination(straightFlush))
  }

  test("isCombination - should reject four-card sequence") {
    val combination = new Straight
    assert(!combination.isCombination(fourCardSequence))
  }

  test("isCombination - should reject non-consecutive cards") {
    val combination = new Straight
    assert(!combination.isCombination(nonConsecutive))
  }
}