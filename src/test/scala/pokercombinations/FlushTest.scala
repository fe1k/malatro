package pokercombinations

import cards.Card
import cards.ranks.{Ace, Five, Four, Jack, King, Nine, Queen, Seven, Six, Ten, Three, Two}
import cards.suits.{Club, Diamond, Heart, Spade}

import scala.collection.mutable.ArrayBuffer
import munit.FunSuite

class FlushTest extends munit.FunSuite {
  var validFlush: ArrayBuffer[Card] = _
  var straightFlush: ArrayBuffer[Card] = _
  var fourOfSuit: ArrayBuffer[Card] = _
  var mixedSuits: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    validFlush = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(Three, Heart),
      new Card(Five, Heart),
      new Card(Seven, Heart),
      new Card(Nine, Heart)
    )

    straightFlush = ArrayBuffer(
      new Card(Two, Diamond),
      new Card(Three, Diamond),
      new Card(Four, Diamond),
      new Card(Five, Diamond),
      new Card(Six, Diamond)
    )

    fourOfSuit = ArrayBuffer(
      new Card(King, Spade),
      new Card(Two, Spade),
      new Card(Five, Spade),
      new Card(Seven, Spade),
      new Card(Three, Heart)
    )

    mixedSuits = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(King, Diamond),
      new Card(Queen, Spade),
      new Card(Jack, Club),
      new Card(Ten, Heart)
    )
  }

  test("isCombination - should detect five cards of same suit") {
    val combination = new Flush
    assert(combination.isCombination(validFlush))
  }

  test("isCombination - should accept straight flush") {
    val combination = new Flush
    assert(combination.isCombination(straightFlush))
  }

  test("isCombination - should reject four cards of same suit") {
    val combination = new Flush
    assert(!combination.isCombination(fourOfSuit))
  }

  test("isCombination - should reject mixed suits") {
    val combination = new Flush
    assert(!combination.isCombination(mixedSuits))
  }
}