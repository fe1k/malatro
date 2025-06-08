package pokercombinations.combinations

import cards.Card
import cards.ranks.*
import cards.suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class StraightFlushTest extends munit.FunSuite {
  var royalFlush: ArrayBuffer[Card] = _
  var straightFlush: ArrayBuffer[Card] = _
  var lowStraightFlush: ArrayBuffer[Card] = _
  var straightNonFlush: ArrayBuffer[Card] = _
  var flushNonStraight: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    royalFlush = ArrayBuffer(
      new Card(new Ten, new Heart),
      new Card(new Jack, new Heart),
      new Card(new Queen, new Heart),
      new Card(new King, new Heart),
      new Card(new Ace, new Heart)
    )

    straightFlush = ArrayBuffer(
      new Card(new Five, new Diamond),
      new Card(new Six, new Diamond),
      new Card(new Seven, new Diamond),
      new Card(new Eight, new Diamond),
      new Card(new Nine, new Diamond)
    )

    lowStraightFlush = ArrayBuffer(
      new Card(new Ace, new Spade),
      new Card(new Two, new Spade),
      new Card(new Three, new Spade),
      new Card(new Four, new Spade),
      new Card(new Five, new Spade)
    )

    straightNonFlush = ArrayBuffer(
      new Card(new Six, new Club),
      new Card(new Seven, new Heart),
      new Card(new Eight, new Spade),
      new Card(new Nine, new Diamond),
      new Card(new Ten, new Heart)
    )

    flushNonStraight = ArrayBuffer(
      new Card(new Five, new Diamond),
      new Card(new Seven, new Diamond),
      new Card(new Nine, new Diamond),
      new Card(new Jack, new Diamond),
      new Card(new King, new Diamond)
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