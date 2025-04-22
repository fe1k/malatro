package pokercombinations.combinations

import cards.Card
import cards.ranks.*
import cards.suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class TwoPairTest extends munit.FunSuite {
  var validTwoPair: ArrayBuffer[Card] = _
  var singlePair: ArrayBuffer[Card] = _
  var fullHouse: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    validTwoPair = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(Ace, Diamond),
      new Card(King, Spade),
      new Card(King, Club),
      new Card(Queen, Heart)
    )

    singlePair = ArrayBuffer(
      new Card(Eight, Heart),
      new Card(Eight, Diamond),
      new Card(Seven, Spade),
      new Card(Six, Club),
      new Card(Five, Heart)
    )

    fullHouse = ArrayBuffer(
      new Card(Queen, Heart),
      new Card(Queen, Diamond),
      new Card(Queen, Spade),
      new Card(Seven, Club),
      new Card(Seven, Heart)
    )
  }

  test("isCombination - should detect two distinct pairs") {
    val combination = new TwoPair
    assert(combination.isCombination(validTwoPair))
  }

  test("isCombination - should reject single pair") {
    val combination = new TwoPair
    assert(!combination.isCombination(singlePair))
  }

  test("isCombination - should reject other hands") {
    val combination = new TwoPair
    assert(!combination.isCombination(fullHouse))
  }
}