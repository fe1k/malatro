package pokercombinations.checkers

import cards.Card
import cards.ranks.{Ace, Two, Three, Four, Five, Six, Seven, Eight, Nine, Ten, Jack, Queen, King}
import cards.suits.Heart
import scala.collection.mutable.ArrayBuffer
import munit.FunSuite

class StraightCheckerTest extends munit.FunSuite {
  var normalStraight: ArrayBuffer[Card] = _
  var aceLowStraight: ArrayBuffer[Card] = _
  var aceHighStraight: ArrayBuffer[Card] = _
  var nonStraight: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    normalStraight = ArrayBuffer(
      new Card(Five, Heart),
      new Card(Six, Heart),
      new Card(Seven, Heart),
      new Card(Eight, Heart),
      new Card(Nine, Heart)
    )

    aceLowStraight = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(Two, Heart),
      new Card(Three, Heart),
      new Card(Four, Heart),
      new Card(Five, Heart)
    )

    aceHighStraight = ArrayBuffer(
      new Card(Ten, Heart),
      new Card(Jack, Heart),
      new Card(Queen, Heart),
      new Card(King, Heart),
      new Card(Ace, Heart)
    )

    nonStraight = ArrayBuffer(
      new Card(Two, Heart),
      new Card(Four, Heart),
      new Card(Six, Heart),
      new Card(Eight, Heart),
      new Card(Ten, Heart)
    )
  }

  test("isStraight - should return true for normal straight") {
    assert(StraightChecker.isStraight(normalStraight))
  }

  test("isStraight - should return true for Ace-low straight") {
    assert(StraightChecker.isStraight(aceLowStraight))
  }

  test("isStraight - should return true for Ace-high straight") {
    assert(StraightChecker.isStraight(aceHighStraight))
  }

  test("isStraight - should return false for non-consecutive cards") {
    assert(!StraightChecker.isStraight(nonStraight))
  }
}
