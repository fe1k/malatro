package pokercombinations.checkers

import cards.Card
import cards.ranks.{Two, Three, Five, Seven, Nine}
import cards.suits.{Heart, Diamond, Spade, Club}
import scala.collection.mutable.ArrayBuffer
import munit.FunSuite

class FlushCheckerTest extends munit.FunSuite {
  var flushHand: ArrayBuffer[Card] = _
  var mixedHand: ArrayBuffer[Card] = _
  var fourOfSuitHand: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    flushHand = ArrayBuffer(
      new Card(Two, Heart),
      new Card(Five, Heart),
      new Card(Seven, Heart),
      new Card(Nine, Heart),
      new Card(Three, Heart)
    )

    mixedHand = ArrayBuffer(
      new Card(Two, Heart),
      new Card(Five, Diamond),
      new Card(Seven, Heart),
      new Card(Nine, Club),
      new Card(Three, Heart)
    )

    fourOfSuitHand = ArrayBuffer(
      new Card(Two, Heart),
      new Card(Five, Heart),
      new Card(Seven, Heart),
      new Card(Nine, Heart),
      new Card(Three, Diamond)
    )
  }

  test("isFlush - should return true for 5 cards of same suit") {
    assert(FlushChecker.isFlush(flushHand))
  }

  test("isFlush - should return false for mixed suits") {
    assert(!FlushChecker.isFlush(mixedHand))
  }

  test("isFlush - should return false for 4 or less cards of same suit") {
    assert(!FlushChecker.isFlush(fourOfSuitHand))
  }
}