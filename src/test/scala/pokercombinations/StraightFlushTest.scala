package pokercombinations

import cards.Card
import cards.ranks.{Five, Six, Seven, Eight, Nine, Ten, Jack, Queen, King, Ace, Two, Three, Four}
import cards.suits.{Heart, Diamond, Spade, Club}
import scala.collection.mutable.ArrayBuffer
import munit.FunSuite

class StraightFlushTest extends munit.FunSuite {
  var royalFlush: ArrayBuffer[Card] = _
  var straightFlush: ArrayBuffer[Card] = _
  var lowStraightFlush: ArrayBuffer[Card] = _
  var straightNonFlush: ArrayBuffer[Card] = _
  var flushNonStraight: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    royalFlush = ArrayBuffer(
      new Card(Ten, Heart),
      new Card(Jack, Heart),
      new Card(Queen, Heart),
      new Card(King, Heart),
      new Card(Ace, Heart)
    )

    straightFlush = ArrayBuffer(
      new Card(Five, Diamond),
      new Card(Six, Diamond),
      new Card(Seven, Diamond),
      new Card(Eight, Diamond),
      new Card(Nine, Diamond)
    )

    lowStraightFlush = ArrayBuffer(
      new Card(Ace, Spade),
      new Card(Two, Spade),
      new Card(Three, Spade),
      new Card(Four, Spade),
      new Card(Five, Spade)
    )

    straightNonFlush = ArrayBuffer(
      new Card(Six, Club),
      new Card(Seven, Heart),
      new Card(Eight, Spade),
      new Card(Nine, Diamond),
      new Card(Ten, Heart)
    )

    flushNonStraight = ArrayBuffer(
      new Card(Five, Diamond),
      new Card(Seven, Diamond),
      new Card(Nine, Diamond),
      new Card(Jack, Diamond),
      new Card(King, Diamond)
    )
  }

  test("isCombination - Royal Flush should be valid") {
    val sf = new StraightFlush
    assert(sf.isCombination(royalFlush))
  }

  test("isCombination - Normal Straight Flush should be valid") {
    val sf = new StraightFlush
    assert(sf.isCombination(straightFlush))
  }

  test("isCombination - StraightFlush with Ace should be valid") {
    val sf = new StraightFlush
    assert(sf.isCombination(lowStraightFlush))
  }

  test("isCombination - Straight but not Flush should be invalid") {
    val sf = new StraightFlush
    assert(!sf.isCombination(straightNonFlush))
  }

  test("isCombination - Flush but not Straight should be invalid") {
    val sf = new StraightFlush
    assert(!sf.isCombination(flushNonStraight))
  }
}